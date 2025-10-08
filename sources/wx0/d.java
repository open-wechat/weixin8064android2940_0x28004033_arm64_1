package wx0;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.l0;
import xu4.a0;

/* loaded from: classes4.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417825e = {l0.getCreateSQLs(c.f417824x, "OpenIMAppIdInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f417826d;

    public d(a0 a0Var) {
        super(a0Var, c.f417824x, "OpenIMAppIdInfo", null);
        this.f417826d = a0Var;
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean replace(c cVar) {
        cVar.field_updateTime = x8.i1();
        return super.replace(cVar);
    }
}
