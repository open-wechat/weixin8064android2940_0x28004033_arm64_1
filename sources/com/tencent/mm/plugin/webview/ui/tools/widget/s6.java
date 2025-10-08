package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.vi5;

/* loaded from: classes6.dex */
public class s6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vi5 f177362d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f177363e;

    public s6(u6 u6Var, vi5 vi5Var, ImageView imageView) {
        this.f177362d = vi5Var;
        this.f177363e = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebAuthorizeDialog$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vi5 vi5Var = this.f177362d;
        int i16 = vi5Var.f412559f;
        ImageView imageView = this.f177363e;
        if (i16 == 2) {
            imageView.setImageResource(R.raw.login_auth_state_not_selected);
            vi5Var.f412559f = 1;
        } else if (i16 == 1) {
            imageView.setImageResource(R.raw.login_auth_state_default_select);
            vi5Var.f412559f = 2;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebAuthorizeDialog$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
