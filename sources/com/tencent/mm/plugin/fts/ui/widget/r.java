package com.tencent.mm.plugin.fts.ui.widget;

import org.json.JSONException;

/* loaded from: classes9.dex */
public final class r implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ts2.f f129975a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f129976b;

    public r(ts2.f fVar, s sVar) {
        this.f129975a = fVar;
        this.f129976b = sVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() throws JSONException {
        String str = this.f129975a.f366801b;
        boolean zB = kotlin.jvm.internal.o.b(str, "add");
        s sVar = this.f129976b;
        if (zB) {
            sVar.f129978b.W3(ph4.a.f327346p, ph4.b.f327368t);
        } else if (kotlin.jvm.internal.o.b(str, "photo")) {
            sVar.f129978b.W3(ph4.a.f327346p, ph4.b.f327363o);
        }
    }
}
