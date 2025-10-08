package com.tencent.mm.ui.chatting.component;

import android.database.Cursor;

/* loaded from: classes4.dex */
public final class z6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f188400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(a7 a7Var, String str) {
        super(0);
        this.f188400d = a7Var;
        this.f188401e = str;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        Exception e16;
        Throwable th6;
        Cursor cursorC9;
        String talkerUsername = this.f188401e;
        kotlin.jvm.internal.o.f(talkerUsername, "$talkerUsername");
        String str = this.f188400d.f186975e;
        Cursor cursor = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "clearVoipReadMsg", null);
        try {
            try {
                cursorC9 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().C9(talkerUsername, 50, 10);
                while (cursorC9.moveToNext()) {
                    try {
                        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                        i8Var.convertFrom(cursorC9);
                        i8Var.C1(6);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
                        com.tencent.mm.sdk.platformtools.m2.j(str, "do update msg " + i8Var.getMsgId() + " status", null);
                    } catch (Exception e17) {
                        e16 = e17;
                        cursor = cursorC9;
                        com.tencent.mm.sdk.platformtools.m2.n(str, e16, "clearVoipReadMsg error", new Object[0]);
                        com.tencent.mm.sdk.platformtools.x8.v1(cursor);
                        return oh5.f0.f319900a;
                    } catch (Throwable th7) {
                        th6 = th7;
                        com.tencent.mm.sdk.platformtools.x8.v1(cursorC9);
                        throw th6;
                    }
                }
                com.tencent.mm.sdk.platformtools.x8.v1(cursorC9);
            } catch (Exception e18) {
                e16 = e18;
            }
            return oh5.f0.f319900a;
        } catch (Throwable th8) {
            th6 = th8;
            cursorC9 = cursor;
        }
    }
}
