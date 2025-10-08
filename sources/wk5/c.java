package wk5;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f393260a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f393261b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f393262c;

    static {
        Charset charsetForName = Charset.forName(rv.f32703b);
        kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
        f393260a = charsetForName;
        kotlin.jvm.internal.o.f(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.o.f(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.o.f(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.o.f(charsetForName2, "forName(...)");
        f393261b = charsetForName2;
        Charset charsetForName3 = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);
        kotlin.jvm.internal.o.f(charsetForName3, "forName(...)");
        f393262c = charsetForName3;
    }
}
