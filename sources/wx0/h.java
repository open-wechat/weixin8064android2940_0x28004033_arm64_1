package wx0;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.l0;
import xu4.a0;

/* loaded from: classes4.dex */
public class h extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417831e = {l0.getCreateSQLs(g.f417830p, "OpenIMFinderInfoNew")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f417832d;

    public h(a0 a0Var) {
        super(a0Var, g.f417830p, "OpenIMFinderInfoNew", null);
        this.f417832d = a0Var;
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean replace(g gVar) {
        m2.j("MicroMsg.Openim.OpenIMFinderInfoStg", "replace " + gVar.field_openIMUsername + "," + gVar.field_finder_username, null);
        return super.replace(gVar);
    }
}
