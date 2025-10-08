package pa0;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import dz0.w6;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import pp2.f5;
import vj.f9;
import vj.q8;
import wq4.kr2;
import wq4.lk2;

@cv4.b
/* loaded from: classes9.dex */
public final class a4 extends bv4.w implements f9 {

    /* renamed from: g */
    public static boolean f325912g;

    /* renamed from: h */
    public static boolean f325913h;

    /* renamed from: d */
    public final oh5.g f325914d = oh5.h.a(z3.f326126d);

    /* renamed from: e */
    public final androidx.lifecycle.j0 f325915e = new androidx.lifecycle.j0();

    /* renamed from: f */
    public final androidx.lifecycle.j0 f325916f = new androidx.lifecycle.j0();

    public static final void aa(a4 a4Var, com.tencent.mm.plugin.finder.extension.reddot.a aVar) {
        a4Var.getClass();
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingRedDotFeatureService", "handleTingFindEntryRedDot result is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", "handleTingFindEntryRedDot path: " + aVar.f99561e + ", result: " + aVar, null);
        String str = aVar.f99561e;
        switch (str.hashCode()) {
            case -1947195044:
                if (!str.equals("Listen.Music.Bubble")) {
                    return;
                }
                break;
            case -745530627:
                if (!str.equals("Listen.Entrance")) {
                    return;
                }
                break;
            case -215995941:
                if (!str.equals("Listen.NonMusic.Bubble")) {
                    return;
                }
                break;
            case 1206099673:
                if (!str.equals("Listen.CircleX.Bubble")) {
                    return;
                }
                break;
            case 1853252761:
                if (!str.equals("Listen.MentionEntrance")) {
                    return;
                }
                break;
            default:
                return;
        }
        a4Var.f325915e.postValue(aVar);
    }

    public String da(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0(path);
        if (raVarI0 == null) {
            return "";
        }
        kr2 kr2VarP0 = raVarI0.P0(path);
        lk2 field_ctrInfo = raVarI0.field_ctrInfo;
        kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
        JSONObject jSONObjectA = yh.l0.a(w84.c.a(field_ctrInfo, kr2VarP0, null));
        String string = jSONObjectA != null ? jSONObjectA.toString() : null;
        return string == null ? "" : string;
    }

    public boolean fa(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (kotlin.jvm.internal.o.b(str, "Listen.Entrance")) {
            return f325912g;
        }
        if (kotlin.jvm.internal.o.b(str, "Listen.MentionEntrance")) {
            return f325913h;
        }
        return false;
    }

    public void ga(lk2 lk2Var, kr2 kr2Var, Integer num) {
        w84.c cVar = w84.c.f389853a;
        if (lk2Var == null || kr2Var == null) {
            return;
        }
        String str = kr2Var.f403377i;
        String str2 = lk2Var.f404151x;
        if (num != null) {
            num.intValue();
        }
        Map map = w84.c.f389854b;
        String str3 = str != null ? (String) ((ConcurrentHashMap) map).get(str) : null;
        if (str3 != null && kotlin.jvm.internal.o.b(str3, lk2Var.f404151x)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingRedDotReporter", "reportTingDiscoverRedDotExpose, duplicated, path: " + str + ", uuid: " + str2, null);
            return;
        }
        if (str != null && str2 != null) {
            ((ConcurrentHashMap) map).put(str, str2);
        }
        Map mapB = w84.c.b(lk2Var, kr2Var, null, 4, null);
        if (num != null) {
            mapB.put("showtitle_completetype", Integer.valueOf(num.intValue()));
        }
        w84.c.d("view_exp", mapB);
    }

    public void ma(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (kotlin.jvm.internal.o.b(str, "Listen.Entrance")) {
            if (f325912g != z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", "setRedDotShowingAtPath redDotPath: " + str + ", isShowing: " + z16, null);
                f325912g = z16;
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.o.b(str, "Listen.MentionEntrance") || f325913h == z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", "setRedDotShowingAtPath redDotPath: " + str + ", isShowing: " + z16, null);
        f325913h = z16;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", "onAccountInitialized", null);
        if (((z2) ((q8) bv4.n0.c(q8.class))).Ca()) {
            ah0.v.V(new w3(this));
            ((w6) ((f5) bv4.n0.c(f5.class))).ke().L0().add(new x3(this));
        }
    }

    public void sa(boolean z16) {
        boolean z17 = w84.b.f389852a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotManager", "setShowAudioRedDot show: " + z16, null);
        w84.b.f389852a = z16;
        y84.a.f432916a.g("key_show_audio_red_dot", z16);
    }
}
