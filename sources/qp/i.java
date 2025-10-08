package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f338617a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f338618b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f338619c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(EmojiDebugUI emojiDebugUI, di5.a title, di5.a value, di5.a aVar) {
        super(emojiDebugUI);
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(value, "value");
        this.f338617a = title;
        this.f338618b = value;
        this.f338619c = aVar;
    }

    @Override // qp.a
    public void a() {
        di5.a aVar = this.f338619c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // qp.a
    public String c() {
        return (String) this.f338617a.invoke();
    }

    @Override // qp.a
    public String d() {
        return (String) this.f338618b.invoke();
    }
}
