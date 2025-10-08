package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338637d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338637d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        ru1.m.f349666b = !ru1.m.f349666b;
        RecyclerView recyclerView = this.f338637d.g;
        c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.emoji.debug.EmojiDebugUI.DebugAdapter");
        ((g) adapter).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
