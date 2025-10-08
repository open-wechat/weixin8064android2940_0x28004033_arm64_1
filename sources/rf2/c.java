package rf2;

import com.tencent.mm.autogen.events.FinderLiveShopMsgEvent;
import dl.vb;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.l;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f344912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar) {
        super(0);
        this.f344912d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShopMsgEvent finderLiveShopMsgEvent = new FinderLiveShopMsgEvent();
        vb vbVar = finderLiveShopMsgEvent.f51637g;
        vbVar.f214347a = (List) this.f344912d.f319908e;
        vbVar.f214348b = true;
        finderLiveShopMsgEvent.e();
        return f0.f319900a;
    }
}
