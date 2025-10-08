package xu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;

/* loaded from: classes10.dex */
public class t extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        m2.j("MicroMsg.NewDB", "Entered app explicit background", null);
        r.f427842b = true;
        Database.setAutoCheckpointMinFrames(r.f427841a.f427849c);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("MicroMsg.NewDB", "Exited app explicit background", null);
        r.f427842b = false;
        Database.setAutoCheckpointMinFrames(r.f427841a.f427848b);
    }
}
