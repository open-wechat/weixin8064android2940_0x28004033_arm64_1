package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;

/* loaded from: classes7.dex */
public class k implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f78267a;

    public k(m mVar) {
        this.f78267a = mVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        m mVar = this.f78267a;
        if (mVar.f78278m.f78432g != i16) {
            return false;
        }
        mVar.f78273e.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
