package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import vj.s7;

/* loaded from: classes13.dex */
public class z0 implements s7 {

    /* renamed from: a */
    public final /* synthetic */ n1 f140656a;

    public z0(n1 n1Var) {
        this.f140656a = n1Var;
    }

    @Override // vj.s7
    public void a(Exception exc) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightVideoEditor", "photoEditor onError: %s", exc);
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "photoEditor onSuccess: %s isNever\uff1a%s", bitmap, Boolean.valueOf(z16));
        if (!z16) {
            if (bitmap != null) {
                x3.h(new y0(this, bitmap));
                return;
            }
            return;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        a2 a2Var = this.f140656a.f140575d;
        if (a2Var.f140483p == null || a2Var.f140487t) {
            if (a2Var.f140487t) {
                x3.h(new x0(this));
                return;
            }
            return;
        }
        int i17 = a2Var.f140472e;
        if (i17 > 0 && (i16 = a2Var.f140470c) > 0 && i17 <= i16) {
            x3.h(new v0(this));
        } else {
            a2Var.A = w6.q(a2Var.f140473f);
            x3.h(new w0(this));
        }
    }
}
