package sk2;

import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ga;
import kotlin.jvm.internal.o;
import sf2.r1;
import sk2.u;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f357001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f357001d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        final u uVar = this.f357001d;
        final AppCompatActivity activity = uVar.getActivity();
        return new IListener<FeedMegaVideoAnimPlayEvent>(activity) { // from class: com.tencent.mm.plugin.finder.share.FinderShareGuideManageUIC$videoFinishListener$2$1
            {
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                s0 s0VarB3;
                FeedMegaVideoAnimPlayEvent event = (FeedMegaVideoAnimPlayEvent) iEvent;
                o.g(event, "event");
                u uVar2 = uVar;
                if (!uVar2.f357011p && (s0VarB3 = uVar2.B3()) != null) {
                    Object obj = s0VarB3.f20435i;
                    r1 r1Var = obj instanceof r1 ? (r1) obj : null;
                    if (r1Var != null && r1Var.getFeedObject().isPostFinish()) {
                        long expectId = r1Var.getFeedObject().getExpectId();
                        ga gaVar = event.f51596g;
                        if ((expectId == gaVar.f212917a || (gaVar.f212918b && r1Var.getFeedObject().getLocalId() == gaVar.f212917a)) && (gaVar.f212921e || gaVar.f212920d)) {
                            m2.j("FinderShareGuideManageUIC", "share video is completed: isVideoComplete:" + gaVar.f212920d + " isEnd:" + gaVar.f212921e, null);
                            uVar2.f357011p = true;
                            uVar2.E3("videoFinish");
                        }
                    }
                }
                return true;
            }
        };
    }
}
