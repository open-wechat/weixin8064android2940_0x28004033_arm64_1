package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class hh implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f195720d;

    /* renamed from: e */
    public final /* synthetic */ jh f195721e;

    public hh(jh jhVar, String str) {
        this.f195721e = jhVar;
        this.f195720d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = 0;
        while (true) {
            jh jhVar = this.f195721e;
            if (i17 >= jhVar.f195842e.f195999h.size()) {
                return;
            }
            kh khVar = (kh) jhVar.f195842e.f195999h.get(i17);
            if (khVar != null) {
                String str = khVar.f195881a;
                String str2 = this.f195720d;
                if (str2.equals(str)) {
                    mh mhVar = jhVar.f195842e;
                    mhVar.f196000i.add((kh) mhVar.f195999h.remove(i17));
                    jhVar.f195842e.notifyDataSetChanged();
                    h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str2);
                    String str3 = b5VarDa == null ? "" : b5VarDa.field_appId;
                    if (jhVar.f195841d != 1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13796, 12, str3, "", 0, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
                        return;
                    } else {
                        String str4 = jhVar.f195842e.f195997f;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13798, 4, str3, 0, jhVar.f195842e.f195997f, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
                        return;
                    }
                }
            }
            i17++;
        }
    }
}
