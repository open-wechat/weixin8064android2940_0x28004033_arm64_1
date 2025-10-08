package ku1;

import android.app.ProgressDialog;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class p implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294114d;

    public p(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        this.f294114d = emojiStoreV3HomeBaseFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ProgressDialog progressDialog;
        Integer num = (Integer) obj;
        EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294114d;
        String str = emojiStoreV3HomeBaseFragment.f92902d;
        int i16 = emojiStoreV3HomeBaseFragment.S().f294093q;
        boolean z16 = false;
        if (num != null && num.intValue() == i16) {
            mu1.s sVarP = this.f294114d.P();
            com.tencent.mm.plugin.emoji.model.q qVar = this.f294114d.S().f294084e;
            if (qVar == null) {
                sVarP.getClass();
            } else {
                sVarP.f307066r = qVar;
                ArrayList arrayList = sVarP.f307058g;
                arrayList.clear();
                arrayList.addAll(ph5.n0.Q0(qVar.f92203a));
                sVarP.f307061m.clear();
                sVarP.notifyDataSetChanged();
            }
            EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment2 = this.f294114d;
            if (emojiStoreV3HomeBaseFragment2.f92917v) {
                emojiStoreV3HomeBaseFragment2.f92917v = false;
                rd5.u0 u0Var = rd5.t0.f344539d;
                o oVar = new o(this.f294114d);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(oVar, 500L, false);
                return;
            }
            return;
        }
        int i17 = this.f294114d.S().f294094r;
        if (num != null && num.intValue() == i17) {
            EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment3 = this.f294114d;
            ProgressDialog progressDialog2 = emojiStoreV3HomeBaseFragment3.f92910o;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                z16 = true;
            }
            if (!z16 || (progressDialog = emojiStoreV3HomeBaseFragment3.f92910o) == null) {
                return;
            }
            progressDialog.dismiss();
            return;
        }
        int i18 = this.f294114d.S().f294097u;
        if (num != null && num.intValue() == i18) {
            EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment4 = this.f294114d;
            View view = emojiStoreV3HomeBaseFragment4.f92912q;
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = emojiStoreV3HomeBaseFragment4.f92913r;
            if (view2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RecyclerView recyclerView = emojiStoreV3HomeBaseFragment4.f92909n;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        int i19 = this.f294114d.S().f294095s;
        if (num != null && num.intValue() == i19) {
            this.f294114d.W();
            return;
        }
        int i26 = this.f294114d.S().f294096t;
        if (num != null && num.intValue() == i26) {
            this.f294114d.W();
            return;
        }
        int i27 = this.f294114d.S().f294098v;
        if (num != null && num.intValue() == i27) {
            EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment5 = this.f294114d;
            View view3 = emojiStoreV3HomeBaseFragment5.f92912q;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = emojiStoreV3HomeBaseFragment5.f92913r;
            if (view4 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RecyclerView recyclerView2 = emojiStoreV3HomeBaseFragment5.f92909n;
            if (recyclerView2 == null) {
                return;
            }
            recyclerView2.setVisibility(0);
        }
    }
}
