package k10;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.f f285545d;

    public c(com.tencent.mm.ui.widget.dialog.f fVar) {
        this.f285545d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/preview/BaseForwardMsgPreviewUIC$onCreate$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f285545d.a();
        ie0.a.h(this, "com/tencent/mm/feature/forward/preview/BaseForwardMsgPreviewUIC$onCreate$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
