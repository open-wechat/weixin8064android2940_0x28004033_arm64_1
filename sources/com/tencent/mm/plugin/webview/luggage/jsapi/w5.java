package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class w5 implements lj4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l6 f172469a;

    public w5(l6 l6Var) {
        this.f172469a = l6Var;
    }

    @Override // lj4.e
    public void f(Bundle bundle) {
        l6 l6Var = this.f172469a;
        if (bundle == null) {
            ((n5) l6Var.f172359f).a(false, null);
            return;
        }
        HashMap map = new HashMap();
        String string = bundle.getString("media_id");
        String string2 = bundle.getString("media_url");
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        map.put("serverId", string);
        if (string2 == null) {
            string2 = "";
        }
        map.put("mediaUrl", string2);
        ((n5) l6Var.f172359f).a(true, map);
    }

    @Override // lj4.e
    public void g(Bundle bundle) {
    }
}
