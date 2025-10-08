package qq2;

import bd0.p1;
import com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mega_video.MegaVideoFinderCallback;
import dl.qm;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnFinderFeedInfoUpdatedEvent f339098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f339099e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(OnFinderFeedInfoUpdatedEvent onFinderFeedInfoUpdatedEvent, h0 h0Var) {
        super(0);
        this.f339098d = onFinderFeedInfoUpdatedEvent;
        this.f339099e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        xq2.p pVar;
        MegaVideoFinderCallback megaVideoFinderCallback;
        xq2.p pVar2;
        MegaVideoFinderCallback megaVideoFinderCallback2;
        OnFinderFeedInfoUpdatedEvent onFinderFeedInfoUpdatedEvent = this.f339098d;
        if (ah0.v.Y(onFinderFeedInfoUpdatedEvent.f51917g.f213927a) != 0) {
            h0 h0Var = this.f339099e;
            p1 p1Var = h0Var.f339055n;
            qm qmVar = onFinderFeedInfoUpdatedEvent.f51917g;
            if (p1Var != null && (pVar2 = (xq2.p) p1Var.j(xq2.p.class)) != null && (megaVideoFinderCallback2 = pVar2.f427037g) != null) {
                m2.j("MicroMsg.MegaVideoUniversalService", "InteractionUtil home feedUpdateListener event id:" + qmVar.f213927a + ", " + qmVar.f213930d + ", " + qmVar.f213928b, null);
                String localFeedId = qmVar.f213927a;
                kotlin.jvm.internal.o.f(localFeedId, "localFeedId");
                megaVideoFinderCallback2.onThumbFavStatusChanged(localFeedId, qmVar.f213930d, v.f339094d);
                String localFeedId2 = qmVar.f213927a;
                kotlin.jvm.internal.o.f(localFeedId2, "localFeedId");
                megaVideoFinderCallback2.onHeartLikeStatusChanged(localFeedId2, qmVar.f213928b, w.f339095d);
            }
            p1 p1Var2 = h0Var.f339056o;
            if (p1Var2 != null && (pVar = (xq2.p) p1Var2.j(xq2.p.class)) != null && (megaVideoFinderCallback = pVar.f427037g) != null) {
                m2.j("MicroMsg.MegaVideoUniversalService", "InteractionUtil player feedUpdateListener event id:" + qmVar.f213927a + ", " + qmVar.f213930d + ", " + qmVar.f213928b, null);
                String localFeedId3 = qmVar.f213927a;
                kotlin.jvm.internal.o.f(localFeedId3, "localFeedId");
                megaVideoFinderCallback.onThumbFavStatusChanged(localFeedId3, qmVar.f213930d, x.f339096d);
                String localFeedId4 = qmVar.f213927a;
                kotlin.jvm.internal.o.f(localFeedId4, "localFeedId");
                megaVideoFinderCallback.onHeartLikeStatusChanged(localFeedId4, qmVar.f213928b, y.f339097d);
            }
        }
        return oh5.f0.f319900a;
    }
}
