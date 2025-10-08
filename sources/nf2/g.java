package nf2;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310854d;

    /* renamed from: e */
    public final /* synthetic */ s0 f310855e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f310856f;

    public g(q qVar, s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f310854d = qVar;
        this.f310855e = s0Var;
        this.f310856f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshMoreIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f310855e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f310854d.u(context, this.f310856f, s0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshMoreIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
