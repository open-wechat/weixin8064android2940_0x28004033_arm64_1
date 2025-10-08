package com.tencent.mm.plugin.exdevice.ui;

import wq4.ch3;

/* loaded from: classes7.dex */
public class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tv1.l f93986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f93987e;

    public j6(ExdeviceRankInfoUI exdeviceRankInfoUI, tv1.l lVar) {
        this.f93987e = exdeviceRankInfoUI;
        this.f93986d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93987e;
        exdeviceRankInfoUI.f93790f.f93960e = exdeviceRankInfoUI.C;
        tv1.l lVar = this.f93986d;
        if (lVar.K() != null) {
            exdeviceRankInfoUI.R = ((ch3) lVar.K()).f396412w;
            exdeviceRankInfoUI.f93790f.g(exdeviceRankInfoUI.R);
        }
        exdeviceRankInfoUI.f93790f.notifyDataSetChanged();
        ExdeviceRankInfoUI.M6(exdeviceRankInfoUI);
        ExdeviceRankInfoUI.L6(exdeviceRankInfoUI, exdeviceRankInfoUI.S);
    }
}
