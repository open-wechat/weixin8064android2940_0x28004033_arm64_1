package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.storage.y2;

/* loaded from: classes.dex */
public final class d implements tw4.d1 {

    /* renamed from: a */
    public final /* synthetic */ EmojiDebugUI f338595a;

    /* renamed from: b */
    public final /* synthetic */ e f338596b;

    public d(EmojiDebugUI emojiDebugUI, e eVar) {
        this.f338595a = emojiDebugUI;
        this.f338596b = eVar;
    }

    @Override // tw4.d1
    public final void a(int i16, int i17) {
        c2 adapter;
        e eVar = this.f338596b;
        y2 y2Var = eVar.f338601b;
        Object obj = eVar.f338603d.get(i17);
        boolean z16 = EmojiDebugUI.h;
        EmojiDebugUI emojiDebugUI = this.f338595a;
        emojiDebugUI.getClass();
        rg0.j1.u().d().x(y2Var, obj);
        RecyclerView recyclerView = emojiDebugUI.g;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}
