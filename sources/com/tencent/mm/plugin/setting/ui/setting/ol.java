package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class ol implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f151883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pl f151884e;

    public ol(pl plVar, String str) {
        this.f151884e = plVar;
        this.f151883d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f151883d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "delete %s", str);
        pl plVar = this.f151884e;
        plVar.f151914a.f151286s = true;
        nt0.wb wbVar = nt0.wb.f314525c;
        wbVar.j(str);
        ((HashMap) plVar.f151914a.f151287t).remove(str);
        SwitchAccountGridView switchAccountGridView = plVar.f151914a.f151276f;
        ArrayList arrayList = (ArrayList) switchAccountGridView.f152304m;
        if (arrayList.contains(str)) {
            int iIndexOf = arrayList.indexOf(str);
            arrayList.remove(str);
            ((ArrayList) switchAccountGridView.f152305n).remove(iIndexOf);
            ((ArrayList) switchAccountGridView.f152306o).remove(iIndexOf);
        }
        plVar.f151914a.P6();
        plVar.f151914a.f151276f.b();
        if (plVar.f151914a.f151284q == 0) {
            if (((HashSet) wbVar.e()).size() > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 1, 4, wbVar.g(), wbVar.f(), vn.w0.k());
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 0, 4, wbVar.g(), wbVar.f(), vn.w0.k());
            }
        }
    }
}
