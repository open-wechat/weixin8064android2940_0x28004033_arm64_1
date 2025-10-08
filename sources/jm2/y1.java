package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import dz0.qa;
import g32.i4;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class y1 extends f1 {

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f281239m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(FinderItem finderObject, long j16, String objectNonceId, boolean z16, boolean z17, int i16, int i17, h1 h1Var, al2 contextObj, byte[] bArr) {
        super(finderObject, j16, objectNonceId, z16, z17, i16, i17, h1Var, contextObj);
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f281239m = bArr;
    }

    @Override // jm2.f1, jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        qa qaVar = (qa) bv4.n0.c(qa.class);
        FinderItem finderItem = this.f281095d;
        jp1 liveInfo = finderItem.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        int i16 = this.f281098g ? 1 : 2;
        long id6 = finderItem.getFeedObject().getId();
        String nonceId = finderItem.getObjectNonceId();
        String sessionBuffer = finderItem.getFeedObject().getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        String str = sessionBuffer;
        byte[] bArr = this.f281239m;
        ((f12.a1) qaVar).getClass();
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        al2 contextObj = this.f281102k;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        new rb2.x(i4.f235504a.b(564, contextObj), bArr, j16, 0, id6, 3, nonceId, np2.c.f(contextObj), contextObj, i16, 3, 0L, null, str, 4096, null).j().K(new x1(this, callback));
    }
}
