package com.tencent.mm.network;

import android.os.IInterface;

/* loaded from: classes15.dex */
public interface r extends IInterface {
    int I(String str);

    int J0(String str);

    byte[] Q0(String str);

    byte[] V(String str);

    void Z();

    void Z0(String str, byte[] bArr);

    void a(int i16);

    int getUin();

    String getUsername();

    boolean isForeground();

    boolean isLogin();

    byte[] n();

    void n0(AccInfo accInfo);

    String o();

    byte[] p(int i16);

    byte[] q();

    void reset();

    byte[] s(String str);

    void setUsername(String str);

    boolean t(String str);

    void x0(boolean z16);

    void z(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16, long j16);

    byte[] z0(String str);
}
