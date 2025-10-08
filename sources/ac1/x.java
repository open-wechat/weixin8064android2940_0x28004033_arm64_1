package ac1;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f2355d = new x();

    public x() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        kotlin.jvm.internal.o.d(r4VarA);
        Boolean boolValueOf = Boolean.valueOf(r4VarA.getBoolean("last_appbrand_switch_short_link_highlight", false));
        boolValueOf.booleanValue();
        return boolValueOf;
    }
}
