package bk2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.ka;
import tw4.u7;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r3 f16695d;

    /* renamed from: e */
    public final /* synthetic */ boolean f16696e;

    /* renamed from: f */
    public final /* synthetic */ h0 f16697f;

    /* renamed from: g */
    public final /* synthetic */ boolean f16698g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(r3 r3Var, boolean z16, h0 h0Var, boolean z17) {
        super(1);
        this.f16695d = r3Var;
        this.f16696e = z16;
        this.f16697f = h0Var;
        this.f16698g = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f16695d.dismiss();
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            boolean z16 = this.f16698g;
            boolean z17 = this.f16696e;
            h0 h0Var = this.f16697f;
            if (z17) {
                u1 u1Var = (u1) h0Var.f16711g.getPlugin(u1.class);
                if (u1Var != null) {
                    u1Var.w1();
                    ek2.a0 a0Var = u1Var.f16795q;
                    if (a0Var != null) {
                        a0Var.f();
                    }
                }
                Context context = h0Var.f16709e;
                u7.h(context, context.getResources().getString(R.string.eak));
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                long jB3 = ((dk2.j) h0Var.f16710f.a(dk2.j.class)).B3();
                ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213389a = jB3;
                kaVar.f213390b = 24;
                feedUpdateEvent.e();
            } else {
                FeedUpdateEvent feedUpdateEvent2 = new FeedUpdateEvent();
                long jB32 = ((dk2.j) h0Var.f16710f.a(dk2.j.class)).B3();
                ka kaVar2 = feedUpdateEvent2.f51600g;
                kaVar2.f213389a = jB32;
                kaVar2.f213390b = 27;
                feedUpdateEvent2.e();
                Context context2 = h0Var.f16709e;
                u7.h(context2, context2.getResources().getString(R.string.eay));
                m2.j("ReplayMoreActionPlugin", "setReplay " + ((dk2.j) h0Var.f16710f.a(dk2.j.class)).D3() + " enable:" + z16 + '!', null);
            }
            dk2.j jVar = (dk2.j) h0Var.f16710f.a(dk2.j.class);
            if (jVar.f212132u == -1) {
                jVar.K3(jVar.C3().getInteger(31));
            }
            m2.j("MMFinder.LiveReplaySlice", "setAnchorStatus enableForAny:" + z16 + " replay_status " + jVar.C3().getInteger(31), null);
            jVar.K3(z16 ? 1 : z17 ? 2 : 5);
        }
        return oh5.f0.f319900a;
    }
}
