package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileOrQQHeaderView f143296d;

    public a(BindMobileOrQQHeaderView bindMobileOrQQHeaderView) {
        this.f143296d = bindMobileOrQQHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/BindMobileOrQQHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        BindMobileOrQQHeaderView bindMobileOrQQHeaderView = this.f143296d;
        intent.setClass(bindMobileOrQQHeaderView.getContext(), BindMContactIntroUI.class);
        intent.putExtra("key_upload_scene", 7);
        MMWizardActivity.O6(bindMobileOrQQHeaderView.getContext(), intent);
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/BindMobileOrQQHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
