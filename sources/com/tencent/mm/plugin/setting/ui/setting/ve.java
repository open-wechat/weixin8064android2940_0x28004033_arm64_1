package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ve implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsManageAuthUI f152118d;

    public ve(SettingsManageAuthUI settingsManageAuthUI) {
        this.f152118d = settingsManageAuthUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i16 + i17 == i18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageAuthUI", "scroll to the end", null);
            SettingsManageAuthUI settingsManageAuthUI = this.f152118d;
            byte[] bArr = settingsManageAuthUI.f151102n;
            if (bArr != null) {
                rg0.j1.d().g(new lp3.c0(bArr));
                settingsManageAuthUI.f151102n = null;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
