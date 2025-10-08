package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes7.dex */
public class t implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qc f77943a;

    public t(w wVar, qc qcVar) {
        this.f77943a = qcVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        this.f77943a.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
