package xi1;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import oh5.f0;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f423981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f423982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f423983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.tencent.mm.modelbase.f fVar, String str, di5.l lVar) {
        super(0);
        this.f423981d = fVar;
        this.f423982e = str;
        this.f423983f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.f fVar = this.f423981d;
        if (((FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            h hVar = h.f423997a;
            m2.j("BizChatUtil", "it.resp.feedObject != null", null);
            Object obj = h.f423999c;
            ((u2) obj).put(this.f423982e, (FinderObject) ((wz0) fVar.f66523d).getCustom(2));
        }
        di5.l lVar = this.f423983f;
        if (lVar != null) {
            lVar.invoke((FinderObject) ((wz0) fVar.f66523d).getCustom(2));
        }
        return f0.f319900a;
    }
}
