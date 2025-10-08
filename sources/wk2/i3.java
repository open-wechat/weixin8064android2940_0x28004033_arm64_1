package wk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import wq4.f15;

/* loaded from: classes3.dex */
public final class i3 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f392929d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f392930e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392931f;

    public i3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var) {
        this.f392929d = b4Var;
        this.f392930e = eVar;
        this.f392931f = m0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        b4 b4Var = this.f392929d;
        b4Var.getClass();
        qd2.m0 m0Var = this.f392931f;
        f15 f15Var = (f15) m0Var.f335606v.getCustom(76);
        View viewInflate = LayoutInflater.from(b4Var.itemView.getContext()).inflate(R.layout.e4_, (ViewGroup) null);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.dum);
        TextView textView = (TextView) viewInflate.findViewById(R.id.rbw);
        if (f15Var != null && f15Var.getBoolean(1)) {
            weImageView.setImageResource(R.raw.finder_live_thumb_filled);
        } else {
            weImageView.setImageResource(R.raw.finder_live_thumb_outlined);
        }
        f15 f15Var2 = (f15) m0Var.f335606v.getCustom(76);
        if (f15Var2 == null || (string = f15Var2.getString(3)) == null) {
            string = "";
        }
        textView.setText(string);
        tw4.d5 d5Var = new tw4.d5(viewInflate, -2, -2, true);
        viewInflate.setOnClickListener(new h3(m0Var, b4Var, this.f392930e, d5Var));
        View itemView = b4Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        viewInflate.measure(0, 0);
        d5Var.setOutsideTouchable(true);
        d5Var.setFocusable(true);
        int[] iArr = new int[2];
        itemView.getLocationOnScreen(iArr);
        d5Var.showAtLocation(itemView, 0, (iArr[0] + (itemView.getWidth() / 2)) - (viewInflate.getMeasuredWidth() / 2), (iArr[1] + (itemView.getHeight() / 2)) - (viewInflate.getMeasuredHeight() / 2));
        f15 f15Var3 = (f15) m0Var.f335606v.getCustom(76);
        b4.p(b4Var, "\u62c7\u6307\u8d5e", m0Var, false, (f15Var3 == null || f15Var3.getBoolean(1)) ? false : true);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
