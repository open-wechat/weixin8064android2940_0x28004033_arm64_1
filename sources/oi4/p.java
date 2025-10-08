package oi4;

import android.view.View;
import com.tencent.mm.autogen.events.CircleToSearchClient2WebEvent;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.sdk.platformtools.m2;
import dl.y2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(2);
        this.f320044d = mMFTSImageRecognitionUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yh4.n nVar;
        String status = (String) obj;
        String str = (String) obj2;
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.MMFTSImageRecognitionUI", "yptest statusListener " + status + ' ' + str, null);
        if (kotlin.jvm.internal.o.b(status, "STATE_WILL_CHANGE_HEIGHT") ? true : kotlin.jvm.internal.o.b(status, "STATE_DID_CHANGE_HEIGHT")) {
            CircleToSearchClient2WebEvent circleToSearchClient2WebEvent = new CircleToSearchClient2WebEvent();
            float f16 = str != null ? Float.parseFloat(str) : 0.0f;
            yh4.n.f436977e.getClass();
            if (f16 == 0.2f) {
                nVar = yh4.n.f436979g;
            } else {
                if (f16 == 0.65f) {
                    nVar = yh4.n.f436980h;
                } else {
                    nVar = f16 == 1.0f ? yh4.n.f436981i : yh4.n.f436978f;
                }
            }
            MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320044d;
            int i16 = mMFTSImageRecognitionUI.f171623e;
            y2 y2Var = circleToSearchClient2WebEvent.f51406g;
            y2Var.f214621a = i16;
            y2Var.f214622b = (String) ph5.c1.j(new oh5.l("STATE_WILL_CHANGE_HEIGHT", "heightWillChange"), new oh5.l("STATE_DID_CHANGE_HEIGHT", "heightDidChange")).get(status);
            y2Var.f214623c = String.valueOf(yh.l0.a(ph5.c1.j(new oh5.l("screenType", nVar.f436983d), new oh5.l("visibleHeight", Float.valueOf(f16 * ((Number) ((oh5.n) mMFTSImageRecognitionUI.f171625g).getValue()).intValue())))));
            circleToSearchClient2WebEvent.e();
            if (kotlin.jvm.internal.o.b(status, "STATE_DID_CHANGE_HEIGHT")) {
                yh4.n nVar2 = yh4.n.f436981i;
                if (nVar == nVar2) {
                    ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(mMFTSImageRecognitionUI.Q6(), mMFTSImageRecognitionUI.P6(), tb0.o0.f362987m);
                }
                View view = (View) ((oh5.n) mMFTSImageRecognitionUI.f171628m).getValue();
                int i17 = nVar == nVar2 ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$initSearchHalfScreen$statusListener$1", "invoke", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$initSearchHalfScreen$statusListener$1", "invoke", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
