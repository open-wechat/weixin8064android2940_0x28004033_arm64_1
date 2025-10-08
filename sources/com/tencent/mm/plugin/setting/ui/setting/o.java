package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o f151861d = new o();

    public o() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(com.tencent.mm.sdk.platformtools.r4.H("LocalGenFinishSuccess").getInt("LocalGenClientVersion", 0));
    }
}
