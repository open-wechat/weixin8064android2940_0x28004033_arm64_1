package s72;

import android.content.Context;
import bv4.m;
import bv4.n0;
import c75.s0;
import com.tencent.mm.autogen.events.LiveNotInterestedClickEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yi;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.l;
import ph5.c1;
import pp2.qa;
import s72.e6;
import s72.m5;
import u42.g;
import yc2.h0;
import yc2.q1;

/* loaded from: classes2.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u42.g f353170d;

    /* renamed from: e */
    public final /* synthetic */ e6 f353171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(u42.g gVar, e6 e6Var) {
        super(0);
        this.f353170d = gVar;
        this.f353171e = e6Var;
    }

    @Override // di5.a
    public Object invoke() {
        u42.g gVar = this.f353170d;
        c75.s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI != null) {
            return new IListener<LiveNotInterestedClickEvent>(mMFinderUI) { // from class: com.tencent.mm.plugin.finder.live.convert.convertcontroller.LiveNotInterestedController$noInterestedClickListener$2$1$1

                /* renamed from: d */
                public final /* synthetic */ e6 f105752d;

                /* renamed from: e */
                public final /* synthetic */ g f105753e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LiveNotInterestedController$noInterestedClickListener$2$1$1(MMFinderUI mMFinderUI2, e6 e6Var, g gVar2) {
                    super(mMFinderUI2);
                    e6Var = e6Var;
                    gVar = gVar2;
                    this.__eventId = 687202514;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    x0 x0Var;
                    LiveNotInterestedClickEvent event = (LiveNotInterestedClickEvent) iEvent;
                    o.g(event, "event");
                    e6 e6Var = e6Var;
                    BaseFinderFeed baseFinderFeed = e6Var.f369882d.f369889h;
                    yi yiVar = event.f51821g;
                    if (!(baseFinderFeed != null && yiVar.f214648a == baseFinderFeed.getItemId())) {
                        return false;
                    }
                    s0 s0Var2 = e6Var.f369882d.f369890i;
                    Context context2 = s0Var2 != null ? s0Var2.f20431e : null;
                    m2.j(e6Var.f352912e, "noInterested click, id:" + yiVar.f214648a + ", clickFeedBackResp:" + e6Var.f352913f + ", context:" + context2, null);
                    m mVarC = n0.c(h0.class);
                    o.f(mVarC, "getService(...)");
                    qa.j5((qa) mVarC, q1.S1, c1.k(new l("liveId", e6.N3(e6Var)), new l("feedId", e6.M3(e6Var)), new l("panel_sence", "1")), null, null, null, null, false, 124, null);
                    if (context2 == null || (x0Var = gVar.f369888g) == null) {
                        return true;
                    }
                    o0 o0Var = p1.f293214a;
                    kotlinx.coroutines.l.d(x0Var, b0.f293133a, null, new m5(e6Var, context2, null), 2, null);
                    return true;
                }
            };
        }
        return null;
    }
}
