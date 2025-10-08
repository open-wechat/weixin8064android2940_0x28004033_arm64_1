package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class qm implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI31 f104669d;

    /* renamed from: e */
    public final /* synthetic */ CheckBoxPreference f104670e;

    public qm(OccupyFinderUI31 occupyFinderUI31, CheckBoxPreference checkBoxPreference) {
        this.f104669d = occupyFinderUI31;
        this.f104670e = checkBoxPreference;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) != 0) {
            ah0.v.V(new pm(this.f104669d, this.f104670e));
        }
    }
}
