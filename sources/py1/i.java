package py1;

import com.tencent.mm.app.k2;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: a */
    public static final i f331828a = new i();

    /* renamed from: b */
    public static final ie0.b f331829b = new g();

    /* renamed from: c */
    public static final ie0.d f331830c = new h();

    /* renamed from: d */
    public static final e f331831d = new e();

    /* renamed from: e */
    public static final k2 f331832e = new f();

    public final String a(Object[] objArr, String title) {
        kotlin.jvm.internal.o.g(title, "title");
        StringBuilder sb6 = new StringBuilder(title);
        if (objArr != null) {
            int length = objArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                sb6.append("i:" + i17 + " v:" + objArr[i16]);
                i16++;
                i17++;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
