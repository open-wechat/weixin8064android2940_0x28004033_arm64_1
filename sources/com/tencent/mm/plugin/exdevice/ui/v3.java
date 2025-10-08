package com.tencent.mm.plugin.exdevice.ui;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tv1.j f94158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f94159e;

    public v3(h4 h4Var, tv1.j jVar) {
        this.f94159e = h4Var;
        this.f94158d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h4 h4Var = this.f94159e;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = h4Var.f93930a.A;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        ExdeviceProfileUI exdeviceProfileUI = h4Var.f93930a;
        ArrayList<String> arrayList = this.f94158d.f367175q;
        exdeviceProfileUI.f93765m = arrayList;
        exdeviceProfileUI.f93767o.setAffectedUserInfo(arrayList);
    }
}
