package gm1;

/* loaded from: classes4.dex */
public class n extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f254472e = {ht4.l0.getCreateSQLs(m.f254466z, "CardQrCodeConfi")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f254473d;

    public n(ht4.i0 i0Var) {
        super(i0Var, m.f254466z, "CardQrCodeConfi", null);
        this.f254473d = i0Var;
    }

    public m x0(String str) {
        m mVar = new m();
        mVar.field_card_id = str;
        if (get(mVar, new String[0])) {
            return mVar;
        }
        return null;
    }
}
