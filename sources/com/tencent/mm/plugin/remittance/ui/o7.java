package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f148552f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f148553g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f148554h;

    public o7(RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, MMEditText mMEditText, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.h0 h0Var, ArrayList arrayList) {
        this.f148550d = remittanceRemarkInputHalfPage;
        this.f148551e = mMEditText;
        this.f148552f = c0Var;
        this.f148553g = h0Var;
        this.f148554h = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceRemarkInputHalfPage$showDialog$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("launch_from_remittance", true);
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = this.f148550d;
        remittanceRemarkInputHalfPage.f148247d.mmSetOnActivityResultCallback(new n7(this.f148551e, this.f148552f, this.f148553g, this.f148554h, remittanceRemarkInputHalfPage));
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage2 = this.f148550d;
        remittanceRemarkInputHalfPage2.f148247d.hideVKB(this.f148551e);
        intent.putExtra("enter_scene_address", 4);
        oq4.l.n(remittanceRemarkInputHalfPage2.f148247d, "address", ".ui.WalletSelectAddrUI", intent, 123);
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceRemarkInputHalfPage$showDialog$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
