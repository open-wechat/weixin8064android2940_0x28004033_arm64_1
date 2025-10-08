package vz4;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.qm;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x1 f387765d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387766e;

    /* renamed from: f */
    public final /* synthetic */ EmojiInfo f387767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(x1 x1Var, i8 i8Var, EmojiInfo emojiInfo) {
        super(1);
        this.f387765d = x1Var;
        this.f387766e = i8Var;
        this.f387767f = emojiInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z1 it = (z1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ImageView imageView = it.f387803c;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("tickImageView");
            throw null;
        }
        if (imageView == null) {
            kotlin.jvm.internal.o.o("tickImageView");
            throw null;
        }
        imageView.setVisibility(8);
        boolean z16 = this.f387766e.S0() < 2;
        x1 x1Var = this.f387765d;
        x1Var.V(it, z16, true);
        if (ru1.m.q(this.f387767f)) {
            View viewB = it.b();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiTo$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiTo$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewB2 = it.b();
            if (x1Var.f192094u == null) {
                x1Var.f192094u = new qm(x1Var.f192092s);
            }
            viewB2.setOnClickListener(x1Var.f192094u);
        } else {
            View viewB3 = it.b();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiTo$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$ChattingItemEmojiTo$filling$2", "invoke", "(Lcom/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemEmojiMvvm$EmojiItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
