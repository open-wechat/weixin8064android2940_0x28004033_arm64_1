package com.tencent.mm.ui.transmit.recent;

import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.feature.avatar.s;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.ipcinvoker.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.jvm.internal.o;
import rt.z;
import tw4.h4;
import tw4.k4;

/* loaded from: classes6.dex */
public final class j implements k4 {

    /* renamed from: a, reason: collision with root package name */
    public static final j f197693a = new j();

    @Override // tw4.k4
    public final void a(ImageView imageView, h4 h4Var) {
        if (x8.K0(h4Var.f367670z)) {
            return;
        }
        if (o.b(z9.f182649a, y.a())) {
            ((w) ((z) n0.c(z.class))).aa(imageView, h4Var.f367670z);
            return;
        }
        try {
            ((s) ((rt.y) n0.c(rt.y.class))).aa(imageView, h4Var.f367670z);
        } catch (Exception e16) {
            m2.e("MircoMsg.RecentForwardUtils", "attachAvatar for username:" + h4Var.f367670z + ", get exception:" + e16, null);
        }
    }
}
