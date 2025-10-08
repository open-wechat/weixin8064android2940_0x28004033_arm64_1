package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ky4.b f308435d;

    public d0(ky4.b bVar) {
        this.f308435d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingMultiView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intentPutExtra = new Intent().putExtra("Chat_Readonly", true).putExtra("Chat_BackBtnStyle", 0).putExtra("KMultiRecordPreviewViewModel", this.f308435d.toXml()).putExtra("kHalfScreenClearTop", false);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        intentPutExtra.putExtra("KHalfScreenUIC", ((gx4.m) ((wm.o) bv4.n0.c(wm.o.class))).aa(4));
        lw.e0 e0Var = (lw.e0) bv4.n0.c(lw.e0.class);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((kw.o) e0Var).aa(context, "preview@fackuser", intentPutExtra);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingMultiView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
