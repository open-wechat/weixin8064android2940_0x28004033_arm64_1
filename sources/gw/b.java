package gw;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f256430d;

    public b(a aVar) {
        this.f256430d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/chatbot/widget/ChatBotHalfScreenDialog$buildClickableSpan$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f256430d.f256427b.onClick(view);
        ie0.a.h(this, "com/tencent/mm/feature/chatbot/widget/ChatBotHalfScreenDialog$buildClickableSpan$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
