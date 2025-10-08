package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class mb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f194971e;

    public mb(ServiceNotifyConversationUI serviceNotifyConversationUI, String str) {
        this.f194971e = serviceNotifyConversationUI;
        this.f194970d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("Search_Scene", 2);
        q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
        AppCompatActivity context = this.f194971e.getContext();
        ((o10.u) qVar).getClass();
        es2.n.p(context, ".ui.FTSServiceNotifyUI", intent);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 6, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, 0, this.f194970d);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
