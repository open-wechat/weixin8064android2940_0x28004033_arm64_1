package com.tencent.mm.app;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class c0 implements com.tencent.mm.pluginsdk.ui.p1 {

    /* renamed from: d */
    public volatile Bitmap f50670d = null;

    /* renamed from: e */
    public rt.c0 f50671e = null;

    /* renamed from: f */
    public rt.f0 f50672f;

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        if (this.f50670d == null || this.f50670d.isRecycled()) {
            synchronized (this) {
                if (this.f50670d == null || this.f50670d.isRecycled()) {
                    this.f50670d = ao.b.decodeResource(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), R.raw.default_avatar, null);
                }
            }
        }
        return this.f50670d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(com.tencent.mm.pluginsdk.ui.t1 t1Var) {
        if (t1Var instanceof rt.e0) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().a((rt.e0) t1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        if (this.f50672f == null) {
            synchronized (this) {
                if (this.f50672f == null) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    this.f50672f = com.tencent.mm.modelavatar.b1.da();
                }
            }
        }
        return ((com.tencent.mm.modelavatar.y) this.f50672f).i(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        if (this.f50671e == null) {
            synchronized (this) {
                if (this.f50671e == null) {
                    this.f50671e = (rt.c0) bv4.n0.c(rt.c0.class);
                }
            }
        }
        return ((com.tencent.mm.feature.avatar.w) this.f50671e).ya(str, i16, i17, i18);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        if (this.f50671e == null) {
            synchronized (this) {
                if (this.f50671e == null) {
                    this.f50671e = (rt.c0) bv4.n0.c(rt.c0.class);
                }
            }
        }
        ((com.tencent.mm.feature.avatar.w) this.f50671e).getClass();
        return com.tencent.mm.modelavatar.g.a(str);
    }
}
