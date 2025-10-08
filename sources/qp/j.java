package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class j extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f338622a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(EmojiDebugUI emojiDebugUI, String title) {
        super(emojiDebugUI);
        kotlin.jvm.internal.o.g(title, "title");
        this.f338622a = title;
    }

    @Override // qp.a
    public void a() {
    }

    @Override // qp.a
    public float b() {
        return 30.0f;
    }

    @Override // qp.a
    public String c() {
        return this.f338622a;
    }

    @Override // qp.a
    public String d() {
        return "";
    }
}
