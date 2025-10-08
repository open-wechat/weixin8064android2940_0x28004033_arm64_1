package re3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f344628a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final StringBuffer f344629b = new StringBuffer(8192);

    /* renamed from: c, reason: collision with root package name */
    public static volatile long f344630c;

    public final void a(long j16) {
        String string;
        if (j16 - f344630c > 1000 || f344629b.length() > 8000) {
            synchronized (this) {
                if (j16 - f344630c > 1000 || f344629b.length() > 8000) {
                    f344630c = j16;
                    StringBuffer stringBuffer = f344629b;
                    synchronized (stringBuffer) {
                        string = stringBuffer.toString();
                        o.f(string, "toString(...)");
                        stringBuffer.setLength(0);
                    }
                    m2.j("ThreadPool.Execute", string, null);
                }
            }
        }
    }

    public final String b(f fVar, long j16) {
        if (fVar != null) {
            String str = "s=" + fVar.f344640a + " d=" + fVar.f344641b + " r=" + fVar.f344642c + " e=" + j16;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final String c(String str, int i16) {
        if (str != null) {
            if (i0.w(str, "com.tencent.mm", false)) {
                str = i0.r(str, "com.tencent.mm", "$", false);
            } else if (i0.w(str, "com.tencent", false)) {
                str = i0.r(str, "com.tencent", "*", false);
            }
            String str2 = str + '@' + i16;
            if (str2 != null) {
                return str2;
            }
        }
        return "null@" + i16;
    }
}
