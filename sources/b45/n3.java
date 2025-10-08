package b45;

import android.util.SparseArray;
import android.view.View;
import android.widget.AbsListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n3 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f12220d = new SparseArray(0);

    /* renamed from: e, reason: collision with root package name */
    public int f12221e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12222f;

    public n3(SelectConversationUI selectConversationUI) {
        this.f12222f = selectConversationUI;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        int i19;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/SelectConversationUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        SelectConversationUI selectConversationUI = this.f12222f;
        com.tencent.mm.ui.contact.o6 o6Var = selectConversationUI.V1;
        if (o6Var != null) {
            ?? r102 = o6Var.f194126u;
            RelativeLayout relativeLayout = selectConversationUI.D;
            int i26 = 0;
            if (relativeLayout != null) {
                if (i16 > r102) {
                    relativeLayout.setVisibility(0);
                    if (selectConversationUI.V1.G) {
                        selectConversationUI.E.setBackground(selectConversationUI.getContext().getResources().getDrawable(R.drawable.agd));
                        selectConversationUI.F.setBackground(selectConversationUI.getContext().getResources().getDrawable(R.drawable.agd));
                    }
                } else {
                    relativeLayout.setVisibility(8);
                }
            }
            this.f12221e = i16;
            View childAt = absListView.getChildAt(0);
            if (childAt != null) {
                SparseArray sparseArray = this.f12220d;
                c3 c3Var = (c3) sparseArray.get(i16);
                if (c3Var == null) {
                    c3Var = new c3(this);
                }
                c3Var.f12000a = childAt.getHeight();
                c3Var.f12001b = childAt.getTop();
                sparseArray.append(i16, c3Var);
                int i27 = 0;
                while (true) {
                    i19 = this.f12221e;
                    if (i26 >= i19) {
                        break;
                    }
                    c3 c3Var2 = (c3) sparseArray.get(i26);
                    if (c3Var2 != null) {
                        i27 += c3Var2.f12000a;
                    }
                    i26++;
                }
                c3 c3Var3 = (c3) sparseArray.get(i19);
                if (c3Var3 == null) {
                    c3Var3 = new c3(this);
                }
                int i28 = i27 - c3Var3.f12001b;
                View view = selectConversationUI.f193528n;
                if (view != null) {
                    view.setY(-i28);
                }
                MultiSelectContactView multiSelectContactView = selectConversationUI.f193526i;
                if (multiSelectContactView != null) {
                    multiSelectContactView.setY(-i28);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/SelectConversationUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/SelectConversationUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/transmit/SelectConversationUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
