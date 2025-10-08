package dc4;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.view.TimelineEditorDragRectView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j0 extends ki3.a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final View f210022f;

    /* renamed from: g, reason: collision with root package name */
    public final TimelineEditorDragRectView f210023g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f210024h;

    /* renamed from: i, reason: collision with root package name */
    public final View f210025i;

    /* renamed from: m, reason: collision with root package name */
    public RectF f210026m;

    /* renamed from: n, reason: collision with root package name */
    public RectF f210027n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        View viewFindViewById = parent.findViewById(R.id.gws);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f210022f = viewFindViewById;
        View viewFindViewById2 = parent.findViewById(R.id.cmy);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TimelineEditorDragRectView timelineEditorDragRectView = (TimelineEditorDragRectView) viewFindViewById2;
        this.f210023g = timelineEditorDragRectView;
        this.f210024h = parent.getContext();
        View viewFindViewById3 = parent.findViewById(R.id.gwk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f210025i = viewFindViewById3;
        this.f210026m = new RectF(0.0f, 0.0f, is4.a.B(r3) * 1.0f, is4.a.k(r3) * 1.0f);
        this.f210027n = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById4 = timelineEditorDragRectView.findViewById(R.id.o86);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        new ki3.q((ImageView) viewFindViewById4, status).f289930e = "HalfScreenBack";
        timelineEditorDragRectView.findViewById(R.id.d8o).setOnClickListener(new h0(this));
        viewFindViewById3.setOnClickListener(new i0(status));
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        TimelineEditorDragRectView timelineEditorDragRectView = this.f210023g;
        if (timelineEditorDragRectView.getVisibility() != 0 || this.f210025i.getVisibility() != 0) {
            return false;
        }
        timelineEditorDragRectView.setVisibility(4);
        View view = this.f210022f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "onBackPress", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "onBackPress", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ui3.z.p(this.f289929d, ui3.y.f373243s2, null, 2, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.gws) {
            ui3.z.p(this.f289929d, ui3.y.f373240r2, null, 2, null);
            View view2 = this.f210022f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f210023g.setVisibility(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorHalfScreenPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
