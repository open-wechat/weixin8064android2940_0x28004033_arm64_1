package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s f215902d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout f215903e;

    /* renamed from: f */
    public final /* synthetic */ rs.b f215904f;

    public r(s sVar, FrameLayout frameLayout, rs.b bVar) {
        this.f215902d = sVar;
        this.f215903e = frameLayout;
        this.f215904f = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailFileItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f215903e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f215902d.q(context, this.f215904f);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFileItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
