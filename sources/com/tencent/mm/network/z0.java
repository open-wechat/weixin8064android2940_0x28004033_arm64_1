package com.tencent.mm.network;

import android.os.IInterface;
import java.util.Map;
import tq4.wf;
import tq4.zf;

/* loaded from: classes11.dex */
public interface z0 extends IInterface {
    int Hb();

    String I6();

    RespInfo Ld(byte[] bArr);

    String Sf();

    ReqInfo Xe(int i16);

    void Ye(k0 k0Var, int i16, int i17);

    int c2();

    int getNewExtFlags();

    wf getReqObj();

    zf getRespObj();

    byte[] getTransHeader();

    int getType();

    String getUri();

    boolean isSingleSession();

    BufToRespRes lb(int i16, byte[] bArr);

    ReqToBufRes n8(int i16, byte[] bArr, String str, int i17, int i18, int i19, int i26, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i27, boolean z16, byte[] bArr5, boolean z17, int i28, boolean z18, boolean z19, boolean z26);

    void p6(int i16);

    void q2(k0 k0Var, int i16, int i17, String str);

    void setEncryptAlgo(int i16);

    void setReqHost(String str);

    void setSingleSession(boolean z16);

    void t9(Map map);

    ReqInfo vb();

    void xd(r rVar, k0 k0Var, int i16, int i17);
}
