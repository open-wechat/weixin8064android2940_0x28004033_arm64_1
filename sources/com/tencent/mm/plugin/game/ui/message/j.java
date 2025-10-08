package com.tencent.mm.plugin.game.ui.message;

import android.content.DialogInterface;
import com.tencent.mm.plugin.game.p1;
import java.util.HashMap;
import vt2.s1;

/* loaded from: classes9.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ HashMap f133124d;

    /* renamed from: e */
    public final /* synthetic */ k f133125e;

    public j(k kVar, HashMap map) {
        this.f133125e = kVar;
        this.f133124d = map;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((p1) ((s1) bv4.n0.c(s1.class))).ga().O0(2);
        k kVar = this.f133125e;
        r rVar = kVar.f133129d.f133131d.f133047o;
        if (rVar != null) {
            rVar.a();
        }
        HashMap map = this.f133124d;
        map.put("tab", "2");
        map.put("actionstatus", "2");
        com.tencent.mm.game.report.l.c(kVar.f133129d.f133131d.getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX, 2, 2, kVar.f133129d.f133131d.f133040e, com.tencent.mm.game.report.l.b(map));
    }
}
