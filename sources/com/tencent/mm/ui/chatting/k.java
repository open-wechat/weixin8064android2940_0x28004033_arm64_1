package com.tencent.mm.ui.chatting;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189663d;

    public k(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189663d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.ui.chatting.k$$a
            @Override // di5.a
            public final Object invoke() {
                AppAttachNewDownloadUI.L6(this.f189664d.f189663d);
                return null;
            }
        };
        int i16 = AppAttachNewDownloadUI.S1;
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189663d;
        boolean z16 = false;
        if (appAttachNewDownloadUI.D.contains(".apk")) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(appAttachNewDownloadUI.getContext(), 1, 2, false);
            o3Var.m(appAttachNewDownloadUI.getResources().getString(R.string.f46319sg), appAttachNewDownloadUI.getResources().getString(R.string.f45765bt));
            o3Var.o(0);
            oj.o0(o3Var.C.getPaint(), 0.8f);
            o3Var.u(appAttachNewDownloadUI.getResources().getColor(R.color.a0c));
            l lVar = new l(appAttachNewDownloadUI, o3Var);
            m mVar = new m(appAttachNewDownloadUI, aVar, o3Var);
            o3Var.D = lVar;
            o3Var.E = mVar;
            o3Var.q(appAttachNewDownloadUI.getString(R.string.dt9));
            TextView textView = new TextView(appAttachNewDownloadUI);
            textView.setText(R.string.dt8);
            textView.setTextColor(appAttachNewDownloadUI.getColor(R.color.f35557fa));
            textView.setTextSize(14.0f);
            o3Var.j(textView);
            o3Var.A();
            z16 = true;
        }
        if (!z16) {
            AppAttachNewDownloadUI.L6(appAttachNewDownloadUI);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
