package com.tencent.mm.ui;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.List;

/* loaded from: classes.dex */
public final class hj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TipUseDuplicateGroupUI f195723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f195724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f195725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f195726g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(TipUseDuplicateGroupUI tipUseDuplicateGroupUI, String str, List list, List list2) {
        super(1);
        this.f195723d = tipUseDuplicateGroupUI;
        this.f195724e = str;
        this.f195725f = list;
        this.f195726g = list2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f stateCenter;
        vi itemData = (vi) obj;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TipUseDuplicateGroupUI", "select: " + itemData.f197775d, null);
        String str = this.f195724e;
        List list = this.f195725f;
        List list2 = this.f195726g;
        ah0.v.J(null, new gj(str, list, list2, itemData));
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(this.f195723d);
        if (baseMvvmActivityA != null && (stateCenter = baseMvvmActivityA.getStateCenter()) != null) {
            ((x25.l0) stateCenter.getState()).D.put("select_num", String.valueOf(list2.size()));
            stateCenter.v(new x25.i(itemData.f197775d, false, 7L, 2, null));
        }
        return oh5.f0.f319900a;
    }
}
