package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f158603d;

    public g2(h2 h2Var) {
        this.f158603d = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/ExceprtWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        h2 h2Var = this.f158603d;
        String strO = h2.o(h2Var);
        if (strO == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        arrayList2.add(strO);
        Intent intent = new Intent();
        intent.setClass(h2Var.f159994d, SnsUploadBrowseUI.class);
        intent.putExtra("sns_gallery_position", 0);
        intent.putExtra("sns_gallery_temp_paths", arrayList2);
        intent.putExtra("key_from_scene", 7);
        intent.putExtra("k_need_delete", h2Var.f159994d.getIntent().getBooleanExtra("k_need_delete", true));
        h2Var.f159994d.startActivityForResult(intent, 7);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ExceprtWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$2");
    }
}
