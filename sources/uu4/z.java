package uu4;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import wq4.xe3;

/* loaded from: classes4.dex */
public final class z extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f376159f;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376160d;

    /* renamed from: e, reason: collision with root package name */
    public final String f376161e;

    static {
        String createSQLs = l0.getCreateSQLs(y.f376158p, "GetEmotionStoreRecListCache");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f376159f = new String[]{createSQLs};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(i0 i0Var) {
        super(i0Var, y.f376158p, "GetEmotionStoreRecListCache", null);
        ht4.e0 e0Var = y.f376158p;
        this.f376160d = i0Var;
        this.f376161e = "MicroMsg.GetEmotionStoreRecListCacheStorage";
    }

    public final boolean x0(int i16, xe3 xe3Var) {
        if (xe3Var == null) {
            return false;
        }
        try {
            i0 i0Var = this.f376160d;
            Integer numValueOf = i0Var != null ? Integer.valueOf(i0Var.delete("GetEmotionStoreRecListCache", "reqType=?", new String[]{String.valueOf(i16)})) : null;
            if (numValueOf != null) {
                numValueOf.intValue();
            }
            String reqType = i16 + "";
            byte[] byteArray = xe3Var.toByteArray();
            kotlin.jvm.internal.o.g(reqType, "reqType");
            y yVar = new y();
            yVar.field_reqType = reqType;
            yVar.field_cache = byteArray;
            return insert(yVar);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e(this.f376161e, "exception:%s", c4.c(e16));
            return false;
        }
    }
}
