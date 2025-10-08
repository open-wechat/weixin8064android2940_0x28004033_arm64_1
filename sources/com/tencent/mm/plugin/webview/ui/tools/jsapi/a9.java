package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.rc;

/* loaded from: classes.dex */
public final class a9 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b9 f174867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174868b;

    public a9(b9 b9Var, gj4.y2 y2Var) {
        this.f174867a = b9Var;
        this.f174868b = y2Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "onResult: " + i16, null);
        gj4.y2 y2Var = this.f174868b;
        b9 b9Var = this.f174867a;
        if (i16 == -1) {
            b9Var.f174895a.j5(y2Var, "ok", ph5.c1.j(new oh5.l("err_msg", "ok"), new oh5.l("uploadResult", "uploadFinished"), new oh5.l("totalSize", "0")));
        } else {
            b9Var.f174895a.j5(y2Var, "ok", ph5.c1.j(new oh5.l("err_msg", "ok"), new oh5.l("uploadResult", "uploading"), new oh5.l("totalSize", "0")));
        }
    }
}
