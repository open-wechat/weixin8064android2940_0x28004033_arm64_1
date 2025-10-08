package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class l90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f127009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l90(Context context) {
        super(1);
        this.f127009d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        boolean z17;
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        Context context = this.f127009d;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "resumeFocusVideo context=" + context + ",ShouldPlayResume=" + it.getIsShouldPlayResume() + ",floatBallFeedId=" + ah0.v.t(l52.p1.L.a().I2()) + '!', null);
        }
        if (it.getIsShouldPlayResume()) {
            if (it.getI() == (context != null ? context.hashCode() : -1)) {
                it.setVideoViewFocused(true);
                it.setIsShouldPlayResume(false);
                it.play();
            }
        }
        return Boolean.FALSE;
    }
}
