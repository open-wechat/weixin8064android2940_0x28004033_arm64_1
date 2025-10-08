package hz4;

import android.os.Bundle;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.k8;
import nt0.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class m extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f265915h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f265916i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265917j;

    /* renamed from: k, reason: collision with root package name */
    public volatile long f265918k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f265919l;

    public m(nx4.c cVar, hy4.u uVar) {
        super(cVar, uVar);
        this.f265915h = 0;
        this.f265916i = 0L;
        this.f265917j = 0L;
        this.f265918k = 0L;
        this.f265919l = false;
    }

    @Override // hz4.e, hz4.z
    public void a(hy4.m mVar, boolean z16, Bundle bundle) {
        this.f265919l = true;
        super.a(mVar, z16, bundle);
    }

    @Override // hz4.e, hz4.z
    public void b(hy4.m mVar, boolean z16) {
        this.f265919l = true;
        a(mVar, z16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0221  */
    @Override // hz4.e, hy4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.ui.chatting.view.MMChattingListView r18, hy4.p r19) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hz4.m.c(com.tencent.mm.ui.chatting.view.MMChattingListView, hy4.p):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
    @Override // hz4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public fz4.n d(hy4.m r16, android.os.Bundle r17, hy4.p r18) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hz4.m.d(hy4.m, android.os.Bundle, hy4.p):fz4.n");
    }

    public boolean h() {
        return true;
    }

    public boolean i(int i16, int i17) {
        String strV = this.f265891b.v();
        long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(strV);
        int iW2 = ((k8) n8.b().v()).W2(strV, 0L, jE0);
        m2.j("MicroMsg.ChattingLoader.ChattingNormalDataPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s", strV, Long.valueOf(jE0), Integer.valueOf(iW2));
        return i17 - iW2 <= i16;
    }

    @Override // hz4.z
    public boolean isLoading() {
        return this.f265919l;
    }

    public boolean j(int i16, int i17, long j16) {
        String strV = this.f265891b.v();
        int iW2 = ((k8) n8.b().v()).W2(strV, 0L, j16);
        boolean z16 = i17 - iW2 <= i16;
        m2.j("MicroMsg.ChattingLoader.ChattingNormalDataPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s isShowTopAll:%s", strV, Long.valueOf(j16), Integer.valueOf(iW2), Boolean.valueOf(z16));
        return z16;
    }

    @Override // hz4.e, hz4.z
    public void onCancel() {
        super.onCancel();
        this.f265919l = false;
    }
}
