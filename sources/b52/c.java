package b52;

import ah0.v;
import android.view.View;
import b52.h;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderJumperDescTopLeftStateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.mb;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import y42.l0;
import y42.o0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f12634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar) {
        super(0);
        this.f12634d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        final b0 b0Var = b0.f50648d;
        final h hVar = this.f12634d;
        return new IListener<FinderJumperDescTopLeftStateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.jumper.observer.FeedJumperObserver$descTopLeftStateEventListener$2$1
            {
                this.__eventId = -1003244733;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                View view;
                FinderJumperDescTopLeftStateEvent event = (FinderJumperDescTopLeftStateEvent) iEvent;
                o.g(event, "event");
                mb mbVar = event.f51628g;
                if (mbVar != null) {
                    h hVar2 = hVar;
                    m2.j(hVar2.j(), "[DescTopLeftStateEvent] showState:" + mbVar.f213583b + ", event feedId:" + v.t(mbVar.f213582a) + ", observer feedId:" + v.t(hVar2.f12657f), null);
                    if (mbVar.f213582a == hVar2.f12657f) {
                        int i16 = mbVar.f213583b;
                        o0[] o0VarArr = o0.f429658d;
                        boolean z16 = false;
                        if (i16 == 0) {
                            l0 l0Var = hVar2.f12658g;
                            if (l0Var != null && l0Var.f429628r == 15) {
                                z16 = true;
                            }
                            if (z16) {
                                hVar2.s();
                            }
                        } else if (i16 == 1) {
                            l0 l0Var2 = hVar2.f12658g;
                            if (l0Var2 != null && l0Var2.f429628r == 1) {
                                z16 = true;
                            }
                            if (z16 && (view = hVar2.f12655d) != null) {
                                hVar2.f(250L, view, true, hVar2.f12666r);
                            }
                        }
                    }
                }
                return true;
            }
        };
    }
}
