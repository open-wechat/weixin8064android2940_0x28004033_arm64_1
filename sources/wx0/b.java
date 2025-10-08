package wx0;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.l0;
import xu4.a0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417822e = {l0.getCreateSQLs(a.f417821t, "OpenIMAccTypeInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f417823d;

    public b(a0 a0Var) {
        super(a0Var, a.f417821t, "OpenIMAccTypeInfo", null);
        this.f417823d = a0Var;
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean replace(a aVar) {
        aVar.field_updateTime = x8.i1();
        return super.replace(aVar);
    }
}
