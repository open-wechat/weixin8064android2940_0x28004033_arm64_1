package j52;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;
import dz0.qa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import tw4.u7;
import wq4.gw3;

/* loaded from: classes.dex */
public final class t1 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f277230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f277231b;

    public t1(v1 v1Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f277230a = v1Var;
        this.f277231b = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        Object next;
        v1 v1Var = this.f277230a;
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "[OnResultListener] hasSetResult:" + z16, null);
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f277231b;
        b0Var.B = null;
        b0Var.f198850t = null;
        b0Var.d();
        View view = (View) ((oh5.n) v1Var.f277259q).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showChooseTargetLevelDialog$2", "onResult", "(ZLjava/lang/Object;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showChooseTargetLevelDialog$2", "onResult", "(ZLjava/lang/Object;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewF3 = v1Var.F3();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewF3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showChooseTargetLevelDialog$2", "onResult", "(ZLjava/lang/Object;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showChooseTargetLevelDialog$2", "onResult", "(ZLjava/lang/Object;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            Integer num = (Integer) v1Var.I3().get(obj);
            int iIntValue = num != null ? num.intValue() : 0;
            Iterator it = v1Var.I.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((gw3) next).getInteger(0) == iIntValue) {
                        break;
                    }
                }
            }
            gw3 gw3Var = (gw3) next;
            if ((gw3Var != null ? gw3Var.getLong(1) : Database.DictDefaultMatchValue) - v1Var.F > v1Var.f277248J) {
                AppCompatActivity activity = v1Var.getActivity();
                AppCompatActivity activity2 = v1Var.getActivity();
                qa qaVar = (qa) bv4.n0.c(qa.class);
                long j16 = v1Var.f277248J;
                ((f12.a1) qaVar).getClass();
                u7.m(activity, activity2.getString(R.string.dif, md2.k4.f304092a.T(j16, 4)));
            } else {
                md2.k4.f304092a.S2(3);
                v1Var.L = iIntValue;
                v1Var.K3(null);
                v1.E3(v1Var, "showChooseTargetLevelDialog");
            }
        }
        v1Var.K3(null);
    }
}
