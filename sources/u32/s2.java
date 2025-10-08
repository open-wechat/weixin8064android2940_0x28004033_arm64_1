package u32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.z7;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f369482d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369483e;

    public s2(LinkedList linkedList, c75.s0 s0Var) {
        this.f369482d = linkedList;
        this.f369483e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshRealNameRecommendAvatarLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList linkedList = this.f369482d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "click recommendAvatarLayout:%d", Integer.valueOf(linkedList.size()));
        Context context = this.f369483e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((z7) zVar.a((AppCompatActivity) context).a(z7.class)).D3(null, linkedList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshRealNameRecommendAvatarLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
