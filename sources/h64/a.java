package h64;

import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.e5;

/* loaded from: classes9.dex */
public final class a implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f259407a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f259408b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f259409c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e64.j0 f259410d;

    public a(long j16, String str, di5.a aVar, e64.j0 j0Var) {
        this.f259407a = j16;
        this.f259408b = str;
        this.f259409c = aVar;
        this.f259410d = j0Var;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        m2.j("MicroMsg.TextStatus.ExtJumpInfoHandler", "[CgiGetFinderFeed] errType=" + i16 + " errCode=" + i17 + " feed_id=" + this.f259407a + " nonce_id:" + this.f259408b, null);
        if (i16 == 0 && i17 == 0) {
            FinderObject finderObject = obj instanceof FinderObject ? (FinderObject) obj : null;
            if (finderObject != null) {
                byte[] byteArray = finderObject.toByteArray();
                this.f259410d.f219191f = Base64.encodeToString(byteArray, 0, byteArray.length, 0);
            }
        }
        this.f259409c.invoke();
    }
}
