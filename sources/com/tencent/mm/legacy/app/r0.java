package com.tencent.mm.legacy.app;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class r0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeChatSplashStartup f64516d;

    public r0(WeChatSplashStartup weChatSplashStartup) {
        this.f64516d = weChatSplashStartup;
    }

    @Override // sg0.t
    public void b() {
        boolean z16;
        Application application = this.f64516d.f64487a;
        String str = com.tencent.mm.app.z.f51272c;
        Iterator it = ((ArrayList) g.f64499f).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((f) it.next()).b()) {
                z16 = true;
                break;
            }
        }
        if (!z16) {
            m2.s("MicroMsg.AccidentallyQuitMonitor", "[!] Process [%s] is not targeted, skip rest logic.", str);
            return;
        }
        StringBuilder sb6 = new StringBuilder("MMKV_AccidentiallyQuitMarks_");
        int iIndexOf = str.indexOf(58);
        sb6.append(iIndexOf != -1 ? str.substring(iIndexOf) : "");
        g.f64494a = sb6.toString();
        ((rd5.t0) rd5.t0.f344539d).B(new e(application));
    }
}
