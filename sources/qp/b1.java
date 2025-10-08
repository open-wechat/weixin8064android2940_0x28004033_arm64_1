package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f338586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(r4 r4Var, EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338586d = r4Var;
        this.f338587e = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        c2 adapter;
        r4 r4Var = this.f338586d;
        r4Var.putBoolean("effect", true ^ r4Var.getBoolean("effect", true));
        RecyclerView recyclerView = this.f338587e.g;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
