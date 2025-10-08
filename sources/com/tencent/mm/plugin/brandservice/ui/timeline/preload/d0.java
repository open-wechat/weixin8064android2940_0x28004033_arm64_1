package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f88846d = new d0();

    public d0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return com.tencent.mm.sdk.platformtools.a3.q() ? "mm" : com.tencent.mm.sdk.platformtools.a3.v() ? "tools" : "unknow";
    }
}
