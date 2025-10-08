package xw4;

import android.widget.AbsListView;
import com.tencent.mm.ui.bizchat.BizChatSearchUI;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public class a0 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f428012d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizChatSearchUI f428013e;

    public a0(BizChatSearchUI bizChatSearchUI) {
        this.f428013e = bizChatSearchUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatSearchUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i16 + i17 == i18) {
            this.f428012d = true;
        } else {
            this.f428012d = false;
        }
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatSearchUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatSearchUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && this.f428012d) {
            e0 e0Var = this.f428013e.f186343p;
            if (e0Var.D && e0Var.f() && !e0Var.F) {
                e0Var.F = true;
                n8.e().g(new cu0.e0(e0Var.f428029d, e0Var.f428031f, e0Var.M, null));
                e0Var.g();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatSearchUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
