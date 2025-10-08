package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallMsgUI f134413d;

    public k2(IPCallMsgUI iPCallMsgUI) {
        this.f134413d = iPCallMsgUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        IPCallMsgUI iPCallMsgUI = this.f134413d;
        bz2.g gVar = (bz2.g) iPCallMsgUI.f134162f.getItem(i16);
        if (!x8.K0(gVar.field_descUrl)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13780, Integer.valueOf(gVar.field_msgType));
            Intent intent = new Intent();
            intent.putExtra("rawUrl", gVar.field_descUrl);
            intent.putExtra("showShare", false);
            oq4.l.j(iPCallMsgUI, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
