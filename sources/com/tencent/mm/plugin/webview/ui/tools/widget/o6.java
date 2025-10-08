package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.vi5;

/* loaded from: classes6.dex */
public class o6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f177319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r6 f177320e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f177321f;

    public o6(v6 v6Var, LinkedList linkedList, r6 r6Var, com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f177319d = linkedList;
        this.f177320e = r6Var;
        this.f177321f = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebAuthorizeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.f177319d;
            if (i16 >= linkedList.size()) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_scope", arrayList2);
                this.f177320e.a(2, bundle);
                this.f177321f.dismiss();
                ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebAuthorizeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (((vi5) linkedList.get(i16)).f412559f == 2 || ((vi5) linkedList.get(i16)).f412559f == 3) {
                arrayList2.add(((vi5) linkedList.get(i16)).f412557d);
            }
            i16++;
        }
    }
}
