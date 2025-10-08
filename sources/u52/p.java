package u52;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes9.dex */
public final class p extends xh0.a {

    /* renamed from: d */
    public int f370129d;

    /* renamed from: e */
    public final /* synthetic */ c0 f370130e;

    public p(c0 c0Var) {
        this.f370130e = c0Var;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
        c0 c0Var = this.f370130e;
        int i16 = w4.i(c0Var.f370072a);
        StringBuilder sb6 = new StringBuilder("onNetStatus curPlayStatus:");
        sb6.append(this.f370129d);
        sb6.append(", netQuality:");
        sb6.append(i16);
        sb6.append(", isPlaying:");
        xh0.w wVar = c0Var.f370080i;
        boolean z16 = false;
        if (wVar != null && ((xh0.t) wVar).u()) {
            z16 = true;
        }
        sb6.append(z16);
        System.out.print((Object) sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0043  */
    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u52.p.onPlayEvent(int, android.os.Bundle):void");
    }
}
