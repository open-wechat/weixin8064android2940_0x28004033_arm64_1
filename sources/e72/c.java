package e72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f219515d;

    /* renamed from: e */
    public final /* synthetic */ int f219516e;

    /* renamed from: f */
    public final /* synthetic */ g f219517f;

    public c(m mVar, int i16, g gVar) {
        this.f219515d = mVar;
        this.f219516e = i16;
        this.f219517f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/bottomoption/FinderLiveVisitorBottomFolderPanel$mAdapter$2$1$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f219515d.f(this.f219516e);
        com.tencent.mm.plugin.finder.live.widget.d0.h(this.f219517f, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/bottomoption/FinderLiveVisitorBottomFolderPanel$mAdapter$2$1$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
