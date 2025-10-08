package wd2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import dz0.na;
import java.util.ArrayList;
import tw4.u7;
import wq4.al2;
import wq4.qr1;
import wq4.qt4;
import wq4.tr1;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f391012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tr1 f391013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f391014f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f391015g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f391016h;

    public p(q qVar, tr1 tr1Var, long j16, al2 al2Var, String str) {
        this.f391012d = qVar;
        this.f391013e = tr1Var;
        this.f391014f = j16;
        this.f391015g = al2Var;
        this.f391016h = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC$onCreate$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((Number) a20.f118939a.v().p()).intValue() <= 0) {
            u7.makeText(view.getContext(), view.getContext().getResources().getString(R.string.cn9), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC$onCreate$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        qr1 qr1Var = new qr1();
        qr1Var.set(0, this.f391016h);
        qr1Var.set(5, Boolean.FALSE);
        na naVar = (na) bv4.n0.c(na.class);
        AppCompatActivity activity = this.f391012d.getActivity();
        tr1 tr1Var = this.f391013e;
        qt4 qt4Var = (qt4) tr1Var.getCustom(11);
        int integer = qt4Var != null ? qt4Var.getInteger(0) : 0;
        String string = tr1Var.getString(0);
        if (string == null) {
            string = "";
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Ca(activity, integer, qr1Var, string, this.f391014f, this.f391015g, false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Md((yc2.p0) mVarC, yc2.c4.f433789q, "", null, 0, null, 28, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC$onCreate$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
