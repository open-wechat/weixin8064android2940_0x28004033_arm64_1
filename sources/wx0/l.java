package wx0;

import com.tencent.mm.sdk.platformtools.x8;
import gl.p8;
import ht4.l0;
import o60.e0;
import xu4.a0;

/* loaded from: classes4.dex */
public class l extends l0 implements e0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417837e = {l0.getCreateSQLs(k.f417836z, "OpenIMWordingInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f417838d;

    public l(a0 a0Var) {
        super(a0Var, k.f417836z, "OpenIMWordingInfo", null);
        this.f417838d = a0Var;
    }

    @Override // ht4.l0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean replace(p8 p8Var) {
        p8Var.field_updateTime = x8.i1();
        return super.replace(p8Var);
    }

    public /* bridge */ /* synthetic */ boolean x0(p8 p8Var, String[] strArr) {
        return super.get(p8Var, strArr);
    }
}
