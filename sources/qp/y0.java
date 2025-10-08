package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f338687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(r4 r4Var, EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338687d = r4Var;
        this.f338688e = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        c2 adapter;
        this.f338687d.putBoolean("multi_thread", !r0.getBoolean("multi_thread", false));
        RecyclerView recyclerView = this.f338688e.g;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
