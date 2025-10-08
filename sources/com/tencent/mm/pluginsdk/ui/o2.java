package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class o2 implements rt.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f180488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProfileHdHeadImg f180489b;

    public o2(ProfileHdHeadImg profileHdHeadImg, Bitmap bitmap) {
        this.f180489b = profileHdHeadImg;
        this.f180488a = bitmap;
    }

    @Override // rt.g0
    public int a(int i16, int i17) {
        ProfileHdHeadImg profileHdHeadImg = this.f180489b;
        profileHdHeadImg.f179522h.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProfileHdHeadImg", "onSceneEnd: errType=%d, errCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        Bitmap bitmap = this.f180488a;
        if (i16 != 0 || i17 != 0) {
            profileHdHeadImg.L6(bitmap, null);
            return 0;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(profileHdHeadImg.f179520f);
        if (bitmapJ != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            profileHdHeadImg.L6(bitmapJ, com.tencent.mm.modelavatar.b1.da().g(profileHdHeadImg.f179520f, true));
        } else {
            profileHdHeadImg.L6(bitmap, null);
        }
        return 0;
    }
}
