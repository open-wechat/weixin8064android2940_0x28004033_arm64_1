package ei2;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.qa;
import qb2.xc;
import wq4.al2;
import yc2.h0;
import yc2.h4;
import yc2.n3;

/* loaded from: classes.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f221565d;

    public o(p pVar) {
        this.f221565d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$showBottomBar$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f221565d;
        p.C3(pVar, 2);
        xc xcVar = pVar.f221569g;
        boolean z16 = false;
        if (xcVar != null && xcVar.f335141h == 2) {
            z16 = true;
        }
        if (z16) {
            ((h0) ((qa) n0.c(qa.class))).getClass();
            h4 h4Var = h0.f433913i;
            n3 n3Var = n3.f434167o;
            h4Var.getClass();
            h4Var.f433944c0 = n3Var;
        }
        pVar.getClass();
        d05.e.launchUI$default(pVar, null, null, new f(pVar, null), 3, null);
        Activity context = pVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        z3.f97244a.b(String.valueOf(al2VarJ3.getInteger(5)), al2VarJ3.getString(1), "chatroom_page_start_live", "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$showBottomBar$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
