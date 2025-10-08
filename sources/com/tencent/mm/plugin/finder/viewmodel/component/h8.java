package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes.dex */
public final class h8 implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f126531d;

    public h8(String promptText) {
        kotlin.jvm.internal.o.g(promptText, "promptText");
        this.f126531d = promptText;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return h8.class.getName().hashCode();
    }
}
