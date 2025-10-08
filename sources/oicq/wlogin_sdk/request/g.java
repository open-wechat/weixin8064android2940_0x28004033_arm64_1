package oicq.wlogin_sdk.request;

import android.content.Context;
import java.security.SecureRandom;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;
import oicq.wlogin_sdk.tools.ErrMsg;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class g {
    public static byte[] A = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final SecureRandom f320165a = new SecureRandom();

    /* renamed from: b, reason: collision with root package name */
    public byte[] f320166b = SecureRandom.getSeed(16);

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f320167c = new byte[16];

    /* renamed from: d, reason: collision with root package name */
    public nl5.d f320168d = new nl5.d();

    /* renamed from: e, reason: collision with root package name */
    public nl5.e f320169e = new nl5.e();

    /* renamed from: f, reason: collision with root package name */
    public long f320170f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f320171g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final long f320172h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f320173i = 0;

    /* renamed from: j, reason: collision with root package name */
    public Context f320174j = null;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f320175k = new byte[0];

    /* renamed from: l, reason: collision with root package name */
    public byte[] f320176l = new byte[0];

    /* renamed from: m, reason: collision with root package name */
    public int f320177m = 0;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f320178n = new byte[0];

    /* renamed from: o, reason: collision with root package name */
    public byte[] f320179o = new byte[0];

    /* renamed from: p, reason: collision with root package name */
    public byte[] f320180p = new byte[0];

    /* renamed from: q, reason: collision with root package name */
    public byte[] f320181q = new byte[0];

    /* renamed from: r, reason: collision with root package name */
    public byte[] f320182r = new byte[0];

    /* renamed from: s, reason: collision with root package name */
    public int f320183s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f320184t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f320185u = 0;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f320186v = new byte[0];

    /* renamed from: w, reason: collision with root package name */
    public ErrMsg f320187w = new ErrMsg();

    /* renamed from: x, reason: collision with root package name */
    public byte[] f320188x = new byte[0];

    /* renamed from: y, reason: collision with root package name */
    public final byte[] f320189y = new byte[4];

    /* renamed from: z, reason: collision with root package name */
    public d f320190z = null;

    public g(Context context) {
    }

    public synchronized WloginSigInfo a(long j16, long j17) {
        util.b("get_siginfo", "uin=" + j16 + "appid=" + j17);
        WloginSigInfo wloginSigInfoB = this.f320190z.b(j16, j17);
        return wloginSigInfoB != null ? wloginSigInfoB : wloginSigInfoB;
    }
}
