package com.tencent.mm.plugin.game.chatroom.ui;

import androidx.lifecycle.k0;
import java.util.List;

/* loaded from: classes9.dex */
public final class p implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f130452d;

    public p(t tVar) {
        this.f130452d = tVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.o.d(list);
        this.f130452d.v(list);
    }
}
