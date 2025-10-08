package com.tencent.mm.plugin.luckymoney.story;

import wq4.r16;

/* loaded from: classes10.dex */
public class h0 implements c75.c {

    /* renamed from: d */
    public r16 f137186d;

    /* renamed from: e */
    public int f137187e = -1;

    /* renamed from: f */
    public int f137188f = -1;

    /* renamed from: g */
    public int f137189g = -1;

    /* renamed from: h */
    public int f137190h = -1;

    /* renamed from: i */
    public String f137191i = "";

    /* renamed from: m */
    public final /* synthetic */ EnvelopeAppBarLayout f137192m;

    public h0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137192m = envelopeAppBarLayout;
    }

    public void a() {
        if (this.f137188f <= 0 || this.f137187e <= 0) {
            r16 r16Var = this.f137186d;
            float f16 = r16Var.f408648g / (r16Var.f408649h * 1.0f);
            EnvelopeAppBarLayout envelopeAppBarLayout = this.f137192m;
            if (f16 > 1.667f) {
                int i16 = envelopeAppBarLayout.f137084l1;
                this.f137188f = i16;
                this.f137187e = (int) (i16 / f16);
            } else if (f16 >= 1.667f) {
                this.f137188f = envelopeAppBarLayout.f137084l1;
                this.f137187e = envelopeAppBarLayout.f137104y0;
            } else {
                int i17 = envelopeAppBarLayout.f137104y0;
                this.f137187e = i17;
                this.f137188f = (int) (i17 * f16);
            }
        }
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
