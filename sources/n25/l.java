package n25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dn4.m f308479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308480e;

    public l(dn4.m mVar, String str) {
        this.f308479d = mVar;
        this.f308480e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderLiveView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pz4.l lVar = pz4.l.f331996a;
        kotlin.jvm.internal.o.d(view);
        lVar.e(view, this.f308479d, this.f308480e);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderLiveView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
