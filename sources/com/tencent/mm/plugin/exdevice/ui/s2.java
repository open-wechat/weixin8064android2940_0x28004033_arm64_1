package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceFollowsUI f94111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f94112e;

    public s2(ExdeviceFollowsUI exdeviceFollowsUI, r2 r2Var) {
        this.f94111d = exdeviceFollowsUI;
        this.f94112e = r2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI$FollowItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceFollowsUI exdeviceFollowsUI = this.f94111d;
        Intent intent = new Intent(exdeviceFollowsUI, (Class<?>) ExdeviceProfileUI.class);
        intent.putExtra(gl.d4.COL_USERNAME, this.f94112e.f94094e.f397674e);
        exdeviceFollowsUI.startActivityForResult(intent, exdeviceFollowsUI.f93738o);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI$FollowItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
