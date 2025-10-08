package j43;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class j implements d4 {

    /* renamed from: d */
    public final /* synthetic */ u f276693d;

    public j(u uVar) {
        this.f276693d = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        u uVar = this.f276693d;
        uVar.f276768b.l1(uVar.f276769c.d());
        return true;
    }
}
