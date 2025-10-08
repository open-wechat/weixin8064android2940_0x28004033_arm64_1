package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f146143d;

    /* renamed from: e */
    public final /* synthetic */ RecordMsgFileUI f146144e;

    public c1(RecordMsgFileUI recordMsgFileUI, String str) {
        this.f146144e = recordMsgFileUI;
        this.f146143d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgFileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f146143d);
        oq4.l.j(this.f146144e.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
