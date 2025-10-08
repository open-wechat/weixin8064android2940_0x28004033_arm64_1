package hf2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import pp2.k9;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f261212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261214f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1 f261215g;

    public u0(Context context, int i16, String str, v1 v1Var) {
        this.f261212d = context;
        this.f261213e = i16;
        this.f261214f = str;
        this.f261215g = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$showMemberBecomeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Context context = this.f261212d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        boolean zD = ff2.f.f228669a.d(Integer.valueOf(this.f261213e));
        String str = this.f261214f;
        if (zD) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).gf(context, intent, str);
        } else {
            e65.d dVarS = ah0.v.S(new if2.c(al2VarJ3, this.f261214f, 0, 4, null).j(), new t0(context, intent, str));
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            dVarS.m((MMFinderUI) context);
        }
        this.f261215g.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$showMemberBecomeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
