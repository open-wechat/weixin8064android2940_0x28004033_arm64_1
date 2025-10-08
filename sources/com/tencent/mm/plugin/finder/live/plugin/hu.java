package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class hu implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av f106911d;

    public hu(av avVar) {
        this.f106911d = avVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        av avVar = this.f106911d;
        int[] iArr = avVar.N;
        if (iArr[0] != 0 && iArr[1] != 0) {
            if (avVar.M <= 0) {
                this.f106911d.F = false;
                return false;
            }
            av avVar2 = this.f106911d;
            avVar2.M--;
            if (!this.f106911d.E) {
                av avVar3 = this.f106911d;
                int[] iArr2 = avVar3.N;
                avVar3.u1(iArr2[0], iArr2[1], true);
            }
            av avVar4 = this.f106911d;
            int i16 = avVar4.Q + 1;
            avVar4.Q = i16;
            if (i16 % avVar4.P == 0) {
                int[] iArr3 = avVar4.N;
                avVar4.t1(iArr3[0], iArr3[1]);
                av avVar5 = this.f106911d;
                avVar5.Q = 0;
                avVar5.L.clear();
            }
        }
        return true;
    }
}
