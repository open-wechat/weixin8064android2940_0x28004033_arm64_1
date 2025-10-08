package com.tencent.mm.crash;

import android.content.Intent;
import android.os.Build;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.service.MMIntentService;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import rj.d;
import rj.k;
import rj.y;

/* loaded from: classes11.dex */
public class CrashUploaderService extends MMIntentService {

    /* renamed from: m */
    public static final HashMap f61776m;

    static {
        HashMap map = new HashMap(16);
        f61776m = map;
        map.put("exception", 10001);
        map.put(MMBugReportContents.f50574c, 10002);
        map.put("handler", Integer.valueOf(CodecError.CONFIG_SURFACE_NULL));
        map.put("sql", Integer.valueOf(CodecError.CONFIG_SURFACE_NOT_VALID));
        map.put("permission", 10005);
    }

    public CrashUploaderService() {
        super("CrashUploaderService");
        String str = z.f182616a;
    }

    public static boolean l(String str, byte[] bArr, int i16, String str2, String str3, String str4) throws Throwable {
        int length = bArr.length;
        String lowerCase = k.g(String.format("weixin#$()%d%d", Integer.valueOf(i16), Integer.valueOf(length)).getBytes()).toLowerCase();
        byte[] bArrA = y.a(bArr);
        PByteArray pByteArray = new PByteArray();
        d.b(pByteArray, bArrA, lowerCase.getBytes());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        sb6.append("/cgi-bin/mmsupport-bin/stackreport?version=");
        sb6.append(Integer.toHexString(i16));
        sb6.append("&devicetype=");
        sb6.append(str2);
        sb6.append("&filelength=");
        sb6.append(length);
        sb6.append("&sum=");
        sb6.append(lowerCase);
        sb6.append("&reporttype=1&NewReportType=");
        sb6.append(x8.q1((Integer) f61776m.get(str4)));
        if (str != null && !str.equals("")) {
            sb6.append("&username=");
            sb6.append(str);
        }
        try {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            HttpPost httpPost = new HttpPost(sb6.toString());
            ByteArrayEntity byteArrayEntity = new ByteArrayEntity(pByteArray.value);
            byteArrayEntity.setContentType("binary/octet-stream");
            httpPost.setEntity(byteArrayEntity);
            m2.j("MicroMsg.CrashUploaderService", x8.d(defaultHttpClient.execute(httpPost).getEntity().getContent()), null);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.CrashUploaderService", e16, "", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.CrashUploaderService";
    }

    @Override // com.tencent.mm.service.MMIntentService
    public void j(Intent intent) throws Throwable {
        int iIntValue;
        String str;
        int i16;
        String[] strArrSplit;
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("INTENT_EXTRA_EXCEPTION_MSG");
        String stringExtra2 = intent.getStringExtra("INTENT_EXTRA_USER_NAME");
        String stringExtra3 = intent.getStringExtra("INTENT_EXTRA_SDCARD_PATH");
        String stringExtra4 = intent.getStringExtra("INTENT_EXTRA_DATA_PATH");
        String stringExtra5 = intent.getStringExtra("INTENT_EXTRA_UIN");
        try {
            iIntValue = Integer.decode(intent.getStringExtra("INTENT_EXTRA_CLIENT_VERSION")).intValue();
        } catch (Error unused) {
            iIntValue = 0;
        }
        String stringExtra6 = intent.getStringExtra("INTENT_EXTRA_DEVICE_TYPE");
        String stringExtra7 = intent.getStringExtra("INTENT_EXTRA_HOST");
        String stringExtra8 = intent.getStringExtra("INTENT_EXTRA_TAG");
        if (stringExtra8 == null || stringExtra8.length() == 0) {
            stringExtra8 = "exception";
        }
        String str2 = (stringExtra2 + "," + stringExtra6 + "_" + iIntValue + "_" + Build.CPU_ABI + ",") + "exception,time_" + x8.i1() + ",error_" + stringExtra;
        try {
            r6 r6Var = new r6(stringExtra3);
            if (r6Var.m()) {
                r6[] r6VarArrE = r6Var.E();
                if (r6VarArrE != null) {
                    for (r6 r6Var2 : r6VarArrE) {
                        if (System.currentTimeMillis() - r6Var2.y() > 2592000000L) {
                            r6Var2.l();
                        }
                    }
                }
            } else {
                r6Var.H();
            }
            k(stringExtra3 + "crash_" + new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date()) + ".txt", str2, stringExtra5);
        } catch (Exception unused2) {
        }
        z7 z7VarA = z7.a(stringExtra4);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        String str4 = stringExtra4 + stringExtra5;
        r6 r6Var3 = new r6(str4);
        if (r6Var3.m()) {
            if (r6Var3.z() > 262144) {
                r6Var3.l();
            }
            byte[] bArrO = w6.O(str4, 0, -1);
            if (x8.M0(bArrO)) {
                r6Var3.l();
                return;
            }
            str = stringExtra6;
            i16 = -1;
            if (l(stringExtra2, bArrO, iIntValue, stringExtra6, stringExtra7, stringExtra8)) {
                r6Var3.l();
            }
        } else {
            str = stringExtra6;
            i16 = -1;
        }
        String str5 = stringExtra4 + stringExtra5 + "_nf/";
        r6 r6Var4 = new r6(str5);
        if (!r6Var4.m()) {
            r6Var4.H();
        }
        k(str5 + "__" + iIntValue + "__" + System.currentTimeMillis(), str2, stringExtra5);
        r6[] r6VarArrE2 = r6Var4.E();
        int length = r6VarArrE2.length;
        for (int i17 = 0; i17 < length; i17++) {
            r6 r6Var5 = r6VarArrE2[i17];
            if (r6Var5 != null && (strArrSplit = r6Var5.getName().split("__")) != null && strArrSplit.length >= 2) {
                byte[] bArrO2 = w6.O(r6Var5.t(), 0, i16);
                if (x8.M0(bArrO2)) {
                    r6Var5.l();
                } else if (l(stringExtra2, bArrO2, Integer.parseInt(strArrSplit[1]), str, stringExtra7, stringExtra8)) {
                    r6Var5.l();
                }
            }
        }
    }

    public final void k(String str, String str2, String str3) {
        z7 z7VarA = z7.a(str);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            StringBuilder sb6 = new StringBuilder();
            if (x8.K0(str3) || str3.equals("0")) {
                sb6.append("uin[" + Integer.toString((Build.DEVICE + Build.FINGERPRINT + Build.MANUFACTURER + Build.MODEL).hashCode()) + "] ");
            } else {
                sb6.append("uin[" + str3 + "] ");
            }
            sb6.append(m2.h());
            sb6.append(" BRAND:[" + Build.BRAND + "] ");
            sb6.append("\n");
            w6.a(str, sb6.toString().getBytes());
        }
        w6.a(str, (str2 + "\n").getBytes());
    }
}
