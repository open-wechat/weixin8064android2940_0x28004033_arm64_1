package s72;

import android.content.Context;
import bv4.m;
import bv4.n0;
import com.tencent.mm.autogen.events.LiveNotInterestedExposeEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zi;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import ph5.c1;
import pp2.qa;
import s72.e6;
import s72.p5;
import u42.g;
import yc2.h0;
import yc2.r1;

/* loaded from: classes2.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u42.g f353258d;

    /* renamed from: e */
    public final /* synthetic */ e6 f353259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(u42.g gVar, e6 e6Var) {
        super(0);
        this.f353258d = gVar;
        this.f353259e = e6Var;
    }

    @Override // di5.a
    public Object invoke() {
        u42.g gVar = this.f353258d;
        c75.s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI != null) {
            return new IListener<LiveNotInterestedExposeEvent>(mMFinderUI) { // from class: com.tencent.mm.plugin.finder.live.convert.convertcontroller.LiveNotInterestedController$noInterestedExposedListener$2$1$1

                /* renamed from: d */
                public final /* synthetic */ e6 f105754d;

                /* renamed from: e */
                public final /* synthetic */ g f105755e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LiveNotInterestedController$noInterestedExposedListener$2$1$1(MMFinderUI mMFinderUI2, e6 e6Var, g gVar2) {
                    super(mMFinderUI2);
                    e6Var = e6Var;
                    gVar = gVar2;
                    this.__eventId = 1519392342;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    LiveNotInterestedExposeEvent event = (LiveNotInterestedExposeEvent) iEvent;
                    o.g(event, "event");
                    e6 e6Var = e6Var;
                    BaseFinderFeed baseFinderFeed = e6Var.f369882d.f369889h;
                    zi ziVar = event.f51822g;
                    if (!(baseFinderFeed != null && ziVar.f214745a == baseFinderFeed.getItemId())) {
                        return false;
                    }
                    m2.j(e6Var.f352912e, "noInterested exposed, id:" + ziVar.f214745a, null);
                    x0 x0Var = gVar.f369888g;
                    if (x0Var != null) {
                        l.d(x0Var, null, null, new p5(e6Var, null), 3, null);
                    }
                    m mVarC = n0.c(h0.class);
                    o.f(mVarC, "getService(...)");
                    qa.w4((qa) mVarC, r1.L1, c1.k(new oh5.l("liveId", e6.N3(e6Var)), new oh5.l("feedId", e6.M3(e6Var)), new oh5.l("panel_sence", "1")), null, null, null, null, false, 124, null);
                    return true;
                }
            };
        }
        return null;
    }
}
