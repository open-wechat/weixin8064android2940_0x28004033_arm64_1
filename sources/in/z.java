package in;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hl.m0 f271205d;

    public z(hl.m0 m0Var) {
        this.f271205d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingQuoteView$onUpdateViewModel$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f271205d.b().performClick();
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingQuoteView$onUpdateViewModel$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
