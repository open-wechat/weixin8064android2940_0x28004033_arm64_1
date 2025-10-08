package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class ms implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f159951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ns f159952e;

    public ms(ns nsVar, String str) {
        this.f159952e = nsVar;
        this.f159951d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$74$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$74$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ns nsVar = this.f159952e;
        Intent intent = new Intent(nsVar.f160047h, (Class<?>) SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", nsVar.f160045f.getUserName());
        intent.putExtra("INTENT_SNS_LOCAL_ID", nsVar.f160045f.localid);
        intent.putExtra("INTENT_FROMGALLERY", false);
        intent.putExtra("intent_show_collapse_info", true);
        intent.putExtra("intent_content_collapse_hint", this.f159951d);
        SnsTimeLineUI snsTimeLineUI = nsVar.f160047h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(snsTimeLineUI, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$74$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        snsTimeLineUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(snsTimeLineUI, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$74$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.sns.storage.p1.a(nsVar.f160046g);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$74$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$74$1");
    }
}
