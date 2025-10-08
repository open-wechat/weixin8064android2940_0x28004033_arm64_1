package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Bundle;

/* loaded from: classes7.dex */
public class l implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f78270a;

    public l(m mVar) {
        this.f78270a = mVar;
    }

    @Override // ds2.x
    public void a(boolean z16, String str, Bundle bundle) {
        m mVar = this.f78270a;
        mVar.f78277i.putExtra("KSendGroupToDo", bundle.getBoolean("is_group_to_do"));
        mVar.f78277i.putExtra("custom_send_text", str);
        ue.h.a(mVar.f78272d.f78319a).g(mVar.f78278m.f78432g, z16 ? -1 : 0, mVar.f78277i);
    }
}
