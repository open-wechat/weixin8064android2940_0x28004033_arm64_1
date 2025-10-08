package com.tencent.mm.xeffect.effect;

import kotlin.Metadata;
import ra5.h;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\nJ\t\u0010\u0003\u001a\u00020\u0002H\u0082 J\u0011\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 J\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/xeffect/effect/EffectProfileData;", "", "", "nGetCreatePAGFile", "", "ptr", "nGetCreatePAGSurface", "nGetRenderPAG", "Loh5/f0;", "nReset", "ra5/h", "renderlib_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class EffectProfileData {

    /* renamed from: a, reason: collision with root package name */
    public final long f201429a;

    public EffectProfileData(long j16) {
        this.f201429a = j16;
    }

    private final native long[] nGetCreatePAGFile();

    private final native long[] nGetCreatePAGSurface(long ptr);

    private final native long[] nGetRenderPAG(long ptr);

    private final native void nReset(long j16);

    public final h a(long[] jArr) {
        h hVar = new h(0, 0, 0L, 7, null);
        if (jArr.length >= 3) {
            hVar.f343853a = (int) jArr[0];
            hVar.f343854b = (int) jArr[1];
            hVar.f343855c = jArr[2];
        }
        return hVar;
    }

    public final h b() {
        return this.f201429a == 0 ? new h(0, 0, 0L, 7, null) : a(nGetCreatePAGFile());
    }

    public final h c() {
        long j16 = this.f201429a;
        return j16 == 0 ? new h(0, 0, 0L, 7, null) : a(nGetRenderPAG(j16));
    }
}
