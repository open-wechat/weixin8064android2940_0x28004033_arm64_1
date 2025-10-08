package com.tencent.mm.plugin.exdevice.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e4 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f93899d;

    public e4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93899d = exdeviceProfileUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0137  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(android.widget.AbsListView r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.e4.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$17", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$17", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
