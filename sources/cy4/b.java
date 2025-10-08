package cy4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f206853d;

    public b(y yVar, View.OnClickListener onClickListener) {
        this.f206853d = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$ChatBotLeftBackBtnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        View.OnClickListener onClickListener = this.f206853d;
        if (onClickListener != null) {
            onClickListener.onClick(v16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$ChatBotLeftBackBtnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
