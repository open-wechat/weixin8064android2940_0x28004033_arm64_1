package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f60543d = new n1();

    public n1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf;
        try {
            if (!vs4.c.a() && rg0.j1.a()) {
                boolValueOf = Boolean.valueOf(x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AndroidOldNotifyReceiver"), 0) > rj.m.b(rg0.j1.b().h(), 100));
            } else {
                boolValueOf = Boolean.FALSE;
            }
            return boolValueOf;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "getLegacyMode err: " + e16, null);
            return Boolean.FALSE;
        }
    }
}
