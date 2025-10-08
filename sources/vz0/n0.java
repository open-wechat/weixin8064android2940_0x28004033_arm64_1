package vz0;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import nt0.g9;
import nt0.kc;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f387260d;

    /* renamed from: e */
    public final /* synthetic */ o0 f387261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, o0 o0Var) {
        super(0);
        this.f387260d = str;
        this.f387261e = o0Var;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ");
        String str = this.f387260d;
        sb6.append(k8VarKa.ya(str));
        sb6.append(" WHERE");
        sb6.append(k8VarKa.Ba(str));
        sb6.append("AND content LIKE '%unavailable_account_tip%' AND type = 570425393");
        Cursor cursorA = k8VarKa.f183579r.a(sb6.toString() + " ORDER BY createTime DESC", null, 0);
        if (cursorA != null) {
            o0 o0Var = this.f387261e;
            try {
                if (!cursorA.moveToFirst()) {
                    i8 i8Var = new i8();
                    i8Var.p1(2);
                    i8Var.G1(str);
                    i8Var.C1(4);
                    i8Var.g1(o0Var.aa());
                    i8Var.v1(0L);
                    i8Var.h1(g9.m(str, kc.c() / 1000));
                    i8Var.setType(570425393);
                    m2.j("MicroMsg.UnAvailableAccountService", "checkOrInsertUnAvailableSysMsg msgId:" + g9.x(i8Var), null);
                }
                ai5.b.a(cursorA, null);
            } finally {
            }
        }
        return oh5.f0.f319900a;
    }
}
