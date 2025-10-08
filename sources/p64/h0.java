package p64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s53.d0 f325342d;

    public h0(s53.d0 d0Var) {
        this.f325342d = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            k0 k0Var = k0.f325366a;
            k0.a(k0Var);
            k0.b(k0Var, this.f325342d);
        } catch (Exception e16) {
            m2.n("MicroMsg.TextStatus.TextStatusDNDUtils", e16, "TextStatusDNDUtils handleMsgNotify Error", new Object[0]);
        }
    }
}
