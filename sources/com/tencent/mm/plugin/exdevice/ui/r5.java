package com.tencent.mm.plugin.exdevice.ui;

import android.view.MotionEvent;
import java.util.List;

/* loaded from: classes7.dex */
public class r5 implements tw4.h5 {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceRankInfoUI f94097a;

    public r5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94097a = exdeviceRankInfoUI;
    }

    @Override // tw4.h5
    public boolean a(MotionEvent motionEvent) {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94097a;
        List list = exdeviceRankInfoUI.C;
        exdeviceRankInfoUI.N = (list == null || list.size() == 0) ? false : true;
        return false;
    }
}
