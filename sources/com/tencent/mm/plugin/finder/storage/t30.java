package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class t30 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f120431a;

    public t30(String contextId, String clickTabContextId, MMActivity context, int i16, kotlin.jvm.internal.i iVar) {
        contextId = (i16 & 1) != 0 ? "" : contextId;
        clickTabContextId = (i16 & 2) != 0 ? "" : clickTabContextId;
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(context, "context");
        this.f120431a = context;
    }
}
