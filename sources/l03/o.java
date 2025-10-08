package l03;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class o implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f295028d;

    public o(v vVar) {
        this.f295028d = vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.LiteAppRecordMgr", "timer, onTimerExpired to stop record", null);
        this.f295028d.k();
        return true;
    }
}
