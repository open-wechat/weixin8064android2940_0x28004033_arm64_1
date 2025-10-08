package com.tencent.mm.ui;

import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class y0 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f199202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI f199203e;

    public y0(AppBrandNotifySettingsUI appBrandNotifySettingsUI, LinkedList linkedList) {
        this.f199203e = appBrandNotifySettingsUI;
        this.f199202d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        AppBrandNotifySettingsUI appBrandNotifySettingsUI = this.f199203e;
        if (i16 == 0 && i17 == 0) {
            AppBrandNotifySettingsUI.K6(appBrandNotifySettingsUI, this.f199202d);
            return 0;
        }
        tw4.u7.makeText(appBrandNotifySettingsUI, R.string.hd9, 0).show();
        return 0;
    }
}
