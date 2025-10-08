package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class rk implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f151984d;

    public rk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f151984d = settingsSearchAuthUI;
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
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$6", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i16 + i17 == i18) {
            SettingsSearchAuthUI settingsSearchAuthUI = this.f151984d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "scroll to the end nexPageData: %s", settingsSearchAuthUI.f151238t);
            if (settingsSearchAuthUI.f151238t != null && settingsSearchAuthUI.f151242x.getVisibility() == 0) {
                SettingsSearchAuthUI.L6(settingsSearchAuthUI, settingsSearchAuthUI.f151235q, settingsSearchAuthUI.f151238t);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$6", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$6", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$6", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
