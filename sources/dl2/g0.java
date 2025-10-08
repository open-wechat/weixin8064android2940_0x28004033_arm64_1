package dl2;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.q2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteException;
import dz0.w6;
import rg0.j1;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final g0 f214838d = new g0();

    public g0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            w6 w6Var = (w6) n0.c(w6.class);
            w6Var.getClass();
            j1.b().c();
            return (q2) ((oh5.n) w6Var.C).getValue();
        } catch (SQLiteException e16) {
            m2.e("FinderRedDotCtrInfoNativeStorage", "init storage fail," + e16.getMessage() + '!', null);
            return null;
        }
    }
}
