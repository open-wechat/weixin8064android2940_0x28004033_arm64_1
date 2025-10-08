package k44;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import l44.a0;
import rg0.j1;

/* loaded from: classes4.dex */
public final /* synthetic */ class e$$a implements at4.a {
    @Override // at4.a
    public final void onChanged(Object obj) {
        if (!j1.a()) {
            m2.s("PluginTeenMode", "not login, skip notifyTeenModeDataChanged().", null);
        } else {
            m2.j("PluginTeenMode", "ProfileUpdateEvent observer", null);
            ((a0) n0.c(a0.class)).o7();
        }
    }
}
