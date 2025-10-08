package urgen.ur_54A4;

import bv4.n0;
import by1.g;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import d05.u;
import dz0.w6;
import fx1.b;
import g32.i4;
import gf5.a8;
import gf5.kv;
import gf5.o8;
import gl.d4;
import iw1.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.j;
import oh5.l;
import r53.i3;
import rd5.t0;
import rg0.j1;
import to2.c0;
import wq4.al2;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_54A4/URS_3370;", "", "", d4.COL_FINDEROBJECT, "", "commentScene", "duration", "Loh5/f0;", "UR_F09B", "", "UR_FB2E", "UR_6826", d4.COL_USERNAME, "UR_4141", "cmdId", "UR_053C", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class URS_3370 {
    public static final URS_3370 INSTANCE = new URS_3370();

    private URS_3370() {
    }

    public static final byte[] UR_053C(int cmdId, int commentScene) {
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(commentScene));
        l lVarC3 = ((c0) u.f207372a.e(w6.class).a(c0.class)).C3();
        kv kvVar = new kv();
        a8 a8Var = new a8();
        i4 i4Var = i4.f235504a;
        kvVar.f241753d = a8Var.parseFrom(i4Var.b(cmdId, al2Var).toByteArray());
        boolean[] zArr = kvVar.f241757h;
        zArr[1] = true;
        kvVar.f241756g = new o8().parseFrom(i4Var.m().toByteArray());
        zArr[4] = true;
        kvVar.f241754e = ((Number) lVarC3.f319907d).floatValue();
        zArr[2] = true;
        kvVar.f241755f = ((Number) lVarC3.f319908e).floatValue();
        zArr[3] = true;
        byte[] byteArray = kvVar.toByteArray();
        o.d(byteArray);
        return byteArray;
    }

    public static final String UR_4141(String username) {
        String strL2;
        String str;
        o.g(username, "username");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        if (d3VarN == null) {
            return "";
        }
        if (d3VarN.l2() == null) {
            strL2 = d3VarN.k2();
            str = "getDisplayNick(...)";
        } else {
            strL2 = d3VarN.l2();
            str = "getDisplayRemark(...)";
        }
        o.f(strL2, str);
        return strL2;
    }

    public static final String UR_6826() {
        ((g) ((f0) n0.c(f0.class))).getClass();
        String strD = b.d();
        o.f(strD, "getFinderCurTabContextId(...)");
        return strD;
    }

    public static final void UR_F09B(byte[] finderObject, int i16, int i17) {
        o.g(finderObject, "finderObject");
        if (finderObject.length == 0) {
            return;
        }
        ((t0) t0.f344539d).a(new j(finderObject, i16, i17));
    }

    public static final String UR_FB2E() {
        ((g) ((f0) n0.c(f0.class))).getClass();
        String strC = b.c();
        return strC == null ? "" : strC;
    }
}
