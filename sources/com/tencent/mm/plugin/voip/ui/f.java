package com.tencent.mm.plugin.voip.ui;

import android.content.Context;
import java.util.List;

/* loaded from: classes13.dex */
public interface f {
    void A5(int i16, String str);

    void B1(int i16, int i17);

    void J2(boolean z16);

    Context J4();

    default void L(int i16) {
    }

    void M4(boolean z16);

    void R2();

    void e4(String str);

    void f();

    default void j2(List list) {
    }

    void j5(long j16);

    default void n0(jt.r0 r0Var) {
        if (r0Var != null) {
            L(r0Var.f284104a);
        }
    }

    void setScreenEnable(boolean z16);

    void u();

    void x1();

    void y(int i16);

    void z(boolean z16);
}
