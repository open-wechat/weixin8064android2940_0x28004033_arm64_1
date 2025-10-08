package fe2;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qb2.dd;

/* loaded from: classes.dex */
public final class u4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f228347e;

    public u4(l5 l5Var, Integer num) {
        this.f228346d = l5Var;
        this.f228347e = num;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        Object next;
        td2.c cVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = ((zd2.d4) this.f228346d.c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        l5 l5Var = this.f228346d;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (x8.D0(((xd2.p) next).f422719a, ((zd2.v0) l5Var.c(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
        }
        boolean z16 = next != null;
        if (z16) {
            l5 l5Var2 = this.f228346d;
            AppCompatActivity appCompatActivity = l5Var2.f389182b;
            if ((appCompatActivity instanceof Activity) && (cVar = l5Var2.f389183c) != null) {
                kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
                cVar.showAlertDialog(appCompatActivity, "", this.f228346d.f389182b.getResources().getString(R.string.eij), "");
            }
        } else {
            dd ddVarH = this.f228346d.h();
            if (ddVarH != null) {
                AppCompatActivity appCompatActivity2 = this.f228346d.f389182b;
                kotlin.jvm.internal.o.e(appCompatActivity2, "null cannot be cast to non-null type android.app.Activity");
                ((qb2.e4) ddVarH).q(appCompatActivity2, false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f228346d.f228160f, "scene:" + this.f228347e + ", click ok linking:" + z16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
