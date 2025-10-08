package gl0;

import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes.dex */
public final class m1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f254141d;

    public m1(long j16) {
        this.f254141d = j16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "pullUpProc, costMs=" + (((IPCLong) obj).f64405d - this.f254141d), null);
    }
}
