package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76186d;

    /* renamed from: e */
    public final /* synthetic */ int f76187e;

    /* renamed from: f */
    public final /* synthetic */ h f76188f;

    public i(h hVar, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f76188f = hVar;
        this.f76186d = yVar;
        this.f76187e = i16;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.s("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram, user canceled", null);
        h hVar = this.f76188f;
        hVar.f76175g = true;
        hVar.D(this.f76186d, this.f76187e, -3, "fail cancel");
    }
}
