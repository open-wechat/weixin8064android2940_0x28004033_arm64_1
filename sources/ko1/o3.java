package ko1;

import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.view.recyclerview.dragselect.GestureFoursquareRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class o3 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public int f292341d;

    /* renamed from: e, reason: collision with root package name */
    public int f292342e;

    /* renamed from: f, reason: collision with root package name */
    public final MMImageView f292343f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f292344g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f292345h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f292346i;

    /* renamed from: m, reason: collision with root package name */
    public final View f292347m;

    /* renamed from: n, reason: collision with root package name */
    public final CheckBox f292348n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d4 f292349o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(d4 d4Var, View root) throws Resources.NotFoundException {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292349o = d4Var;
        this.f292342e = -1;
        View viewFindViewById = root.findViewById(R.id.chd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f292343f = (MMImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.mzv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f292344g = textView;
        View viewFindViewById3 = root.findViewById(R.id.cut);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f292345h = textView2;
        View viewFindViewById4 = root.findViewById(R.id.oru);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f292346i = textView3;
        View viewFindViewById5 = root.findViewById(R.id.mkj);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f292347m = viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.mie);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f292348n = (CheckBox) viewFindViewById6;
        float dimension = d4Var.f291931d.getResources().getDimension(R.dimen.f36742ja);
        textView.setTextSize(0, dimension);
        textView2.setTextSize(0, dimension);
        textView3.setTextSize(0, dimension);
        View viewFindViewById7 = root.findViewById(R.id.saf);
        viewFindViewById7.setTag(this);
        viewFindViewById7.setOnClickListener(this);
        if (d4Var.f291939o) {
            viewFindViewById7.setOnLongClickListener(new k3(d4Var));
        }
        View viewFindViewById8 = root.findViewById(R.id.l3o);
        viewFindViewById8.setTag(this);
        viewFindViewById8.setOnClickListener(new l3(d4Var));
        if (d4Var.f291939o) {
            viewFindViewById8.setOnLongClickListener(new m3(d4Var));
        }
        ((GestureFoursquareRelativeLayout) root).setItemGestureListener(new n3(d4Var, this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailNewAdapter.ItemViewHolder");
        o3 o3Var = (o3) tag;
        boolean z16 = !o3Var.f292348n.isChecked();
        d4 d4Var = this.f292349o;
        if (d4Var.f291935h.get(o3Var.f292341d) != z16) {
            d4Var.f291935h.set(o3Var.f292341d, z16);
            o3Var.f292348n.setChecked(z16);
            jo1.l lVar = (jo1.l) d4Var.f291932e.get(o3Var.f292341d);
            if (z16) {
                View view = o3Var.f292347m;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "checkItem", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "checkItem", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                d4Var.f291937m++;
                d4Var.f291936i += lVar.f281570a;
            } else {
                View view2 = o3Var.f292347m;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "checkItem", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "checkItem", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                d4Var.f291937m--;
                d4Var.f291936i -= lVar.f281570a;
            }
            int i16 = o3Var.f292342e;
            if (i16 >= 0) {
                d4Var.notifyItemChanged(((Number) ((oh5.l) d4Var.f291933f.get(i16)).f319907d).intValue(), "");
            }
            d4Var.f291931d.X6(d4Var.f291936i, d4Var.f291932e.size(), d4Var.f291937m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
