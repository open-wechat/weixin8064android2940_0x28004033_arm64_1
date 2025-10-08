package mf2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.autogen.events.FinderLiveNotifyPayVipEvent;
import com.tencent.mm.plugin.finder.member.preview.e0;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import d05.z;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberPreviewUI f304825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderMemberPreviewUI finderMemberPreviewUI) {
        super(0);
        this.f304825d = finderMemberPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        final FinderMemberPreviewUI finderMemberPreviewUI = this.f304825d;
        return new IListener<FinderLiveNotifyPayVipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI$payMemberListener$2$1
            {
                this.__eventId = 151670266;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveNotifyPayVipEvent event = (FinderLiveNotifyPayVipEvent) iEvent;
                o.g(event, "event");
                AppCompatActivity context = finderMemberPreviewUI.getContext();
                o.f(context, "getContext(...)");
                c1 c1VarA = z.f207384a.a(context).a(e0.class);
                o.f(c1VarA, "get(...)");
                e0.J3((e0) c1VarA, null, null, 3, null);
                return false;
            }
        };
    }
}
