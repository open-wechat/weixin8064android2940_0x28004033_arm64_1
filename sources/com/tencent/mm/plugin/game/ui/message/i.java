package com.tencent.mm.plugin.game.ui.message;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class i implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ HashMap f133118d;

    /* renamed from: e */
    public final /* synthetic */ k f133119e;

    public i(k kVar, HashMap map) {
        this.f133119e = kVar;
        this.f133118d = map;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        HashMap map = this.f133118d;
        map.put("tab", "2");
        map.put("actionstatus", "1");
        k kVar = this.f133119e;
        com.tencent.mm.game.report.l.c(kVar.f133129d.f133131d.getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX, 2, 2, kVar.f133129d.f133131d.f133040e, com.tencent.mm.game.report.l.b(map));
    }
}
