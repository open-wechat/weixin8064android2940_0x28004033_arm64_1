package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x1 f89096d = new x1();

    public x1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            str = rg0.j1.u().e() + "web_preload_image/";
        } else {
            str = vj0.b.i() + "web_preload_image/";
        }
        if (!w6.k(str)) {
            w6.v(str);
        }
        return str;
    }
}
