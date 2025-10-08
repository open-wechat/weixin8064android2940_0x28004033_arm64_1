package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x4 {

    /* renamed from: a */
    public SnsAdClick f173133a;

    /* renamed from: b */
    public int f173134b;

    /* renamed from: c */
    public final ArrayList f173135c = new ArrayList();

    public void a() {
        ArrayList arrayList = this.f173135c;
        try {
            if (!arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("reportAdH5Load", new ArrayList<>(arrayList));
                bundle.putInt("errCode", this.f173134b);
                bundle.putParcelable("snsAdClick", this.f173133a);
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, w4.f173103d.getClass(), null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewReporter", e16, "", new Object[0]);
        }
        this.f173133a = null;
        arrayList.clear();
    }
}
