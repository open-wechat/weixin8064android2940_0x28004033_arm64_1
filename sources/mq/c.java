package mq;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f306165d;

    public c(e eVar) {
        this.f306165d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/view/EmojiPanelBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f306165d.a();
        ie0.a.h(this, "com/tencent/mm/emoji/view/EmojiPanelBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
