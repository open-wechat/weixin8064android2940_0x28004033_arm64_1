package fm1;

import android.app.ProgressDialog;
import android.view.View;
import com.tencent.mm.plugin.card.ui.CardShopUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f231679d;

    /* renamed from: e */
    public final /* synthetic */ boolean f231680e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f231681f;

    /* renamed from: g */
    public final /* synthetic */ j0 f231682g;

    public h0(j0 j0Var, String str, boolean z16, ArrayList arrayList) {
        this.f231682g = j0Var;
        this.f231679d = str;
        this.f231680e = z16;
        this.f231681f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set;
        synchronized (this.f231682g.f231693d) {
            set = (Set) ((HashMap) this.f231682g.f231693d).get(this.f231679d);
        }
        if (set == null || set.size() <= 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(set);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            if (i0Var != null) {
                boolean z16 = this.f231680e;
                ArrayList arrayList = this.f231681f;
                CardShopUI cardShopUI = (CardShopUI) i0Var;
                ProgressDialog progressDialog = cardShopUI.f89526f;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                    cardShopUI.f89526f = null;
                }
                if (arrayList != null) {
                    arrayList.size();
                }
                if (!z16) {
                    m2.e("MicroMsg.CardShopUI", "onGotCardShop fail", null);
                } else if (arrayList == null || arrayList.size() == 0) {
                    m2.e("MicroMsg.CardShopUI", "list == null || list.size() == 0", null);
                } else {
                    ArrayList arrayList2 = cardShopUI.f89527g;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        View view = cardShopUI.f89533p;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardShopUI", "onGotCardShop", "(ZLjava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardShopUI", "onGotCardShop", "(ZLjava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view2 = cardShopUI.f89533p;
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardShopUI", "onGotCardShop", "(ZLjava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardShopUI", "onGotCardShop", "(ZLjava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    cardShopUI.f89531n.notifyDataSetChanged();
                }
            }
        }
    }
}
