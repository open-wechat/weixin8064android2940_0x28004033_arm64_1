package xo3;

import bv4.w;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.LinkedList;
import lv0.b0;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.nh5;
import wq4.r10;
import wq4.s10;
import wq4.ub4;
import wq4.zx6;
import yo3.j;

@cv4.b(dependencies = {u1.class})
/* loaded from: classes4.dex */
public class a extends w implements j {
    @Override // yo3.j
    public void C8(int i16, String str, int i17) {
        aa(i16, str, i17, null);
    }

    public void aa(int i16, String str, int i17, byte[] bArr) {
        if (str == null) {
            m2.s("MicroMsg.ClipBordReportImpl", "operationInfo isNullOrNil", null);
            return;
        }
        if (j1.a()) {
            r10 r10Var = new r10();
            r10Var.f408637d = i16;
            r10Var.f408639f = i17;
            byte[] bytes = str.getBytes(Charset.forName(rv.f32703b));
            nh5 nh5Var = new nh5();
            nh5Var.d(bytes);
            r10Var.f408638e = nh5Var;
            if (!x8.M0(bArr)) {
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(bArr);
                r10Var.f408640g = nh5Var2;
            }
            s10 s10Var = new s10();
            LinkedList linkedList = s10Var.f409502e;
            linkedList.add(r10Var);
            s10Var.f409501d = linkedList.size();
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(211, s10Var));
        }
    }

    @Override // yo3.j
    public void dc(int i16, int i17, String str, String str2) {
        byte[] byteArray;
        ub4 ub4Var = new ub4();
        ub4Var.f411474d = str;
        ub4Var.f411475e = str2;
        try {
            byteArray = ub4Var.toByteArray();
        } catch (IOException e16) {
            m2.s("MicroMsg.ClipBordReportImpl", "getExtInfo exp %s", e16.getMessage());
            byteArray = null;
        }
        aa(i16, "", i17, byteArray);
    }

    @Override // yo3.j
    public void f8(int i16, String str, int i17, int i18, String str2) {
        byte[] byteArray;
        zx6 zx6Var = new zx6();
        zx6Var.f416463d = i18;
        zx6Var.f416464e = str2;
        try {
            byteArray = zx6Var.toByteArray();
        } catch (IOException e16) {
            m2.s("MicroMsg.ClipBordReportImpl", "getExtInfo exp %s", e16.getMessage());
            byteArray = null;
        }
        aa(i16, str, i17, byteArray);
    }
}
