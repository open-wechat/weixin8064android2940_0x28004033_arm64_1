package com.tencent.mm.ui.chatting;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class e2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooterCustom f188491d;

    public e2(ChatFooterCustom chatFooterCustom) {
        this.f188491d = chatFooterCustom;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChatFooterCustom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooterCustom chatFooterCustom = this.f188491d;
        chatFooterCustom.f186544h.a();
        ImageView imageView = (ImageView) view;
        if (imageView.getTag() == null) {
            imageView.setTag(new Object());
            imageView.setImageResource(R.drawable.ap_);
            int i16 = 0;
            while (i16 < chatFooterCustom.f186550q) {
                View childAt = chatFooterCustom.f186540d.getChildAt(i16);
                int i17 = i16 >= 3 ? 0 : 8;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                Collections.reverse(arrayList2);
                ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChatFooterCustom$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/ui/chatting/ChatFooterCustom$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                i16++;
            }
        } else {
            imageView.setTag(null);
            imageView.setImageResource(R.drawable.ap9);
            int i18 = 0;
            while (i18 < chatFooterCustom.f186550q) {
                View childAt2 = chatFooterCustom.f186540d.getChildAt(i18);
                int i19 = i18 < 3 ? 0 : 8;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(i19));
                Collections.reverse(arrayList3);
                ie0.a.d(childAt2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChatFooterCustom$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(childAt2, "com/tencent/mm/ui/chatting/ChatFooterCustom$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                i18++;
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChatFooterCustom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
