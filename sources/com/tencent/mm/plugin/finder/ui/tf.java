package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import wq4.ma2;
import wq4.ns0;
import wq4.r14;

/* loaded from: classes.dex */
public final class tf implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ boolean f122120d;

    /* renamed from: e */
    public final /* synthetic */ FinderSettingInfoUI f122121e;

    /* renamed from: f */
    public final /* synthetic */ CheckBoxPreference f122122f;

    public tf(boolean z16, FinderSettingInfoUI finderSettingInfoUI, CheckBoxPreference checkBoxPreference) {
        this.f122120d = z16;
        this.f122121e = finderSettingInfoUI;
        this.f122122f = checkBoxPreference;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ma2 req = (ma2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        StringBuilder sb6 = new StringBuilder("switchQQMusic isChecked:");
        boolean z16 = this.f122120d;
        sb6.append(z16);
        sb6.append(" onModifyResult: ret = ");
        sb6.append(ret.getInteger(1));
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", sb6.toString(), null);
        int integer = ret.getInteger(1);
        FinderSettingInfoUI finderSettingInfoUI = this.f122121e;
        if (integer != 0) {
            ah0.v.V(new sf(this.f122122f, z16, finderSettingInfoUI));
            return;
        }
        r14 r14Var = finderSettingInfoUI.f121084g;
        if (r14Var != null) {
            if (req.getInteger(0) == 1) {
                r14Var.set(31, Integer.valueOf(r14Var.getInteger(31) | 1));
            } else {
                r14Var.set(31, Integer.valueOf(r14Var.getInteger(31) & (-2)));
            }
        }
    }
}
