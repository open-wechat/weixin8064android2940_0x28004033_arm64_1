package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewVideoTalkingSmallView$2 f167113d;

    public g(NewVideoTalkingSmallView$2 newVideoTalkingSmallView$2) {
        this.f167113d = newVideoTalkingSmallView$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NewVideoTalkingSmallView$2 newVideoTalkingSmallView$2 = this.f167113d;
        WeakReference weakReference = newVideoTalkingSmallView$2.f167056d.f167048f;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "summerkick LogoutEvent ret[%b, %b, %b]", Boolean.valueOf(((com.tencent.mm.plugin.voip.ui.g) newVideoTalkingSmallView$2.f167056d.f167048f.get()).v()), Boolean.valueOf(((com.tencent.mm.plugin.voip.ui.g) newVideoTalkingSmallView$2.f167056d.f167048f.get()).q()), Boolean.valueOf(((com.tencent.mm.plugin.voip.ui.g) newVideoTalkingSmallView$2.f167056d.f167048f.get()).x()));
    }
}
