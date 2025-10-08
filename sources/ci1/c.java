package ci1;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import gf5.ad0;
import gf5.vc0;
import java.util.Map;
import java.util.Set;
import pa0.m4;
import vj.h9;
import vj.i9;
import vj.k9;
import x74.e;
import x74.f;
import zh1.n;
import zh1.o;

/* loaded from: classes9.dex */
public final class c implements o {

    /* renamed from: d, reason: collision with root package name */
    public static final a f23898d = new a(null);

    @Override // zh1.o
    public void M1(gi1.b playInfo) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        ((k8) ((i9) n0.c(i9.class))).Zb();
    }

    @Override // zh1.o
    public void O0(gi1.b playInfo, int i16, int i17) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        k8 k8Var = (k8) ((i9) n0.c(i9.class));
        if (k8Var.Sa()) {
            k8Var.Mb();
            return;
        }
        ad0 ad0VarYa = ((m4) ((k9) n0.c(k9.class))).ya(playInfo);
        if (ad0VarYa != null) {
            boolean[] zArr = ad0VarYa.f238292n;
            if (zArr[3] || zArr[1]) {
                k8Var.Db(ad0VarYa, new e(null, 0, i16, false, null, null, 0, 0, false, false, null, Integer.valueOf(i17), null, null, null, null, false, false, null, null, false, null, false, 8386555, null));
                return;
            }
        }
        m2.e("MicroMsg.TingAudioPanelEventListener", "tingTaskSnapshot do not has PlayingItem and TapeItem", null);
    }

    @Override // zh1.o
    public void k7(int i16, gi1.b bVar, int i17, Bundle bundle, n nVar) {
        String string;
        vc0 vc0VarI;
        int i18;
        Bundle bundle2;
        if (bundle == null || (string = bundle.getString("key_red_dot_buffer")) == null) {
            string = "";
        }
        String str = string;
        vc0 vc0Var = vc0.TingScene_MediaControlCenter;
        if (!(bundle != null && bundle.containsKey("key_enter_scene")) || (vc0VarI = vc0.i(bundle.getInt("key_enter_scene"))) == null) {
            vc0VarI = vc0Var;
        }
        e eVar = new e(null, 0, vc0VarI.f245476d, false, null, null, 0, 0, false, false, null, Integer.valueOf(i17), null, str, null, null, false, false, null, null, false, null, false, 8378363, null);
        f fVar = eVar.f421313s;
        fVar.f421319b = true;
        if (bundle != null && (bundle2 = bundle.getBundle("key_active_ext_info")) != null) {
            Set<String> setKeySet = bundle2.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "keySet(...)");
            for (String str2 : setKeySet) {
                Object obj = bundle2.get(str2);
                if (obj instanceof String) {
                    Map map = fVar.f421322e;
                    kotlin.jvm.internal.o.d(str2);
                    map.put(str2, obj);
                }
            }
        }
        f23898d.a(bVar, vc0VarI, eVar);
        boolean z16 = bundle != null ? bundle.getBoolean("key_enter_my_album") : false;
        if (bundle != null) {
            ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).K(true);
            i18 = 0;
            ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).M(false);
        } else {
            i18 = 0;
        }
        if (z16) {
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h9.b(h9VarKa, context, vc0VarI, null, 0, Integer.valueOf(i18), null, 36, null);
            return;
        }
        h9 h9VarKa2 = ((k8) ((i9) n0.c(i9.class))).Ka();
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((u7) h9VarKa2).y(context2, bundle, vc0VarI, eVar, new b(nVar));
    }

    @Override // zh1.o
    public void m1(gi1.b playInfo) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        ((k8) ((i9) n0.c(i9.class))).lb();
    }
}
