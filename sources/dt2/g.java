package dt2;

import com.tencent.mm.sdk.platformtools.m2;
import jp1.u;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f215974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(di5.a aVar) {
        super(1);
        this.f215974d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        lp1.g.f299044a.j("SnsPublishProcess", "agreeCnt", 1, u.f281697e);
        m2.j("MicroMsg.MJTemplateHandle", "onSendItemClick get permission", null);
        this.f215974d.invoke();
        j.f215987k = false;
        return f0.f319900a;
    }
}
