package tn2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f365980d;

    public a(c cVar) {
        this.f365980d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFavDrawer finderFavDrawerH = this.f365980d.h();
        if (finderFavDrawerH.q()) {
            finderFavDrawerH.n(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
