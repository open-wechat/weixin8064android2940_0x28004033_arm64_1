package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class m5 implements Runnable {

    /* renamed from: d */
    public static final m5 f151802d = new m5();

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z16 = true;
        String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(96, 1);
        boolean zK = com.tencent.mm.vfs.w6.k(strFa);
        if (zK) {
            ed3.h.aa(strFa);
        } else {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingMessageRingtoneUI", "handle cachefile, cacheExist:" + zK + ", result:" + z16, null);
    }
}
