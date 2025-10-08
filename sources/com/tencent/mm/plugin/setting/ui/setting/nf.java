package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class nf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final nf f151849d = new nf();

    public nf() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).fa());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", "enableShakeDiscoverEntry " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
