package sq2;

import bo2.q;
import bo2.r;
import com.tencent.pigeon.finder.FinderHalfScreenCancelMode;
import com.tencent.pigeon.finder.FinderHalfScreenFlutterAPI;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends co2.h {

    /* renamed from: b */
    public final /* synthetic */ g f357956b;

    public f(g gVar) {
        this.f357956b = gVar;
    }

    @Override // co2.i
    public void b(q layout) {
        o.g(layout, "layout");
        FinderHalfScreenFlutterAPI finderHalfScreenFlutterAPI = this.f357956b.f357959f;
        if (finderHalfScreenFlutterAPI != null) {
            finderHalfScreenFlutterAPI.onHalfScreenCancel(e.f357955d);
        }
    }

    @Override // co2.i
    public void f(q layout, r closeAction) {
        FinderHalfScreenCancelMode finderHalfScreenCancelMode;
        o.g(layout, "layout");
        o.g(closeAction, "closeAction");
        super.f(layout, closeAction);
        int iOrdinal = closeAction.ordinal();
        if (iOrdinal == 0) {
            finderHalfScreenCancelMode = FinderHalfScreenCancelMode.UNKNOWN;
        } else if (iOrdinal == 1) {
            finderHalfScreenCancelMode = FinderHalfScreenCancelMode.CLICK_BG;
        } else if (iOrdinal == 2) {
            finderHalfScreenCancelMode = FinderHalfScreenCancelMode.DRAG;
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            finderHalfScreenCancelMode = FinderHalfScreenCancelMode.BACK_PRESSED;
        }
        g gVar = this.f357956b;
        if (finderHalfScreenCancelMode == gVar.f357962i) {
            return;
        }
        gVar.f357962i = finderHalfScreenCancelMode;
        Objects.toString(gVar.f357959f);
        FinderHalfScreenFlutterAPI finderHalfScreenFlutterAPI = gVar.f357959f;
        if (finderHalfScreenFlutterAPI != null) {
            finderHalfScreenFlutterAPI.onHalfScreenCancelModelUpdate(finderHalfScreenCancelMode, new a(gVar));
        }
    }
}
