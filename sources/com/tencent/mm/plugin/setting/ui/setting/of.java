package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class of extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final of f151878d = new of();

    public of() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).Ca());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", "enableTingEntrance " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
