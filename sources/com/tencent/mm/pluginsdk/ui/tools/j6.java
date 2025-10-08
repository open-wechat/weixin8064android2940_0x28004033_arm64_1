package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class j6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o6 f181281d;

    public j6(o6 o6Var) {
        this.f181281d = o6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            p6.a(this.f181281d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.QQMailUnreadHelper", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQMailUnreadHelper", "getUnreadCountAsync exception", null);
        }
    }
}
