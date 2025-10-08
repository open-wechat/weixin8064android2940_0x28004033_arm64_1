package r34;

import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class t extends f8 {

    /* renamed from: h */
    public final /* synthetic */ y f341812h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, long j16, Integer num) {
        super(j16, num);
        this.f341812h = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        int iA = vn.r.a();
        m2.j("MicroMsg.TalkRoomEngineProxy", "initLive cpuFlag: %d", Integer.valueOf(iA));
        int iInitLive = this.f341812h.f341828e.initLive(iA, vj0.b.Y() + "lib/");
        m2.j("MicroMsg.TalkRoomEngineProxy", "initLive %d ", Integer.valueOf(iInitLive));
        return Integer.valueOf(iInitLive);
    }
}
