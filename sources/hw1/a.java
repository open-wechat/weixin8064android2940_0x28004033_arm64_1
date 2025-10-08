package hw1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: b */
    public static a f265392b;

    /* renamed from: a */
    public long f265393a;

    public a() {
        this.f265393a = 0L;
        if (!j1.a()) {
            boolean z16 = x8.f182599a;
            this.f265393a = System.currentTimeMillis();
        } else {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_GET_EXPTID_BEGIN_TIME_LONG;
            boolean z17 = x8.f182599a;
            this.f265393a = r2VarD.t(y2Var, System.currentTimeMillis());
        }
    }

    public static a a() {
        if (f265392b == null) {
            f265392b = new a();
        }
        return f265392b;
    }
}
