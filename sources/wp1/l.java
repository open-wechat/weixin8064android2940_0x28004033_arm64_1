package wp1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class l implements d4 {

    /* renamed from: d */
    public final /* synthetic */ s f394190d;

    public l(s sVar) {
        this.f394190d = sVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        s sVar = this.f394190d;
        if (sVar.m() == 1 && sVar.o(2)) {
            sVar.p();
        }
        return true;
    }
}
