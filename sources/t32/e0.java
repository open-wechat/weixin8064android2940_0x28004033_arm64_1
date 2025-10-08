package t32;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f360418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f360419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f360420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f360421g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f360422h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(boolean z16, g0 g0Var, t tVar, String str, View view) {
        super(0);
        this.f360418d = z16;
        this.f360419e = g0Var;
        this.f360420f = tVar;
        this.f360421g = str;
        this.f360422h = view;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_finder_disable_sendmsg_need_follow", this.f360418d);
        g0 g0Var = this.f360419e;
        wm.u uVar = g0Var.f360433a.f61666u;
        if (uVar == null) {
            kotlin.jvm.internal.o.o("readyChattingUIC");
            throw null;
        }
        wm.t tVar = uVar.f393494d;
        if (tVar != null) {
            t tVar2 = this.f360420f;
            ((gx4.l) tVar).l(tVar2.field_sessionId, this.f360421g, bundle, new d0(tVar2, this.f360422h, g0Var));
        }
        return oh5.f0.f319900a;
    }
}
