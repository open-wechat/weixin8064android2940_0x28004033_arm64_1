package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.plugin.voip.ui.VoipViewFragment;
import com.tencent.mm.plugin.voip.ui.t0;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f167144d;

    public m(n nVar) {
        this.f167144d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t0 t0VarDa = yc4.v.da();
        String strA = this.f167144d.f167145d.a();
        VoipViewFragment voipViewFragment = t0VarDa.f166945a;
        if (voipViewFragment != null) {
            voipViewFragment.f(strA);
        }
    }
}
