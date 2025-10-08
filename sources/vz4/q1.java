package vz4;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.qm;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t1 f387739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(t1 t1Var) {
        super(1);
        this.f387739d = t1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z1 it = (z1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View viewB = it.b();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiFrom$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiFrom$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewB2 = it.b();
        t1 t1Var = this.f387739d;
        if (t1Var.f192003u == null) {
            t1Var.f192003u = new qm(t1Var.f192001s);
        }
        viewB2.setOnClickListener(t1Var.f192003u);
        return oh5.f0.f319900a;
    }
}
