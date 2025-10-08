package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import java.util.List;

/* loaded from: classes15.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f299442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(vb vbVar, List list) {
        super(1);
        this.f299441d = vbVar;
        this.f299442e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.p it = (di5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJCamoSession mJCamoSession = this.f299441d.f300092i;
        if (mJCamoSession != null) {
            mJCamoSession.S(this.f299442e, null, new za(it));
        }
        return oh5.f0.f319900a;
    }
}
