package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import java.util.LinkedList;
import wq4.r40;

/* loaded from: classes13.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f140978d;

    /* renamed from: e */
    public final /* synthetic */ i4 f140979e;

    public s2(i4 i4Var, LinkedList linkedList) {
        this.f140979e = i4Var;
        this.f140978d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2 r2Var = new r2(this);
        i4 i4Var = this.f140979e;
        i4Var.Q = r2Var;
        int i16 = i4Var.f140837q;
        String str = i4Var.f140822f.f140719d;
        int i17 = i4Var.f140840r1;
        String[] strArr = g0.f140782a;
        r40 r40Var = new r40();
        r40Var.f408713d = this.f140978d;
        r40Var.f408714e = i16;
        r40Var.f408716g = i17;
        r40Var.f408717h = str;
        r40Var.f408718i = "";
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "steve: addmember ret:" + g0.f140784c.Add(r40Var.toByteArray(), r40Var.toByteArray().length), null);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkNativeEngine", e16, "Invite exception", new Object[0]);
        }
        i4Var.f140820e.b(18, i4Var.Q);
        i4Var.f140820e.b(19, i4Var.Q);
        i4Var.W();
        i4Var.Z = null;
    }
}
