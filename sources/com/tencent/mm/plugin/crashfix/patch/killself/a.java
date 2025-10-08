package com.tencent.mm.plugin.crashfix.patch.killself;

import com.tencent.mm.app.l2;

/* loaded from: classes6.dex */
public class a implements l2 {

    /* renamed from: d */
    public final /* synthetic */ b f91246d;

    public a(b bVar) {
        this.f91246d = bVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        this.f91246d.f91247a = false;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        this.f91246d.f91247a = true;
    }
}
