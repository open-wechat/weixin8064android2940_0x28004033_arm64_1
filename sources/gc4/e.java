package gc4;

import ah0.v;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import kotlin.jvm.internal.o;
import ui3.y;

/* loaded from: classes13.dex */
public final class e extends k {

    /* renamed from: e */
    public final BasePluginLayout f237256e;

    /* renamed from: f */
    public mb4.h f237257f;

    /* renamed from: g */
    public boolean f237258g;

    public e(BasePluginLayout pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f237256e = pluginLayout;
        this.f237257f = new mb4.h();
    }

    @Override // gc4.k
    public void a(Intent intent) {
        o.g(intent, "intent");
        this.f237277d = new MultiMediaEditResultStruct();
        this.f237257f = new mb4.h();
    }

    @Override // gc4.k
    public void d() {
        v.K("MultiVideoPluginLayout_report", true, new d(this, 0L));
    }

    @Override // gc4.k
    public String f() {
        return "20741";
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
        if (c.f237253a[status.ordinal()] == 1) {
            v.K("MultiVideoPluginLayout_report", true, new d(this, 1L));
        }
    }
}
