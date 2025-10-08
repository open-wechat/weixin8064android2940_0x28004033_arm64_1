package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323915f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(r0 r0Var, String str, int i16) {
        super(0);
        this.f323913d = r0Var;
        this.f323914e = str;
        this.f323915f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323913d;
        e4 e4Var = r0Var.f323900u;
        if (e4Var != null) {
            e4Var.w6(r0Var.f323881b, this.f323915f, this.f323914e);
        } else {
            m2.e(r0Var.f323899t, "bug: onJsApiCallback without service !!!", null);
        }
        return oh5.f0.f319900a;
    }
}
