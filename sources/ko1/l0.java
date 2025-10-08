package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class l0 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d */
    public final TextView f292201d;

    /* renamed from: e */
    public final /* synthetic */ CleanCacheNewUI f292202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(CleanCacheNewUI cleanCacheNewUI, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292202e = cleanCacheNewUI;
        View viewFindViewById = root.findViewById(R.id.mzv);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f292201d = (TextView) viewFindViewById;
        root.findViewById(R.id.bz2).setOnClickListener(this);
        lq1.a.c(root);
        lq1.a.h(root, "cache_remove_before_tips");
        String str = cleanCacheNewUI.f90275n;
        if (str == null) {
            kotlin.jvm.internal.o.o("cleanSessionID");
            throw null;
        }
        lq1.a.i(root, "cache_remove_sessionid", str);
        lq1.a.k(root, 16, 32903);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$BannerViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f292202e.f90269e;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList(k0Var.f292111d);
        Iterator it = arrayList2.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((m0) it.next()).f292221a == -5) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 >= 0) {
            arrayList2.remove(i16);
            k0Var.f292111d = arrayList2;
            k0Var.notifyItemRemoved(i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$BannerViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
