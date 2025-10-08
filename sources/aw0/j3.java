package aw0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class j3 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f9799d;

    public j3(n3 n3Var) {
        this.f9799d = n3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n3.b(this.f9799d);
        return false;
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
