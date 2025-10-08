package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class i5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ j5 f178697d;

    public i5(j5 j5Var) {
        this.f178697d = j5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        j5.a(this.f178697d);
        return false;
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
