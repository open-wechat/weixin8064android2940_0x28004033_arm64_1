package com.tencent.mm.plugin.game.ui.message;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ HashMap f133104d;

    /* renamed from: e */
    public final /* synthetic */ k f133105e;

    public g(k kVar, HashMap map) {
        this.f133105e = kVar;
        this.f133104d = map;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        HashMap map = this.f133104d;
        map.put("tab", "1");
        map.put("actionstatus", "1");
        k kVar = this.f133105e;
        com.tencent.mm.game.report.l.c(kVar.f133129d.f133131d.getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX, 2, 2, kVar.f133129d.f133131d.f133040e, com.tencent.mm.game.report.l.b(map));
    }
}
