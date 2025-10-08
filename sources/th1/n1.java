package th1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* loaded from: classes7.dex */
public final class n1 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f364505d;

    public n1(o1 o1Var) {
        this.f364505d = o1Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        o1 o1Var = this.f364505d;
        h1 h1Var = o1Var.f364513d;
        com.tencent.mm.ui.contact.item.d item = h1Var != null ? h1Var.getItem(i16) : null;
        if (item == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        m2.j("RoamSearchContactUIC", "try to toggle selection of " + item.f193927r, null);
        if (item.f193927r == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        ft4.f fVarD3 = o1Var.f364516g;
        if (fVarD3 == null) {
            fVarD3 = o1Var.D3();
            o1Var.f364516g = fVarD3;
        }
        if (fVarD3 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        b2 b2Var = (b2) fVarD3.getState();
        String str = item.f193927r;
        kotlin.jvm.internal.o.f(str, "getContactUsername(...)");
        boolean zD = b2Var.d(str);
        for (z zVar : ((b2) fVarD3.getState()).f364426m) {
            if (kotlin.jvm.internal.o.b(zVar.f364565a, item.f193927r)) {
                fVarD3.v(new g2(!zD, zVar, null, 4, null));
                o1.I3(o1Var);
                ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$showSearchView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
