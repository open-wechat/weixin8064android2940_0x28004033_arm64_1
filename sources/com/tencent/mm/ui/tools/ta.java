package com.tencent.mm.ui.tools;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ta implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197428b;

    public ta(ShowVideoUI showVideoUI, ArrayList arrayList) {
        this.f197428b = showVideoUI;
        this.f197427a = arrayList;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public void onShow() {
        if (this.f197428b.f196981r) {
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            ShowVideoUI showVideoUI = this.f197428b;
            ((u40.s) vVar).Fa(showVideoUI, showVideoUI.f196988y, showVideoUI.L, 2, 4, this.f197427a);
        }
    }
}
