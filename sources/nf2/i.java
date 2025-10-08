package nf2;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310858d;

    /* renamed from: e */
    public final /* synthetic */ s0 f310859e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f310860f;

    /* renamed from: g */
    public final /* synthetic */ int f310861g;

    public i(q qVar, s0 s0Var, BaseFinderFeed baseFinderFeed, int i16) {
        this.f310858d = qVar;
        this.f310859e = s0Var;
        this.f310860f = baseFinderFeed;
        this.f310861g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshPosterContact$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f310859e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f310858d.o(context, this.f310860f, 1, this.f310861g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshPosterContact$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
