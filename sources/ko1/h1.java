package ko1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class h1 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public int f292026d;

    /* renamed from: e, reason: collision with root package name */
    public final CheckBox f292027e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f292028f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f292029g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CleanCacheSubListUI f292030h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(CleanCacheSubListUI cleanCacheSubListUI, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292030h = cleanCacheSubListUI;
        View viewFindViewById = root.findViewById(R.id.bxf);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f292027e = (CheckBox) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.odf);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        this.f292028f = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.mzv);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        this.f292029g = (TextView) viewFindViewById3;
        root.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        CheckBox checkBox = this.f292027e;
        boolean z16 = !checkBox.isChecked();
        checkBox.setChecked(z16);
        CleanCacheSubListUI cleanCacheSubListUI = this.f292030h;
        g1 g1Var = cleanCacheSubListUI.f90292f;
        if (g1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        g1Var.f292014e[this.f292026d] = z16;
        cleanCacheSubListUI.f90294h = true;
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
