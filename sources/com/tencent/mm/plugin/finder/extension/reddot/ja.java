package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ja f99815d = new ja();

    public ja() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra _info = (ra) obj;
        kotlin.jvm.internal.o.g(_info, "_info");
        boolean zA = m2.a(Integer.valueOf(_info.field_ctrInfo.f404135e));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "[ctrlInfoAtPathFillterList] teenMode fill reslut:" + zA, null);
        return Boolean.valueOf(zA);
    }
}
