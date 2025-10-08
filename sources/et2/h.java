package et2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f223845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.a aVar) {
        super(1);
        this.f223845d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        lp1.g.f299044a.j("SnsPublishProcess", "agreeCnt", 1, jp1.u.f281697e);
        m2.j("MicroMsg.MJTemplateHandleNew", "onSendItemClick get permission", null);
        this.f223845d.invoke();
        n.f223859p = false;
        return f0.f319900a;
    }
}
