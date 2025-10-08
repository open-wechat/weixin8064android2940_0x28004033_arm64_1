package com.tencent.mm.booter;

import com.tencent.mars.comm.WakerLock;

/* loaded from: classes11.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final j0 f60492d = new j0();

    public j0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (nl.k.j(nl.k.U, null, 1, null)) {
            return new WakerLock(com.tencent.mm.sdk.platformtools.a3.f181960a, "MicroMsg:PushToMain");
        }
        return null;
    }
}
