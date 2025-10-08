package po;

import android.content.Context;
import android.util.Pair;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.app.a4;
import com.tencent.mm.app.m3;
import com.tencent.mm.app.n3;
import com.tencent.mm.app.o3;
import com.tencent.mm.app.q3;
import com.tencent.mm.app.z;
import com.tencent.mm.app.z3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.nativecrash.NativeCrash;
import hr4.r0;
import hr4.w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class i implements NativeCrash.CrashCallback {

    /* renamed from: c */
    public static boolean f329109c;

    /* renamed from: a */
    public volatile e f329110a;

    /* renamed from: b */
    public volatile g f329111b;

    public i(d dVar) {
        Context context = a3.f181960a;
        String strReplace = z.f51272c.replace(':', '_');
        File file = new File(context.getFilesDir(), "crash/NativeCrash_" + strReplace + '_' + System.currentTimeMillis());
        file.getParentFile().mkdirs();
        int i16 = f329109c ? 2176 : 2048;
        m2.j("MicroMsg.WeChatNativeCrash", "new flags enabled: " + f329109c, null);
        NativeCrash.init(file.getAbsolutePath(), 1871, i16, false);
        NativeCrash.resetCustomInfo();
        NativeCrash.customInfo("Client Version: " + com.tencent.mm.sdk.platformtools.z.f182622g);
        NativeCrash.customInfo("Base Version: " + vj0.a.f383343c);
        NativeCrash.crashCallback(this);
    }

    public static void a(BufferedReader bufferedReader, StringBuilder sb6) throws IOException {
        String line;
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        while (true) {
            line = bufferedReader.readLine();
            if (line == null || line.isEmpty() || (iIndexOf = line.indexOf(" -> ")) <= 0) {
                break;
            } else {
                arrayList.add(line.substring(iIndexOf + 4));
            }
        }
        if (arrayList.size() < 900) {
            sb6.append("FileDescriptors less than 900 lines\n");
            return;
        }
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        String str = (String) arrayList.get(0);
        int size = arrayList.size();
        int i16 = 1;
        for (int i17 = 1; i17 < size; i17++) {
            String str2 = (String) arrayList.get(i17);
            if (str2.equals(str)) {
                i16++;
            } else {
                arrayList2.add(Pair.create(str, Integer.valueOf(i16)));
                i16 = 1;
                str = str2;
            }
        }
        arrayList2.add(Pair.create(str, Integer.valueOf(i16)));
        Collections.sort(arrayList2, new d());
        sb6.append("[File Descriptors]\n");
        if (line != null && line.startsWith("Total: ")) {
            sb6.append(line);
            sb6.append('\n');
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            sb6.append('(');
            sb6.append(pair.second);
            sb6.append(") ");
            sb6.append((String) pair.first);
            sb6.append('\n');
        }
        sb6.append('\n');
    }

    public static f b(int i16, String str, String str2) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder(2048);
        FileReader fileReader = new FileReader(str);
        try {
            CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
            while (fileReader.read(charBufferAllocate) > 0) {
                charBufferAllocate.flip();
                sb6.append((CharSequence) charBufferAllocate);
                charBufferAllocate.clear();
            }
            sb6.append('\n');
            fileReader.close();
            f fVar = new f();
            Matcher matcher = Pattern.compile("\nSignal: (\\d+) \\(").matcher(sb6);
            if (matcher.find()) {
                fVar.f329104a = x8.D1(matcher.group(1), 0);
            }
            Matcher matcher2 = Pattern.compile("\nClient Version: (0x[0-9A-Fa-f]{4,8})\n").matcher(sb6);
            if (matcher2.find()) {
                matcher2.group(1);
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (i16 != 0) {
                sb6.append("\n !!! DUMPER EXITED UNEXPECTEDLY WITH STATUS: ");
                sb6.append(i16);
                sb6.append(" !!!\n");
            }
            fVar.f329105b = sb6.toString();
            fVar.f329107d = str2;
            m2.j("MicroMsg.WeChatNativeCrash", "generateCrashReport startTime:%s interTime:%s", Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            if (!f329109c && !x8.K0(str2) && new File(str2).exists()) {
                StringBuilder sb7 = new StringBuilder(2048);
                if (str2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(str2));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (((line.hashCode() == -539141342 && line.equals("[File Descriptors]")) ? (char) 0 : '\uffff') != 0) {
                                    sb7.append(line);
                                    sb7.append('\n');
                                } else {
                                    a(bufferedReader, sb7);
                                }
                            } finally {
                            }
                        }
                        bufferedReader.close();
                    } catch (IOException e16) {
                        sb7.append("Cannot read full dump file: ");
                        sb7.append(e16);
                        sb7.append('\n');
                    }
                }
                fVar.f329106c = sb7.toString();
                m2.j("MicroMsg.WeChatNativeCrash", "generateCrashReport startTime:%s interTime:%s", Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            return fVar;
        } catch (Throwable th6) {
            try {
                fileReader.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }

    public static void c(JSONObject jSONObject, String str) throws IOException {
        JSONObject jSONObject2;
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile() || (jSONObject2 = (JSONObject) jSONObject.opt(AppMeasurement.CRASH_ORIGIN)) == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        jSONObject3.putOpt("contents", jSONArray);
                        jSONObject2.putOpt("threads", jSONObject3);
                        bufferedReader.close();
                        return;
                    }
                    if (line.startsWith("[File Descriptors]")) {
                        StringBuilder sb6 = new StringBuilder();
                        a(bufferedReader, sb6);
                        jSONObject.putOpt("File Descriptors", JSONObject.wrap(sb6.toString().split("\n")));
                    } else if (line.startsWith("[DumpThread:")) {
                        JSONObject jSONObjectPutOpt = new JSONObject().putOpt(oa.b.INDEX, Integer.valueOf(jSONArray.length()));
                        d(jSONObjectPutOpt, bufferedReader);
                        jSONArray.put(jSONObjectPutOpt);
                    } else if (line.startsWith("[DumpThread statis]")) {
                        while (true) {
                            String line2 = bufferedReader.readLine();
                            if (line2 != null && !line2.isEmpty()) {
                                String[] strArrSplit = line2.split("=", 2);
                                if (strArrSplit.length > 1) {
                                    jSONObject3.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                                }
                            }
                        }
                    } else if (line.startsWith("[Mappings]")) {
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            String line3 = bufferedReader.readLine();
                            if (line3 == null || line3.isEmpty()) {
                                break;
                            } else {
                                arrayList.add(line3);
                            }
                        }
                        jSONObject.putOpt("Mappings", JSONObject.wrap(arrayList));
                    }
                } finally {
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WeChatNativeCrash", e16, "parseFullDumpToJSON failed", new Object[0]);
        }
    }

    public static void d(JSONObject jSONObject, BufferedReader bufferedReader) throws JSONException, IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.isEmpty()) {
                break;
            }
            String[] strArrSplit = line.split("=", 2);
            if (strArrSplit[0].startsWith("Backtrace")) {
                while (true) {
                    String line2 = bufferedReader.readLine();
                    if (line2 == null || line2.isEmpty()) {
                        break;
                    } else {
                        arrayList.add(line2);
                    }
                }
            } else if (strArrSplit.length > 1) {
                jSONObject.put(strArrSplit[0].trim(), strArrSplit[1].trim());
            }
        }
        jSONObject.put("BackTrace", JSONObject.wrap(arrayList));
    }

    @Override // com.tencent.nativecrash.NativeCrash.CrashCallback
    public boolean onCrashDumped(int i16, String str, String str2) throws IOException {
        String string = null;
        m2.e("MicroMsg.WeChatNativeCrash", "onCrashDumped", null);
        f fVarB = b(i16, str, str2);
        if (this.f329110a != null) {
            m3 m3Var = (m3) this.f329110a;
            m3Var.getClass();
            if (!o3.f50979d) {
                StringBuilder sb6 = m3Var.f50924a;
                sb6.delete(0, sb6.length());
                MMCrashReportContents.c(sb6);
                string = sb6.toString();
            }
            if (string != null && !string.isEmpty()) {
                fVarB.f329105b += string;
            }
        }
        if (this.f329111b != null) {
            ((n3) this.f329111b).getClass();
            try {
                q3.k(fVarB, false);
            } catch (Throwable unused) {
            }
            int i17 = fVarB.f329104a;
            String str3 = fVarB.f329105b;
            Set set = a4.f50640a;
            synchronized (set) {
                ArrayList arrayList = a4.f50641b;
                arrayList.addAll(set);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((z3) it.next()).e(i17, str3);
                    } catch (Throwable unused2) {
                    }
                }
                a4.f50641b.clear();
            }
        }
        m2.b();
        m2.a();
        if (!a3.q()) {
            return false;
        }
        w wVar = new w(a3.f181960a, "recovery_statistic");
        wVar.e();
        int i18 = wVar.getInt("crash_count", 0);
        boolean z16 = wVar.getBoolean("launch_recovery", false);
        boolean z17 = wVar.getBoolean("launch_recovery_real", false);
        boolean z18 = wVar.getBoolean("recover_from_crash", false);
        int i19 = wVar.getInt("recovery_status", -1);
        int i26 = wVar.getInt("recovery_from", 0);
        int i27 = wVar.getInt("recover_internal_status", 0);
        int i28 = wVar.getInt("recover_launch_mode", 0);
        long j16 = wVar.getLong("recover_running_time", 0L);
        boolean z19 = wVar.getBoolean("recover_is_discard", false);
        wVar.getString("recover_app_ver", "");
        String str4 = com.tencent.mm.sdk.platformtools.z.f182622g;
        wVar.g("crash_count", i18);
        wVar.putBoolean("launch_recovery", z16);
        wVar.putBoolean("launch_recovery_real", z17);
        wVar.putBoolean("recover_from_crash", z18);
        wVar.putInt("recovery_status", i19);
        wVar.putInt("recovery_from", i26);
        wVar.putInt("recover_internal_status", i27);
        wVar.putInt("recover_launch_mode", i28);
        wVar.putLong("recover_running_time", j16);
        wVar.putBoolean("recover_is_discard", z19);
        wVar.putString("recover_app_ver", str4);
        wVar.c();
        r0.a().c(4);
        return false;
    }
}
