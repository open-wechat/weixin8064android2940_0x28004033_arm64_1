package la3;

import com.tencent.mm.autogen.mmdata.rpt.MusicPlayReportStruct;
import iv0.m;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static MusicPlayReportStruct f297021a = null;

    /* renamed from: b, reason: collision with root package name */
    public static String f297022b = "1.0";

    public static void a() {
        MusicPlayReportStruct musicPlayReportStruct = f297021a;
        if (musicPlayReportStruct == null) {
            return;
        }
        musicPlayReportStruct.k();
    }

    public static String b(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < strArr.length; i16++) {
            stringBuffer.append(strArr[i16]);
            if (i16 != strArr.length - 1) {
                stringBuffer.append("|");
            }
        }
        return stringBuffer.toString();
    }

    public static void c() {
        if (f297021a == null) {
            return;
        }
        f297021a.p(b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), f297022b, "end/stop", "1.0", String.valueOf(m.a().f272600b)}));
        a();
    }
}
