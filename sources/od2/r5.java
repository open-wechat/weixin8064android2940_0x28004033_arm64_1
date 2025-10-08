package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderTagFlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.tj3;

/* loaded from: classes.dex */
public final class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f318516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f318517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f318518f;

    public r5(u5 u5Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f318516d = u5Var;
        this.f318517e = linkedList;
        this.f318518f = linkedList2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$RewardMemberViewHolder$addGiftItem$2$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u5 u5Var = this.f318516d;
        FinderTagFlowLayout finderTagFlowLayout = u5Var.f318615h;
        ((TextView) finderTagFlowLayout.getChildAt(finderTagFlowLayout.getChildCount() - 1).findViewById(R.id.fkg)).setText("x" + ((tj3) this.f318517e.get(0)).getInteger(1));
        Iterator it = this.f318518f.iterator();
        while (it.hasNext()) {
            u5Var.f318615h.addView((View) it.next());
        }
        u5Var.f318615h.setOnClickListener(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$RewardMemberViewHolder$addGiftItem$2$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
