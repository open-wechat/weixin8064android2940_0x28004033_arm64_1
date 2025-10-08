package dt2;

import com.tencent.mm.sdk.platformtools.m2;
import jp1.u;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f215975d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        lp1.g.f299044a.j("SnsPublishProcess", zBooleanValue ? "blankCnt" : "refuseCnt", 1, u.f281697e);
        m2.j("MicroMsg.MJTemplateHandle", "onSendItemClick deny permission, cancel: " + zBooleanValue, null);
        j.f215987k = false;
        return f0.f319900a;
    }
}
