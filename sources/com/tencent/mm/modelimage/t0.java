package com.tencent.mm.modelimage;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class t0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ r0 f67081d;

    public t0(r0 r0Var) {
        this.f67081d = r0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        try {
            this.f67081d.e();
            return false;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgService", "exception:%s", c4.c(e16));
            return false;
        }
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
