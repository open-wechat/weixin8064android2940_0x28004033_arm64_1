package gc5;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f237401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.iam_scan.y f237402e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f237403f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, com.tencent.wechat.aff.iam_scan.y yVar, long j16) {
        super(0);
        this.f237401d = vVar;
        this.f237402e = yVar;
        this.f237403f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = this.f237401d.f237450k;
        com.tencent.wechat.aff.iam_scan.y yVar = this.f237402e;
        m2.j("MicroMsg.AffScanDecodeQueue", "notifyScanEventAsync sessionId: " + this.f237403f + ", eventType: " + yVar.f202937d + ", bufferKey: " + yVar.f202938e + ", remove: " + ((ByteBuffer) map.remove(Long.valueOf(yVar.f202938e))), null);
        return oh5.f0.f319900a;
    }
}
