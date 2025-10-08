package oicq.wlogin_sdk.request;

import java.io.Serializable;
import java.util.TreeMap;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;
import oicq.wlogin_sdk.sharemem.WloginSimpleInfo;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class WloginAllSigInfo implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    public WloginSimpleInfo _useInfo = new WloginSimpleInfo();
    public TreeMap<Long, WloginSigInfo> _tk_map = new TreeMap<>();
    public long _uin = 0;

    public WloginAllSigInfo get_clone() {
        try {
            return (WloginAllSigInfo) clone();
        } catch (Exception e16) {
            util.a(e16.toString());
            return null;
        }
    }

    public int put_siginfo(long j16, long j17, long j18, long j19, long j26, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte[] bArr9, byte[] bArr10, byte[] bArr11, byte[] bArr12, byte[][] bArr13) {
        WloginSigInfo wloginSigInfo = this._tk_map.get(new Long(j16));
        if (wloginSigInfo != null) {
            this._tk_map.put(new Long(j16), wloginSigInfo.Set(j17, j18, j19, j26, bArr, bArr2, bArr3, bArr4, bArr5, bArr6, bArr7, bArr8, bArr9, bArr10, bArr11, bArr12, bArr13));
            return 0;
        }
        this._tk_map.put(new Long(j16), new WloginSigInfo(j17, j18, j19, j26, bArr, bArr2, bArr3, bArr4, bArr5, bArr6, bArr7, bArr8, bArr9, bArr10, bArr11, bArr12, bArr13));
        return 0;
    }
}
