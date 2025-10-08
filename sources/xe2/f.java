package xe2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import bv4.w;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.i;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.j;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import d05.u;
import dz0.w6;
import kotlin.jvm.internal.o;
import oh5.f0;
import pp2.ka;
import to2.w0;
import we2.u0;
import wq4.u24;
import wq4.v24;

@cv4.b
/* loaded from: classes9.dex */
public final class f extends w implements ka {

    /* renamed from: d */
    public int f422870d;

    /* renamed from: e */
    public u24 f422871e;

    /* renamed from: f */
    public i0 f422872f;

    public f() {
        new u24();
        this.f422871e = new u24();
    }

    public boolean aa() {
        int iGa = ga();
        return iGa == 1 || iGa == 2;
    }

    public void da(Context context, Intent intent) {
        o.g(context, "context");
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            m2.j("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "enterFinderLongVideoShareUI", null);
            j jVar = i0Var.f114014h;
            if (jVar != null) {
                jVar.b(i.f114005f);
            }
        }
    }

    public int fa() {
        if (aa()) {
            return ga();
        }
        return 0;
    }

    public final int ga() {
        boolean z16;
        int i16 = ((w0) u.f207372a.e(w6.class).a(w0.class)).f366395f;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = z.f182616a;
        }
        if (z17) {
            m2.j("Finder.MegaVideo.TopStoryMegaVideoService", "get longVideoSwitchInProcess=" + i16 + ", longVideoSwitchInTabLifecycle=" + this.f422870d, null);
        }
        return i16;
    }

    public void ma(Bundle bundle) {
        f0 f0Var;
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.a(true);
            u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onCreate");
            j jVar = i0Var.f114014h;
            if (jVar != null) {
                jVar.onCreate(bundle);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("Finder.MegaVideo.TopStoryMegaVideoService", "setup but megaVideoUIC=" + this.f422872f, null);
        }
    }

    @Override // d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
    }

    @Override // d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // d05.g
    public void onDestroy() {
        ya(0);
        sa(new u24());
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onDestroy();
        }
        this.f422872f = null;
    }

    @Override // d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public void onNewIntent(Intent intent) {
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onNewIntent(intent);
        }
    }

    @Override // d05.g
    public void onPause() {
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onPause();
        }
    }

    @Override // d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
    }

    @Override // d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onResume() {
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onResume();
        }
    }

    @Override // d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onStart() {
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onStart();
        }
    }

    @Override // d05.g
    public void onStop() {
        i0 i0Var = this.f422872f;
        if (i0Var != null) {
            i0Var.onStop();
        }
    }

    public final void sa(u24 u24Var) {
        StringBuilder sb6 = new StringBuilder("modify longVideoInfoInTabLifecycle from ");
        v24 v24Var = (v24) this.f422871e.getCustom(0);
        sb6.append(v24Var != null ? v24Var.getString(0) : null);
        sb6.append(" to ");
        v24 v24Var2 = (v24) u24Var.getCustom(0);
        sb6.append(v24Var2 != null ? v24Var2.getString(0) : null);
        m2.j("Finder.MegaVideo.TopStoryMegaVideoService", sb6.toString(), null);
        this.f422871e = u24Var;
    }

    public final void ya(int i16) {
        m2.j("Finder.MegaVideo.TopStoryMegaVideoService", "modify longVideoSwitchInTabLifecycle from " + this.f422870d + " to " + i16, null);
        this.f422870d = i16;
    }
}
