package p62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.ey1;

/* loaded from: classes2.dex */
public final class t7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325144d;

    public t7(l8 l8Var) {
        this.f325144d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$onSceneEnd$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pb pbVar = pb.f325059a;
        l8 l8Var = this.f325144d;
        int i17 = l8Var.f324929p0;
        List list = pb.f325061c;
        ArrayList arrayList2 = (ArrayList) list;
        Iterator it = arrayList2.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                i18 = -1;
                break;
            } else {
                if (((ey1) it.next()).getInteger(0) == i17) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        ey1 ey1Var = (i18 >= 0 && (i16 = i18 + 1) < arrayList2.size()) ? (ey1) arrayList2.get(i16) : (ey1) ph5.n0.X(list);
        if (ey1Var != null) {
            l8Var.j4(ey1Var);
            l8Var.i4();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$onSceneEnd$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
