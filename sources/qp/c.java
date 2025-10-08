package qp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f338588a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f338589b;

    /* renamed from: c, reason: collision with root package name */
    public di5.a f338590c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(EmojiDebugUI emojiDebugUI, String title, di5.a valueGetter, di5.a aVar) {
        super(emojiDebugUI);
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(valueGetter, "valueGetter");
        this.f338591d = emojiDebugUI;
        this.f338588a = title;
        this.f338589b = valueGetter;
        this.f338590c = aVar;
    }

    @Override // qp.a
    public void a() {
        c2 adapter;
        di5.a aVar = this.f338590c;
        if (aVar != null) {
            aVar.invoke();
        }
        RecyclerView recyclerView = this.f338591d.g;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // qp.a
    public String c() {
        return this.f338588a;
    }

    @Override // qp.a
    public String d() {
        return (String) this.f338589b.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(EmojiDebugUI emojiDebugUI, String title, String value, di5.a aVar) {
        this(emojiDebugUI, title, new b(value), aVar);
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(value, "value");
    }
}
