package ns2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import hl.x;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rs2.b1;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f314025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f314026e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Boolean bool, Boolean bool2) {
        super(1);
        this.f314025d = bool;
        this.f314026e = bool2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        View view2;
        View view3;
        b1 newDataItem = (b1) obj;
        o.g(newDataItem, "newDataItem");
        View viewFindViewById = null;
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] dataItem created, adjusting header visibility", null);
        if (!this.f314025d.booleanValue()) {
            x xVar = newDataItem.m().f349160a;
            if (xVar != null && (view = xVar.f263036a) != null) {
                View viewFindViewById2 = view.findViewById(R.id.trr);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById3 = view.findViewById(R.id.sro);
                if (viewFindViewById3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        } else if (this.f314026e.booleanValue()) {
            x xVar2 = newDataItem.m().f349160a;
            if (xVar2 != null && (view3 = xVar2.f263036a) != null) {
                viewFindViewById = view3.findViewById(R.id.trr);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                View view4 = viewFindViewById;
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "hideRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "hideRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            x xVar3 = newDataItem.m().f349160a;
            if (xVar3 != null && (view2 = xVar3.f263036a) != null) {
                viewFindViewById = view2.findViewById(R.id.sro);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view5 = viewFindViewById;
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "hideDivideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem", "hideDivideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return f0.f319900a;
    }
}
