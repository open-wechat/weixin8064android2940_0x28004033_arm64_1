package d7;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class i extends c {

    /* renamed from: d */
    public static final AtomicInteger f208471d = new AtomicInteger();

    /* renamed from: b */
    public final Vibrator f208472b;

    /* renamed from: c */
    public final Class f208473c;

    public i(Context context) {
        this.f208472b = (Vibrator) context.getSystemService("vibrator");
        try {
            this.f208473c = Class.forName("android.os.RichTapVibrationEffect");
        } catch (ClassNotFoundException unused) {
        }
        if (this.f208473c == null) {
            try {
                this.f208473c = Class.forName("android.os.VibrationEffect");
            } catch (ClassNotFoundException unused2) {
            }
        }
    }

    @Override // d7.c
    public void a(String str, int i16, int i17, int i18, int i19) throws JSONException {
        int i26;
        Vibrator vibrator = this.f208472b;
        if (vibrator != null && i16 >= 1) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (m.f208484c) {
                    i26 = 0;
                } else {
                    int i27 = jSONObject.getJSONObject("Metadata").getInt("Version");
                    int i28 = m.f208482a;
                    if (!f(i28, m.f208483b, i27)) {
                        String.format("%x02", Integer.valueOf(i28));
                        return;
                    }
                    i26 = i27;
                }
                f[] fVarArrM = m(str);
                if (fVarArrM != null && fVarArrM.length != 0) {
                    int andIncrement = f208471d.getAndIncrement();
                    int iMyPid = Process.myPid();
                    int i29 = 0;
                    int i36 = 0;
                    while (i29 < ((int) Math.ceil(fVarArrM.length / 4.0d))) {
                        int i37 = i29 + 1;
                        int length = fVarArrM.length < i37 * 4 ? fVarArrM.length - (i29 * 4) : 4;
                        f[] fVarArr = new f[length];
                        System.arraycopy(fVarArrM, i29 * 4, fVarArr, 0, length);
                        int i38 = length;
                        int[] iArrG = g(2, i26, length, iMyPid, andIncrement, i36, fVarArr);
                        try {
                            if (Build.VERSION.SDK_INT >= 26) {
                                Class cls = this.f208473c;
                                Class<?> cls2 = Integer.TYPE;
                                vibrator.vibrate((VibrationEffect) cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2).invoke(null, iArrG, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19)));
                            }
                        } catch (Exception unused) {
                        }
                        i29 = i37;
                        i36 = i38;
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // d7.c
    public void b(String str, int i16, int i17, int i18, int i19) throws JSONException, NoSuchMethodException, SecurityException {
        Vibrator vibrator = this.f208472b;
        if (vibrator != null && i16 >= 1) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean z16 = m.f208484c;
                if (!z16) {
                    int i26 = jSONObject.getJSONObject("Metadata").getInt("Version");
                    int i27 = m.f208482a;
                    if (!f(i27, m.f208483b, i26)) {
                        String.format("%x02", Integer.valueOf(i27));
                        return;
                    }
                }
                int[] iArrJ = m.f208482a < 24 ? j(str) : k(str);
                if (iArrJ == null) {
                    return;
                }
                int length = iArrJ.length;
                if (Build.VERSION.SDK_INT >= 26) {
                    Class cls = this.f208473c;
                    Class<?> cls2 = Integer.TYPE;
                    Method method = cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2);
                    if (!z16) {
                        int[] iArr = new int[length + 1];
                        iArr[0] = m.f208482a < 24 ? 1 : 3;
                        System.arraycopy(iArrJ, 0, iArr, 1, iArrJ.length);
                        iArrJ = iArr;
                    }
                    vibrator.vibrate((VibrationEffect) method.invoke(null, iArrJ, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19)));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // d7.c
    public int d(String str) throws JSONException {
        int i16;
        int i17;
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Pattern");
            int iMin = Math.min(jSONArray.length(), 16);
            int i18 = iMin * 2;
            long[] jArr = new long[i18];
            int i19 = 0;
            int i26 = 0;
            for (int i27 = 0; i27 < iMin; i27++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i27).getJSONObject("Event");
                String string = jSONObject.getString("Type");
                if (!TextUtils.equals("continuous", string)) {
                    if (!TextUtils.equals("transient", string)) {
                        break;
                    }
                    int i28 = i27 * 2;
                    long j16 = (jSONObject.getInt("RelativeTime") - i19) - i26;
                    jArr[i28] = j16;
                    if (j16 < 0) {
                        jArr[i28] = 50;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject("Parameters");
                    jSONObject2.getInt("Intensity");
                    jSONObject2.getInt("Frequency");
                    i16 = 65;
                    jArr[i28 + 1] = 65;
                    i17 = jSONObject.getInt("RelativeTime");
                } else {
                    int i29 = i27 * 2;
                    long j17 = (jSONObject.getInt("RelativeTime") - i19) - i26;
                    jArr[i29] = j17;
                    if (j17 < 0) {
                        jArr[i29] = 50;
                    }
                    i16 = jSONObject.getInt("Duration");
                    jArr[i29 + 1] = i16;
                    i17 = jSONObject.getInt("RelativeTime");
                }
                int i36 = i17;
                i26 = i16;
                i19 = i36;
            }
            int i37 = 0;
            for (int i38 = 0; i38 < i18; i38++) {
                try {
                    i37 = (int) (i37 + jArr[i38]);
                } catch (Exception unused) {
                    return i37;
                }
            }
            return i37;
        } catch (Exception unused2) {
            return 0;
        }
    }

    @Override // d7.c
    public void e() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Class cls = this.f208473c;
                Class<?> cls2 = Integer.TYPE;
                this.f208472b.vibrate((VibrationEffect) cls.getMethod("createPatternHeParameter", cls2, cls2, cls2).invoke(null, 0, 0, 0));
            }
        } catch (Exception unused) {
        }
    }

    public final boolean f(int i16, int i17, int i18) {
        if (i16 < 22) {
            String.format("%x02", Integer.valueOf(i16));
            return false;
        }
        if (i16 == 22) {
            if (i18 != 1) {
                String.format("%x", Integer.valueOf(i16));
                return false;
            }
        } else if (i16 == 23) {
            if (i18 != 1) {
                String.format("%x", Integer.valueOf(i16));
                return false;
            }
        } else if (i16 == 24 && i18 != 1 && i18 != 2) {
            return false;
        }
        return true;
    }

    public int[] g(int i16, int i17, int i18, int i19, int i26, int i27, f[] fVarArr) {
        int iA = 0;
        for (int i28 = 0; i28 < i18; i28++) {
            iA += fVarArr[i28].a();
        }
        int[] iArr = new int[iA + 5];
        Arrays.fill(iArr, 0);
        iArr[0] = i16;
        char c16 = 1;
        iArr[1] = i17;
        char c17 = 2;
        iArr[2] = i19;
        iArr[3] = i26;
        int i29 = iArr[4] | (65535 & i18);
        iArr[4] = i29;
        iArr[4] = i29 | ((fVarArr.length << 16) & (-65536));
        int i36 = 0;
        int i37 = 5;
        int i38 = i27;
        while (i36 < i18) {
            f fVar = fVarArr[i36];
            int iA2 = fVar.a();
            int[] iArr2 = new int[iA2];
            Arrays.fill(iArr2, 0);
            iArr2[0] = i38;
            iArr2[c16] = fVar.f208466a;
            e[] eVarArr = fVar.f208467b;
            iArr2[c17] = eVarArr.length;
            int length = 3;
            for (e eVar : eVarArr) {
                int[] iArrA = eVar.a();
                System.arraycopy(iArrA, 0, iArr2, length, iArrA.length);
                length += iArrA.length;
            }
            System.arraycopy(iArr2, 0, iArr, i37, iA2);
            i37 += iA2;
            i38++;
            i36++;
            c16 = 1;
            c17 = 2;
        }
        return iArr;
    }

    public final int[] h(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[48];
        for (int i16 = 0; i16 < 48; i16++) {
            iArr[i16] = -1;
        }
        try {
            int length = jSONArray.length();
            if (length >= 4) {
                int iMin = Math.min(length, 16);
                for (int i17 = 0; i17 < iMin; i17++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17);
                    int i18 = jSONObject.getInt("Time");
                    int i19 = (int) (jSONObject.getDouble("Intensity") * 100.0d);
                    int i26 = jSONObject.getInt("Frequency");
                    if (l(i18, 0, 5000) && l(i19, 0, 100) && l(i26, -100, 100)) {
                        int i27 = i17 * 3;
                        iArr[i27 + 0] = i18;
                        iArr[i27 + 1] = i19;
                        iArr[i27 + 2] = i26;
                    }
                    return null;
                }
                return iArr;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final int[] i(JSONArray jSONArray) throws JSONException {
        int iCeil;
        int[] iArr = null;
        if (jSONArray == null) {
            return null;
        }
        int[] iArr2 = new int[12];
        try {
            int length = jSONArray.length();
            double d16 = 100.0d;
            try {
                if (length == 4) {
                    int i16 = 0;
                    while (i16 < length) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        int i17 = jSONObject.getInt("Time");
                        int i18 = (int) (jSONObject.getDouble("Intensity") * 100.0d);
                        int i19 = jSONObject.getInt("Frequency");
                        if (l(i17, 0, 5000) && l(i18, 0, 100) && l(i19, -100, 100)) {
                            int i26 = i16 * 3;
                            iArr2[i26] = i17;
                            iArr2[i26 + 1] = i18;
                            iArr2[i26 + 2] = i19;
                            i16++;
                            iArr = null;
                        }
                        return null;
                    }
                }
                if (length <= 4 || length > 16) {
                    return null;
                }
                int i27 = 0;
                while (i27 < length) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i27);
                    int i28 = jSONObject2.getInt("Time");
                    int i29 = (int) (jSONObject2.getDouble("Intensity") * d16);
                    int i36 = jSONObject2.getInt("Frequency");
                    if (l(i28, 0, 5000) && l(i29, 0, 100) && l(i36, -100, 100)) {
                        if (i27 == 0) {
                            int i37 = i27 * 3;
                            iArr2[i37] = i28;
                            iArr2[i37 + 1] = i29;
                            iArr2[i37 + 2] = i36;
                        } else {
                            int i38 = length - 1;
                            if (i27 < i38) {
                                double d17 = length / 2.0d;
                                int i39 = 1;
                                if (i27 < Math.ceil(d17)) {
                                    iCeil = (int) (Math.ceil(d17) - 1.0d);
                                } else {
                                    iCeil = (length / 2) - 1;
                                    i39 = 2;
                                }
                                int i46 = i39 * 3;
                                iArr2[i46] = iArr2[i46] + (i28 / iCeil);
                                int i47 = i46 + 1;
                                iArr2[i47] = iArr2[i47] + (i29 / iCeil);
                                int i48 = i46 + 2;
                                iArr2[i48] = iArr2[i48] + (i36 / iCeil);
                            } else if (i27 == i38) {
                                iArr2[9] = i28;
                                iArr2[10] = i29;
                                iArr2[11] = i36;
                            }
                        }
                        i27++;
                        d16 = 100.0d;
                    }
                    return null;
                }
                return iArr2;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return iArr;
        }
    }

    public final int[] j(String str) throws JSONException {
        int[] iArr;
        boolean z16;
        int i16;
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Pattern");
            int iMin = Math.min(jSONArray.length(), 16);
            int[] iArr2 = new int[iMin * 17];
            for (int i17 = 0; i17 < iMin; i17++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17).getJSONObject("Event");
                    String string = jSONObject.getString("Type");
                    if (!TextUtils.equals("continuous", string)) {
                        if (!TextUtils.equals("transient", string)) {
                            z16 = false;
                            break;
                        }
                        i16 = 4097;
                    } else {
                        i16 = 4096;
                    }
                    int i18 = !jSONObject.has("RelativeTime") ? i17 * 400 : jSONObject.getInt("RelativeTime");
                    if (i18 >= 0) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("Parameters");
                        int i19 = jSONObject2.getInt("Intensity");
                        int i26 = jSONObject2.getInt("Frequency");
                        if (i16 != 4096 ? i16 != 4097 || (l(i19, 0, 100) && l(i26, -50, 150)) : l(i19, 0, 100) && l(i26, 0, 100)) {
                            int i27 = i17 * 17;
                            iArr2[i27 + 0] = i16;
                            iArr2[i27 + 1] = i18;
                            iArr2[i27 + 2] = i19;
                            iArr2[i27 + 3] = i26;
                            if (4096 == i16) {
                                int i28 = !jSONObject.has("Duration") ? 0 : jSONObject.getInt("Duration");
                                if (l(i28, 0, 5000)) {
                                    iArr2[i27 + 4] = i28;
                                    int[] iArrI = i(jSONObject2.getJSONArray("Curve"));
                                    if (iArrI != null) {
                                        System.arraycopy(iArrI, 0, iArr2, i27 + 5, 12);
                                    }
                                }
                            }
                        }
                    }
                    z16 = false;
                    break;
                } catch (Exception unused) {
                    iArr = iArr2;
                    return iArr;
                }
            }
            z16 = true;
            if (!z16) {
                return null;
            }
            int i29 = iArr2[((iMin - 1) * 17) + 0];
            return iArr2;
        } catch (Exception unused2) {
            iArr = null;
        }
    }

    public final int[] k(String str) throws JSONException {
        int[] iArr;
        boolean z16;
        int i16;
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Pattern");
            int iMin = Math.min(jSONArray.length(), 16);
            int[] iArr2 = new int[iMin * 55];
            for (int i17 = 0; i17 < iMin; i17++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17).getJSONObject("Event");
                    String string = jSONObject.getString("Type");
                    if (!TextUtils.equals("continuous", string)) {
                        if (!TextUtils.equals("transient", string)) {
                            z16 = false;
                            break;
                        }
                        i16 = 4097;
                    } else {
                        i16 = 4096;
                    }
                    int i18 = !jSONObject.has("RelativeTime") ? i17 * 400 : jSONObject.getInt("RelativeTime");
                    if (i18 >= 0) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("Parameters");
                        int i19 = jSONObject2.getInt("Intensity");
                        int i26 = jSONObject2.getInt("Frequency");
                        if (i16 != 4096 ? i16 != 4097 || (l(i19, 0, 100) && l(i26, -50, 150)) : l(i19, 0, 100) && l(i26, 0, 100)) {
                            int i27 = i17 * 55;
                            iArr2[i27 + 0] = i16;
                            iArr2[i27 + 1] = i18;
                            iArr2[i27 + 2] = i19;
                            iArr2[i27 + 3] = i26;
                            iArr2[i27 + 5] = 0;
                            if (4096 == i16) {
                                int i28 = !jSONObject.has("Duration") ? 0 : jSONObject.getInt("Duration");
                                if (l(i28, 0, 5000)) {
                                    iArr2[i27 + 4] = i28;
                                    JSONArray jSONArray2 = jSONObject2.getJSONArray("Curve");
                                    iArr2[i27 + 6] = jSONArray2.length();
                                    int[] iArrH = h(jSONArray2);
                                    if (iArrH != null) {
                                        System.arraycopy(iArrH, 0, iArr2, i27 + 7, 48);
                                    }
                                }
                            }
                        }
                    }
                    z16 = false;
                    break;
                } catch (Exception unused) {
                    iArr = iArr2;
                    return iArr;
                }
            }
            z16 = true;
            if (!z16) {
                return null;
            }
            int i29 = iArr2[((iMin - 1) * 55) + 0];
            return iArr2;
        } catch (Exception unused2) {
            iArr = null;
        }
    }

    public final boolean l(int i16, int i17, int i18) {
        return i16 >= i17 && i16 <= i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0119 A[Catch: Exception -> 0x0219, TryCatch #1 {Exception -> 0x0219, blocks: (B:137:0x0028, B:141:0x003f, B:143:0x005a, B:152:0x009a, B:156:0x00af, B:162:0x00c5, B:178:0x0109, B:180:0x0119, B:184:0x0121, B:187:0x0135, B:188:0x0159, B:190:0x015f, B:149:0x0087, B:151:0x008f), top: B:235:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01cc A[Catch: Exception -> 0x021b, LOOP:1: B:142:0x0058->B:217:0x01cc, LOOP_END, TryCatch #0 {Exception -> 0x021b, blocks: (B:224:0x0205, B:192:0x017d, B:201:0x018d, B:207:0x01a7, B:211:0x01bc, B:217:0x01cc), top: B:233:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final d7.f[] m(java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.i.m(java.lang.String):d7.f[]");
    }
}
