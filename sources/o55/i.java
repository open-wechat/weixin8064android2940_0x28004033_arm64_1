package o55;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.base.MMListPopupWindow;
import java.util.ArrayList;
import tw4.t4;

/* loaded from: classes6.dex */
public class i implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f316717d;

    public i(r rVar) {
        this.f316717d = rVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        r rVar = this.f316717d;
        t4 t4Var = rVar.f316750x;
        if (t4Var != null) {
            if (!rVar.K || i16 < 1) {
                t4Var.onMMMenuItemSelected(rVar.f316752z.getItem(i16), i16);
            } else {
                t4Var.onMMMenuItemSelected(rVar.f316752z.getItem(i16 - 1), i16);
            }
        }
        MMListPopupWindow mMListPopupWindow = rVar.f316737h;
        if (mMListPopupWindow != null && mMListPopupWindow.f185879g.isShowing()) {
            rVar.f316737h.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
