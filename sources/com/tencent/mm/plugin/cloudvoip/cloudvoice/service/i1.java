package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class i1 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public l5 f90481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o2 f90482b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(o2 o2Var, Looper looper) {
        super(looper);
        this.f90482b = o2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 272 && this.f90481a == null) {
            this.f90481a = new r0(this);
            ((p5) bv4.n0.c(p5.class)).aa(this.f90481a);
        }
    }
}
