package ni3;

import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes7.dex */
public final class e implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f311589d;

    public e(f fVar) {
        this.f311589d = fVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        View childAt;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/doodle/MultiTalkScreenDoodlePlugin$refreshDoodleLayout$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
        a aVar = (a) view;
        int type = aVar.getType();
        f fVar = this.f311589d;
        if (type == fVar.f311595i) {
            fVar.a(aVar.getType());
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/doodle/MultiTalkScreenDoodlePlugin$refreshDoodleLayout$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        fVar.f311595i = aVar.getType();
        fVar.a(aVar.getType());
        int i17 = 0;
        for (Object obj : fVar.f311591e) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            if (i17 == i16) {
                GridView gridView = fVar.f311594h;
                View childAt2 = gridView != null ? gridView.getChildAt(i17) : null;
                o.e(childAt2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                if (!((a) childAt2).f311579h) {
                    GridView gridView2 = fVar.f311594h;
                    childAt = gridView2 != null ? gridView2.getChildAt(i17) : null;
                    o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                    ((a) childAt).setHasSelected(true);
                }
            } else {
                GridView gridView3 = fVar.f311594h;
                View childAt3 = gridView3 != null ? gridView3.getChildAt(i17) : null;
                o.e(childAt3, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                if (((a) childAt3).f311579h) {
                    GridView gridView4 = fVar.f311594h;
                    childAt = gridView4 != null ? gridView4.getChildAt(i17) : null;
                    o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.doodle.ClickBigImageView");
                    ((a) childAt).setHasSelected(false);
                }
            }
            i17 = i18;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/doodle/MultiTalkScreenDoodlePlugin$refreshDoodleLayout$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
