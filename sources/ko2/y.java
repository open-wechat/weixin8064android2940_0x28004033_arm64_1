package ko2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.gf1;
import wq4.if1;
import wq4.ms0;
import wq4.rv1;

/* loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f292721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f292722e;

    public y(rv1 rv1Var, e0 e0Var) {
        this.f292721d = rv1Var;
        this.f292722e = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("#tv_do_not_show_notice click noticeid=");
        rv1 rv1Var = this.f292721d;
        sb6.append(rv1Var.getString(4));
        m2.j("FinderLiveNoticeBigCardWidget", sb6.toString(), null);
        gf1 gf1Var = new gf1();
        gf1Var.set(1, i4.f235504a.a(8652));
        gf1Var.set(2, 1);
        LinkedList list = gf1Var.getList(3);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 0);
        if1 if1Var = new if1();
        if1Var.set(0, rv1Var.getString(4));
        if1Var.set(1, 1);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(if1Var.toByteArray()));
        list.add(ms0Var);
        ma5.g gVarJ = gf1Var.d().j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new x(rv1Var, this.f292722e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
