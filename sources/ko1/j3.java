package ko1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j3 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public int f292078d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f292079e;

    /* renamed from: f, reason: collision with root package name */
    public final CheckBox f292080f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d4 f292081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(d4 d4Var, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292081g = d4Var;
        View viewFindViewById = root.findViewById(R.id.gzf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f292079e = (TextView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.gz5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f292080f = (CheckBox) viewFindViewById2;
        this.itemView.setTag(this);
        this.itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$HeaderViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailNewAdapter.HeaderViewHolder");
        j3 j3Var = (j3) tag;
        boolean z16 = !j3Var.f292080f.isChecked();
        d4 d4Var = this.f292081g;
        d4Var.getClass();
        int i16 = j3Var.f292078d;
        oh5.l lVarY = d4Var.y(i16);
        int iIntValue = ((Number) lVarY.f319907d).intValue();
        int iIntValue2 = ((Number) lVarY.f319908e).intValue();
        if (z16) {
            int iNextClearBit = iIntValue - 1;
            while (true) {
                iNextClearBit = d4Var.f291935h.nextClearBit(iNextClearBit + 1);
                if (iNextClearBit >= iIntValue2) {
                    break;
                }
                d4Var.f291936i += ((jo1.l) d4Var.f291932e.get(iNextClearBit)).f281570a;
                d4Var.f291937m++;
            }
        } else {
            int iNextSetBit = iIntValue - 1;
            while (true) {
                iNextSetBit = d4Var.f291935h.nextSetBit(iNextSetBit + 1);
                if (iNextSetBit < 0 || iNextSetBit >= iIntValue2) {
                    break;
                }
                d4Var.f291936i -= ((jo1.l) d4Var.f291932e.get(iNextSetBit)).f281570a;
                d4Var.f291937m--;
            }
        }
        d4Var.f291935h.set(iIntValue, iIntValue2, z16);
        j3Var.f292080f.setChecked(z16);
        d4Var.notifyItemRangeChanged(i16 + iIntValue + 1, iIntValue2 - iIntValue, "");
        d4Var.f291931d.X6(d4Var.f291936i, d4Var.f291932e.size(), d4Var.f291937m);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$HeaderViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
