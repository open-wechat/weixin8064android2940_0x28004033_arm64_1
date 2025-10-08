package com.tencent.mm.network;

import android.os.IInterface;
import java.util.List;
import tq4.yh;

/* loaded from: classes15.dex */
public interface v extends IInterface {
    void A();

    /* renamed from: B */
    r mo99B();

    void C(long j16, long j17);

    void Ce(yh yhVar);

    void D(String str);

    int E(z0 z0Var, o0 o0Var, int i16);

    String[] E0(String str);

    String[] F();

    int F0(int i16);

    long G();

    byte[] H(int i16, int i17);

    int I0(String str, int i16, int i17, List list);

    void J(boolean z16);

    void K(cx0.c cVar);

    void L();

    void L0(String str);

    void Mc(y yVar);

    void N(boolean z16);

    void O(boolean z16);

    int O0(String str, int i16, long j16, String str2, String str3);

    void R0();

    String[] S0(boolean z16);

    void T(int i16);

    h0 Tg();

    int U();

    boolean W();

    void W0(int i16);

    void Y0(String str, String str2, int[] iArr, int[] iArr2);

    void a0(String[] strArr, String[] strArr2, int[] iArr);

    int ackActionNotify(String str, long j16, int i16);

    void addMMNetCommonCallback(b0 b0Var);

    void d1(boolean z16);

    int doLiveSpeedTest(String str, int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2, c1 c1Var);

    void e0();

    void f0(boolean z16);

    void g1(String str, String str2, int i16);

    int getHostByName(String str, List list);

    void h1(String str, String str2, String str3);

    void i1(boolean z16);

    void l0(String str);

    void mc(f1 f1Var);

    String q0();

    void removeMMNetCommonCallback(b0 b0Var);

    void reset();

    String s0();

    void simpleTestCommand(String str);

    int t0(String str, boolean z16, List list);

    void u();

    void v(String str);

    void w(String str);

    void x(boolean z16);

    int y(int[] iArr, boolean z16, long j16, int i16, int i17, String str, String str2, String str3);

    void y0();

    void zf(e0 e0Var);
}
