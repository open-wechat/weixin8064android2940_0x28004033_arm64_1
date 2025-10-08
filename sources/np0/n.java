package np0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class n implements ho0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313161a;

    public n(j2 j2Var) {
        this.f313161a = j2Var;
    }

    @Override // ho0.c
    public void a(String requestId, List textResult, boolean z16) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(textResult, "textResult");
        j2.e4(this.f313161a, requestId, textResult, z16, true);
    }

    @Override // ho0.c
    public void b(String requestId, ho0.u state) {
        pq0.i iVarG;
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(state, "state");
        j2 j2Var = this.f313161a;
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 == null || (iVarG = pq0.i0.g(a0VarT4, requestId)) == null) {
            pq0.a0 a0VarT42 = j2Var.t4();
            iVarG = a0VarT42 != null ? a0VarT42.I : null;
        }
        if (iVarG != null) {
            iVarG.a(state);
        }
        com.tencent.mm.sdk.platformtools.m2.j("NarrationPanelUIC", "updateNarrationRecognitionState: requestId: " + requestId + ", state: " + state.name(), null);
        d dVar = (d) j2Var.f65158w;
        if (dVar != null) {
            View viewFindViewWithTag = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338320s);
            View viewFindViewWithTag2 = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(a.f313056d);
            if (state == ho0.u.f263605i) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewWithTag, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewWithTag2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewWithTag, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewWithTag2, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "updateReRecognizeOptState$plugin_mj_template_release", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/audio/services/RecognitionState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        j2Var.A4();
    }

    @Override // ho0.c
    public void c(String requestId, List textResult, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(textResult, "textResult");
        j2.e4(this.f313161a, requestId, textResult, z16, z17);
    }
}
