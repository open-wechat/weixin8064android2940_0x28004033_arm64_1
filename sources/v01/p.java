package v01;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

@cv4.b(dependencies = {gw1.l.class})
/* loaded from: classes6.dex */
public class p extends w implements n {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.PluginAi", "Plugin ai onAccountInitialized [%d]", Integer.valueOf(hashCode()));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.PluginAi", "Plugin ai onAccountRelease [%d]", Integer.valueOf(hashCode()));
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        j1.p().a();
        m2.j("MicroMsg.PluginAi", "Plugin ai execute IAiService [%d]", Integer.valueOf(hashCode()));
    }

    public String toString() {
        return "plugin-ai";
    }
}
