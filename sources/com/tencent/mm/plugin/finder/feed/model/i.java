package com.tencent.mm.plugin.finder.feed.model;

import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f102069d;

    public i(n nVar) {
        this.f102069d = nVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        n nVar = this.f102069d;
        if (i16 == 1000) {
            n.a(nVar, it);
            return true;
        }
        if (i16 == 1003) {
            n.a(nVar, it);
            return true;
        }
        if (i16 != 1001) {
            return true;
        }
        Object obj = it.obj;
        oh5.l lVar = obj instanceof oh5.l ? (oh5.l) obj : null;
        n.b(nVar, lVar != null ? (ArrayList) lVar.f319907d : null, 15);
        n.b(nVar, lVar != null ? (ArrayList) lVar.f319908e : null, 16);
        return true;
    }
}
