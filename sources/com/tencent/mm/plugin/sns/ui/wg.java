package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class wg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f160911d;

    public wg(SnsHeader snsHeader) {
        this.f160911d = snsHeader;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.h7 h7VarTa = com.tencent.mm.plugin.sns.model.l4.Ta();
        SnsHeader snsHeader = this.f160911d;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarTa).n(snsHeader.f157402f, true);
        if (d3VarN == null || !(d3VarN.u2() || snsHeader.f157407n)) {
            Intent intent = ((Activity) SnsHeader.a(snsHeader)).getIntent();
            intent.putExtra("Contact_User", snsHeader.f157402f);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, SnsHeader.a(snsHeader));
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", snsHeader.f157402f);
            String str = snsHeader.f157402f;
            if (str != null && str.length() > 0) {
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                int i16 = snsHeader.f157406m;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                intent2.putExtra("CONTACT_INFO_UI_SOURCE", i16 == 1 ? 6 : 1);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent2, SnsHeader.a(snsHeader));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$1");
    }
}
