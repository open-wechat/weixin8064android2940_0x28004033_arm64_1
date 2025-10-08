package db3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import im2.e0;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f209797d;

    public p(e eVar) {
        this.f209797d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initLocalPostStats$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Long l16 = this.f209797d.f209781d.f421964a;
        if (l16 != null) {
            FinderItem finderItemF = dl2.t.f214868a.f(l16.longValue());
            if (finderItemF != null) {
                ((rj2.p) ((w00.e) n0.c(w00.e.class))).getClass();
                e0.f270956a.q(finderItemF);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initLocalPostStats$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
