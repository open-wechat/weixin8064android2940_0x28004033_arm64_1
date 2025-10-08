package ul4;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class n implements d4 {

    /* renamed from: d */
    public final /* synthetic */ u f374096d;

    public n(u uVar) {
        this.f374096d = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        u uVar = this.f374096d;
        if (uVar.m() == 1 && uVar.o(2)) {
            uVar.p();
        }
        return true;
    }
}
