package et2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i f223846d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        lp1.g.f299044a.j("SnsPublishProcess", zBooleanValue ? "blankCnt" : "refuseCnt", 1, jp1.u.f281697e);
        m2.j("MicroMsg.MJTemplateHandleNew", "onSendItemClick deny permission, cancel: " + zBooleanValue, null);
        n.f223859p = false;
        return f0.f319900a;
    }
}
