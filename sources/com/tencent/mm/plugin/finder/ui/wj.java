package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.MMFinderUIScreenShotEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.List;

/* loaded from: classes.dex */
public final class wj implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f122228d;

    public wj(MMFinderUI mMFinderUI) {
        this.f122228d = mMFinderUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        MMFinderUI activity = this.f122228d;
        try {
            kotlin.jvm.internal.o.g(activity, "activity");
            List listU3 = ((jz) ((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class))).U3();
            if ((listU3.isEmpty() ^ true ? listU3 : null) != null) {
                AppCompatActivity context = activity.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                rg0.j1.d().g(new g32.w6(0, listU3, np2.c.d(context)));
            } else {
                int i16 = MMFinderUI.f121153p;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.MMFinderUI", "[onScreenShot] extStats is empty", null);
            }
        } catch (Throwable th6) {
            int i17 = MMFinderUI.f121153p;
            com.tencent.mm.sdk.platformtools.m2.n("Finder.MMFinderUI", th6, "onScreenShot", new Object[0]);
        }
        MMFinderUIScreenShotEvent mMFinderUIScreenShotEvent = new MMFinderUIScreenShotEvent();
        dl.jj jjVar = mMFinderUIScreenShotEvent.f51832g;
        jjVar.getClass();
        jjVar.getClass();
        mMFinderUIScreenShotEvent.e();
    }
}
