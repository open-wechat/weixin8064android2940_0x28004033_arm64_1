package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.plugin.webview.ui.tools.widget.w3;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class g2 extends w3 {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f171810e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f171811f;

    /* renamed from: g, reason: collision with root package name */
    public final String f171812g;

    public g2(WeakReference controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f171810e = controller;
        this.f171811f = oh5.h.a(new f2(this));
        this.f171812g = "MicroMsg.WebViewController.SceneEndCallbacker:" + e();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean Ze(com.tencent.mm.plugin.webview.stub.h hVar) {
        String str = "onSceneEnd, instance hashcode = " + hashCode();
        String str2 = this.f171812g;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (hVar == null) {
            return true;
        }
        int i16 = hVar.getData().getInt("scene_end_listener_hash_code");
        com.tencent.mm.sdk.platformtools.m2.j(str2, "get hash code = %d, self hash code = %d", Integer.valueOf(i16), Integer.valueOf(e()));
        com.tencent.mm.sdk.platformtools.m2.j(str2, "edw onSceneEnd, type = " + hVar.getType() + ", errCode = " + hVar.getErrCode() + ", errType = " + hVar.mf(), null);
        if (i16 != e()) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "hash code not equal", null);
            return false;
        }
        c3 c3Var = (c3) this.f171810e.get();
        if (c3Var == null) {
            return true;
        }
        int type = hVar.getType();
        if (type == 106) {
            c3.e1(c3Var, 106);
            c3Var.E0();
            return true;
        }
        if (type != 666) {
            return true;
        }
        c3.e1(c3Var, i31.i.CTRL_INDEX);
        c3Var.E0();
        return true;
    }

    public final int e() {
        return ((Number) this.f171811f.getValue()).intValue();
    }
}
