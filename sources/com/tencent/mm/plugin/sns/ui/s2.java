package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t2 f160536d;

    public s2(t2 t2Var) {
        this.f160536d = t2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$initView$1$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/FinderPicWidget$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        t2 t2Var = this.f160536d;
        intent.setClass(t2Var.f159994d, SnsUploadBrowseUI.class);
        intent.putExtra("k_need_delete", false);
        intent.putExtra("sns_gallery_position", 0);
        intent.putExtra("key_from_scene", 7);
        ArrayList arrayList2 = new ArrayList();
        SnsMethodCalculate.markStartTimeMs("access$getMediaPath$p", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        String str = t2Var.L;
        SnsMethodCalculate.markEndTimeMs("access$getMediaPath$p", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        arrayList2.add(str);
        intent.putExtra("sns_gallery_temp_paths", arrayList2);
        t2Var.f159994d.startActivityForResult(intent, 7);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/FinderPicWidget$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$initView$1$1");
    }
}
