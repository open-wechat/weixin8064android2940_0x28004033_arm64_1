package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338599e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(EmojiDebugUI emojiDebugUI, int i16) {
        super(0);
        this.f338598d = emojiDebugUI;
        this.f338599e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        EmojiDebugUI.i = !EmojiDebugUI.i;
        RecyclerView recyclerView = this.f338598d.g;
        c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.emoji.debug.EmojiDebugUI.DebugAdapter");
        ((g) adapter).notifyItemChanged(this.f338599e);
        return oh5.f0.f319900a;
    }
}
