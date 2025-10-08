package ns2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.FTSMainUI;
import com.tencent.mm.plugin.fts.ui.k2;
import com.tencent.mm.plugin.fts.ui.p0;
import com.tencent.mm.plugin.fts.ui.widget.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f314027a;

    public e(g gVar) {
        this.f314027a = gVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.p0
    public final void a(k2 k2Var, boolean z16, boolean z17, Boolean bool, boolean z18, boolean z19) {
        n nVar;
        n nVar2;
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] onRelevantSearchAdded: isFromAdapter=" + z16 + ", isSugTop=" + bool + ", isRelevantResult=" + z18, null);
        g gVar = this.f314027a;
        if (z18) {
            g.I3(this.f314027a, bool, z16, false, 4, null);
            o.d(bool);
            if (!bool.booleanValue() || (nVar2 = gVar.f314031e) == null) {
                return;
            }
            nVar2.r();
            return;
        }
        if (z18 || bool.booleanValue()) {
            return;
        }
        if (!gVar.R3() && (nVar = gVar.f314031e) != null) {
            Context context = nVar.getContext();
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
            FTSMainUI fTSMainUI = (FTSMainUI) context;
            View viewR = fTSMainUI.getController().r(R.id.tbe);
            if (viewR != null && viewR.getVisibility() == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewR, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideControlBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewR.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewR, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideControlBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewR2 = fTSMainUI.getController().r(R.id.tbc);
                if (viewR2 != null) {
                    viewR2.requestLayout();
                }
            }
        }
        g.I3(this.f314027a, Boolean.FALSE, false, true, 2, null);
    }
}
