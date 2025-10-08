package com.tencent.mm.feature.avatar;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import s65.a1;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f62039d;

    /* renamed from: e */
    public final /* synthetic */ String f62040e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f62041f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, String str, di5.l lVar) {
        super(1);
        this.f62039d = fVar;
        this.f62040e = str;
        this.f62041f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String avatarPath = (String) obj;
        kotlin.jvm.internal.o.g(avatarPath, "avatarPath");
        Bitmap bitmapO0 = null;
        m2.j(this.f62039d.f62046a, "onAvatarPathGot, username: " + this.f62040e + ", avatarPath: " + avatarPath, null);
        if (avatarPath.length() > 0) {
            Bitmap bitmap = f.f62045f;
            ((w) ((rt.c0) n0.c(rt.c0.class))).getClass();
            Bitmap bitmapE = com.tencent.mm.modelavatar.y.e(avatarPath, null, false);
            if (bitmapE != null) {
                bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapE, true, bitmapE.getWidth() * 0.1f);
            }
        }
        a1.f(new c(this.f62041f, bitmapO0));
        return oh5.f0.f319900a;
    }
}
