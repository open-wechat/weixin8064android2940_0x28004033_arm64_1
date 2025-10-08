package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;

/* loaded from: classes10.dex */
public abstract class uo {
    public static void a(Context context, int i16) {
        to toVar = to.NOTSET;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckySoundUtil", "play Err context:%s pathId:%d speekeron:%s looping:%b", context, Integer.valueOf(i16), toVar, Boolean.FALSE);
            return;
        }
        if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Fa()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckySoundUtil", "do not play: system is mute", null);
        } else if (ho.b.p() && ho.b.b()) {
            com.tencent.mm.sdk.platformtools.h6.d(context, i16, com.tencent.mm.sdk.platformtools.b6.f181989d, false, null);
        }
    }
}
