package rg2;

import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import qb2.x9;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.f0 f345746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f345748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ug2.f0 f0Var, z1 z1Var, int i16) {
        super(1);
        this.f345746d = f0Var;
        this.f345747e = z1Var;
        this.f345748f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x9 it = (x9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onDismissedWithoutResponse", null);
        z1 z1Var = this.f345747e;
        this.f345746d.a(z1Var.f345863a, this.f345748f);
        MMActivity context = z1Var.f345863a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        ((qh2.w) zVar.a(context).a(qh2.w.class)).D3(((jz) zVar.a(context).a(jz.class)).J3().getString(1), "square_nps_quest_unlike_half_screen_close", null);
        return oh5.f0.f319900a;
    }
}
