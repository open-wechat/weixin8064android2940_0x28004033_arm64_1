package go0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class f implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f254764d;

    public f(c cVar) {
        this.f254764d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "timer, onTimerExpired to stop record", null);
        this.f254764d.h(Boolean.FALSE);
        return true;
    }
}
