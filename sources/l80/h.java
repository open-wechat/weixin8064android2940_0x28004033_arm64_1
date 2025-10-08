package l80;

import ah0.v;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import java.util.LinkedList;
import qr.b1;
import ug0.o;
import vt.i0;
import wt.e0;

@cv4.b
/* loaded from: classes7.dex */
public final class h extends o implements b1 {

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f296559m = new LinkedList();

    @Override // ug0.o
    public void Ba() {
        if (((i0) ((e0) n0.c(e0.class))).da() != null) {
            ((i0) ((e0) n0.c(e0.class))).da().n0(25, kl3.b.f291324v);
        }
        if (((i0) ((e0) n0.c(e0.class))).da() != null) {
            ((i0) ((e0) n0.c(e0.class))).da().n0(37, kl3.e.f291325v);
        }
    }

    public String Ca() {
        String str = vj0.b.l() + "Repairer/";
        if (!w6.k(str)) {
            w6.v(str);
        }
        return str;
    }

    public String Fa(String str, byte[] bArr, boolean z16) {
        if (str == null || bArr == null) {
            return "";
        }
        r6 r6Var = new r6(Ca() + str);
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        v.N("RepairerConfigThread", new g(strO, bArr, z16));
        String strO2 = r6Var.o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        return strO2;
    }

    public String Ia(String str, d3 d3Var) {
        if (str == null || d3Var == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("UIN:" + d3Var.L + '\n');
        stringBuffer.append("Username:" + d3Var.h1() + '\n');
        stringBuffer.append("Alias:" + d3Var.y0() + '\n');
        stringBuffer.append("ConRemark:" + d3Var.F0() + '\n');
        stringBuffer.append("Nickname:" + d3Var.S0() + '\n');
        stringBuffer.append("ConRemarkPYFull:" + d3Var.G0() + '\n');
        stringBuffer.append("QuanPin:" + d3Var.Z0() + '\n');
        stringBuffer.append("Type:" + Integer.toBinaryString(d3Var.getType()) + '\n');
        stringBuffer.append("UiType:" + Long.toBinaryString(d3Var.g1()) + '\n');
        stringBuffer.append("VerifyFlag:" + Integer.toBinaryString(d3Var.l1()) + '\n');
        stringBuffer.append("BizType:" + d3Var.f248408q1 + '\n');
        stringBuffer.append("UsernameFlag:" + d3Var.i1() + '\n');
        stringBuffer.append("ShowHead:" + d3Var.c1() + '\n');
        r6 r6Var = new r6(Ca() + str);
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        v.N("RepairerConfigThread", new g(strO, bytes, true));
        String strO2 = r6Var.o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        return strO2;
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(bl3.a.class);
    }

    @Override // ug0.o
    public void ma(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (((i0) ((e0) n0.c(e0.class))).da() != null) {
            ((i0) ((e0) n0.c(e0.class))).da().a0(25, kl3.b.f291324v);
        }
        if (((i0) ((e0) n0.c(e0.class))).da() != null) {
            ((i0) ((e0) n0.c(e0.class))).da().a0(37, kl3.e.f291325v);
        }
    }
}
