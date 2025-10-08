package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes9.dex */
public final class y2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IEmojiInfo f62725d;

    /* renamed from: e */
    public final /* synthetic */ r3 f62726e;

    /* renamed from: f */
    public final /* synthetic */ Context f62727f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f62728g;

    public y2(IEmojiInfo iEmojiInfo, r3 r3Var, Context context, di5.l lVar, int i16) {
        this.f62725d = iEmojiInfo;
        this.f62726e = r3Var;
        this.f62727f = context;
        this.f62728g = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String groupId = this.f62725d.getGroupId();
        kotlin.jvm.internal.o.f(groupId, "getGroupId(...)");
        vj.c0 c0Var = new vj.c0(groupId);
        c0Var.f383223f = 20;
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f62726e.f62610d, "emoticon liteapp service not found", null);
        } else {
            ((t3) p6Var).aa(this.f62727f, c0Var);
        }
        dialogInterface.cancel();
        this.f62728g.invoke(1);
    }
}
