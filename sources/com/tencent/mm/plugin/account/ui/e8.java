package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e8 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69499d;

    public e8(MMFBFriendUI mMFBFriendUI) {
        this.f69499d = mMFBFriendUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MMFBFriendUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MMFBFriendUI mMFBFriendUI = this.f69499d;
        rz0.d0 d0Var = (rz0.d0) mMFBFriendUI.f69152f.getItem(i16 - mMFBFriendUI.f69151e.getHeaderViewsCount());
        int i17 = d0Var.f350897d;
        if (i17 == 100 || i17 == 101) {
            Intent intent = new Intent();
            String str = d0Var.f350898e;
            if (str == null) {
                str = "";
            }
            intent.putExtra("Contact_User", str);
            String str2 = d0Var.f350899f;
            if (str2 == null) {
                str2 = "";
            }
            intent.putExtra("Contact_Nick", str2);
            intent.putExtra("Contact_KFacebookId", d0Var.f350894a);
            String str3 = d0Var.f350895b;
            intent.putExtra("Contact_KFacebookName", str3 != null ? str3 : "");
            intent.putExtra("Contact_Scene", 31);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, mMFBFriendUI);
        }
        if (d0Var.f350897d == 102) {
            ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MMFBFriendUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MMFBFriendUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
