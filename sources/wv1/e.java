package wv1;

import ht4.i0;
import ht4.l0;

/* loaded from: classes6.dex */
public class e extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417593e = {l0.getCreateSQLs(vv1.e.f386258v, "HardDeviceLikeUser")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f417594d;

    public e(i0 i0Var) {
        super(i0Var, vv1.e.f386258v, "HardDeviceLikeUser", null);
        this.f417594d = i0Var;
        i0Var.i("HardDeviceLikeUser", "CREATE INDEX IF NOT EXISTS ExdeviceRankLikeInfoRankIdAppNameIndex ON HardDeviceLikeUser ( rankID, appusername )");
    }
}
