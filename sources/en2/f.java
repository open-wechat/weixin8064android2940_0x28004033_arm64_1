package en2;

import com.tencent.mm.plugin.finder.video.plugin.view.FinderFilterLayoutManager;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ RecordTypeSelectView f222218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(RecordTypeSelectView recordTypeSelectView) {
        super(1);
        this.f222218d = recordTypeSelectView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RecordTypeSelectView recordTypeSelectView = this.f222218d;
        recordTypeSelectView.f123019f = iIntValue;
        l lVar = recordTypeSelectView.f123022i;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(iIntValue));
        }
        recordTypeSelectView.f123020g.notifyDataSetChanged();
        FinderFilterLayoutManager finderFilterLayoutManager = recordTypeSelectView.f123021h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList);
        ie0.a.d(finderFilterLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/view/RecordTypeSelectView$itemClickListener$1", "invoke", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        finderFilterLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderFilterLayoutManager, "com/tencent/mm/plugin/finder/video/plugin/view/RecordTypeSelectView$itemClickListener$1", "invoke", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        return f0.f319900a;
    }
}
