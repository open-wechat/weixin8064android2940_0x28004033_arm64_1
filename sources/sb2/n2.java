package sb2;

import android.view.View;
import java.util.ArrayList;
import qb2.fd;
import qb2.hd;
import qb2.vc;
import wq4.jd1;

/* loaded from: classes3.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fd f354544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f354545e;

    public n2(fd fdVar, p2 p2Var) {
        this.f354544d = fdVar;
        this.f354545e = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemSysInfo$onBindSysMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jd1 jd1Var = ((vc) ((hd) this.f354544d)).f335038i;
        if (jd1Var != null) {
            r62.a aVar = this.f354545e.f342825a;
            kotlin.jvm.internal.o.d(view);
            aVar.d(view, jd1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemSysInfo$onBindSysMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
