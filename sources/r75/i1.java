package r75;

import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes11.dex */
public final class i1 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i1 f343044a = new i1();

    /* renamed from: b, reason: collision with root package name */
    public static final u2 f343045b = new u2(100);

    public Object a(int i16) {
        return f343045b.get(Integer.valueOf(i16));
    }

    public void b(int i16, Object resValue) {
        kotlin.jvm.internal.o.g(resValue, "resValue");
        f343045b.put(Integer.valueOf(i16), resValue);
    }
}
