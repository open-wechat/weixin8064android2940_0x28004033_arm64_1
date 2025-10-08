package hp2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.o04;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f264277d;

    public w(y yVar) {
        this.f264277d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostMixMediaWidget$showVideoThumb$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f264277d;
        yVar.getClass();
        o04 o04Var = new o04();
        ArrayList arrayList2 = yVar.f264289v;
        kotlin.jvm.internal.o.d(arrayList2);
        int i16 = 0;
        for (Object obj : arrayList2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            o04Var.getList(0).add(yVar.m(i16, (String) obj));
            i16 = i17;
        }
        Intent intent = new Intent();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = yVar.f264162d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.plugin.finder.assist.j0.rd((com.tencent.mm.plugin.finder.assist.j0) mVarC, (Activity) context, intent, o04Var, null, false, false, 48, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostMixMediaWidget$showVideoThumb$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
