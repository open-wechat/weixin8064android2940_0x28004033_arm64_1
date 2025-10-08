package nf2;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310862d;

    /* renamed from: e */
    public final /* synthetic */ s0 f310863e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f310864f;

    /* renamed from: g */
    public final /* synthetic */ int f310865g;

    public j(q qVar, s0 s0Var, BaseFinderFeed baseFinderFeed, int i16) {
        this.f310862d = qVar;
        this.f310863e = s0Var;
        this.f310864f = baseFinderFeed;
        this.f310865g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshPosterContact$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f310863e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f310862d.o(context, this.f310864f, 5, this.f310865g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshPosterContact$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
