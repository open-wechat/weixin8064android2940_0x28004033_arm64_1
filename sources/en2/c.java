package en2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordTypeSelectView f222214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f222215e;

    public c(RecordTypeSelectView recordTypeSelectView, int i16) {
        this.f222214d = recordTypeSelectView;
        this.f222215e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/view/RecordTypeSelectView$RecordTypeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((f) this.f222214d.f123023m).invoke(Integer.valueOf(this.f222215e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/view/RecordTypeSelectView$RecordTypeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
