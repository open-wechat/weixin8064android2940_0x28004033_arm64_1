package xc2;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.j0;
import androidx.lifecycle.y;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import dz0.a8;
import dz0.w6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import pp2.f5;
import pp2.i9;
import pp2.qa;
import pp2.z8;
import wq4.kr2;
import wq4.lk2;
import wq4.q10;
import yc2.a1;
import yc2.h0;
import yc2.i4;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a */
    public static final e f422337a = new e();

    /* renamed from: b */
    public static final Map f422338b = new LinkedHashMap();

    /* renamed from: c */
    public static final List f422339c = c0.i("startlive.more", "startlive.more.silent", "startlive.more.fansgroup", "startlive.more.giftwish", "startlive.more.heatup", "startlive.more.grow", "startlive.more.commentmanage", "startlive.more.commentmanage.comment", "startlive.more.commentmanage.sensitivity", "startlive.more.commentmanage.assistant", "startlive.more.commentmanage.quickreply", "startlive.more.morefunction", "startlive.more.morefunction.mictalking", "startlive.more.morefunction.connectmic", "startlive.more.morefunction.gift", "startlive.more.morefunction.like", "startlive.more.morefunction.hidenick", "startlive.more.recommend", "startlive.more.help", "startlive.bottom.videosetting", "startlive.bottom.videosetting.beauty", "startlive.bottom.videosetting.makeup", "startlive.bottom.videosetting.filter", "startlive.bottom.videosetting.gesture", "startlive.bottom.videosetting.mirror", "startlive.bottom.videosetting.switchcam", "startlive.bottom.audiosetting", "startlive.bottom.audiosetting.background", "startlive.bottom.music", "startlive.bottom.music.bgmusic", "startlive.bottom.music.song", "startlive.bottom.link", "startlive.bottom.shopping", "startlive.bottom.lottery", "startlive.mode.audio", "startlive.mode.audio.ktv", "anchorlive.more", "anchorlive.more.sharefriend", "anchorlive.more.sharemoments", "anchorlive.more.shareqrcode", "anchorlive.more.silent", "anchorlive.more.fansgroup", "anchorlive.more.giftwish", "anchorlive.more.heatup", "anchorlive.more.grow", "anchorlive.more.commentmanage", "anchorlive.more.commentmanage.comment", "anchorlive.more.commentmanage.sensitivity", "anchorlive.more.commentmanage.assistant", "anchorlive.more.commentmanage.quickreply", "anchorlive.more.commentmanage.askproduction", "anchorlive.more.morefunction", "anchorlive.more.morefunction.mictalking", "anchorlive.more.morefunction.connectmic", "anchorlive.more.morefunction.gift", "anchorlive.more.morefunction.like", "anchorlive.more.morefunction.hidenick", "anchorlive.more.morefunction.recommend", "anchorlive.more.help", "anchorlive.more.handoff", "anchorlive.more.minimize", "anchorlive.more.pauselive", "anchorlive.more.edittitle", "anchorlive.more.extendtrylivetime", "anchorlive.bottom.videosetting", "anchorlive.bottom.videosetting.beauty", "anchorlive.bottom.videosetting.makeup", "anchorlive.bottom.videosetting.filter", "anchorlive.bottom.videosetting.gesture", "anchorlive.bottom.videosetting.mirror", "anchorlive.bottom.videosetting.switchcam", "anchorlive.bottom.audiosetting", "anchorlive.bottom.audiosetting.background", "anchorlive.bottom.music", "anchorlive.bottom.music.bgmusic", "anchorlive.bottom.music.song", "anchorlive.bottom.tools", "anchorlive.bottom.tools.screenshare", "anchorlive.bottom.tools.vote", "anchorlive.bottom.tools.link", "anchorlive.bottom.shopping", "anchorlive.bottom.game", "anchorlive.bottom.multiangle", "anchorlive.bottom.connectmic", "anchorlive.bottom.lottery", "anchorlive.bottom.lottery.lottery", "anchorlive.bottom.lottery.redpacket", "assistant.more", "assistant.more.commentmanage", "assistant.more.commentmanage.comment", "assistant.more.commentmanage.sensitivity", "assistant.more.commentmanage.quickreply", "assistant.more.commentmanage.quickreply.edittitle", "assistant.more.morefunction", "assistant.more.morefunction.gift", "assistant.more.morefunction.like", "assistant.more.morefunction.hidenick", "assistant.more.morefunction.edittitle", "audience.more.morefunction", "audience.more.morefunction.minimize", "audience.more.morefunction.gifteffect", "audience.more.morefunction.rewardlimit", "audience.more.morefunction.rewardlimitamount", "anchor_live_skin_seg");

    public static void b(e eVar, String path, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        eVar.getClass();
        o.g(path, "path");
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        lk2 lk2VarF = eVar.f(path);
        String str = lk2VarF != null ? lk2VarF.f404148u : null;
        m2.j("FinderLiveRedDotNotifier", "dispose " + path + " with group id " + str + ", fromExpose = " + z16, null);
        if (!z16 && z17) {
            eVar.m(path, 2);
        }
        if (str == null || str.length() == 0) {
            z8VarKe.Q(path);
        } else {
            z8VarKe.f(str);
        }
    }

    public static /* synthetic */ void d(e eVar, String str, boolean z16, boolean z17, int i16, Object obj) throws JSONException {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        eVar.c(str, z16, z17);
    }

    public static void l(e eVar, y yVar, String path, View view, View view2, TextView textView, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            view2 = null;
        }
        if ((i16 & 16) != 0) {
            textView = null;
        }
        eVar.getClass();
        o.g(path, "path");
        if (view == null) {
            return;
        }
        eVar.k(yVar, path, new c(view2, textView, view));
    }

    public final boolean a(String path) {
        o.g(path, "path");
        kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0(path);
        if (kr2VarG0 == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("reddot ");
        sb6.append(path);
        sb6.append(" expose time = ");
        q10 q10Var = kr2VarG0.f403382q;
        sb6.append(q10Var != null ? Integer.valueOf(q10Var.f407905d) : null);
        sb6.append(" limit = ");
        sb6.append(kr2VarG0.f403385t);
        m2.j("FinderLiveRedDotNotifier", sb6.toString(), null);
        int i16 = kr2VarG0.f403385t;
        if (i16 <= 0) {
            return false;
        }
        q10 q10Var2 = kr2VarG0.f403382q;
        return i16 <= (q10Var2 != null ? q10Var2.f407905d : 0);
    }

    public final void c(String path, boolean z16, boolean z17) throws JSONException {
        o.g(path, "path");
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        lk2 lk2VarF = f(path);
        m2.j("FinderLiveRedDotNotifier", "disposeRedDotByPathWithGroupId " + path + " with group id " + (lk2VarF != null ? lk2VarF.f404148u : null) + ", fromExpose = " + z16, null);
        if (!z16 && z17) {
            m(path, 2);
        }
        z8VarKe.Q(path);
    }

    public final void e(String path, boolean z16) throws JSONException {
        o.g(path, "path");
        if (a(path)) {
            if (z16) {
                d(this, path, true, false, 4, null);
            } else {
                b(this, path, true, false, 4, null);
            }
        }
    }

    public final lk2 f(String str) {
        Object next;
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        Iterator it = z8.O0(z8VarKe, str, np2.c.e(context), false, false, 12, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LinkedList<kr2> show_infos = ((ra) next).field_ctrInfo.f404137g;
            o.f(show_infos, "show_infos");
            boolean z16 = false;
            for (kr2 kr2Var : show_infos) {
                if (o.b(kr2Var.f403377i, str) && kr2Var.f403376h == 1) {
                    z16 = true;
                }
            }
            if (z16) {
                break;
            }
        }
        ra raVar = (ra) next;
        if (raVar != null) {
            return raVar.field_ctrInfo;
        }
        return null;
    }

    public final j0 g(String path) {
        o.g(path, "path");
        LinkedHashMap linkedHashMap = (LinkedHashMap) f422338b;
        Object j0Var = linkedHashMap.get(path);
        if (j0Var == null) {
            j0Var = new j0();
            linkedHashMap.put(path, j0Var);
        }
        return (j0) j0Var;
    }

    public final boolean h(String path) {
        o.g(path, "path");
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) g(path).getValue();
        return aVar != null && aVar.f99557a;
    }

    public final void i(int i16, List showInfos, String str) {
        o.g(showInfos, "showInfos");
        lk2 lk2Var = new lk2();
        lk2Var.f404138h = String.valueOf(kc.c());
        lk2Var.f404135e = i16;
        lk2Var.f404148u = str;
        Iterator it = showInfos.iterator();
        while (it.hasNext()) {
            lk2Var.f404137g.add((kr2) it.next());
        }
        z8.u0(((w6) ((f5) n0.c(f5.class))).ke(), lk2Var, "insert reddot, type = " + i16, null, true, null, 20, null);
    }

    public final void j(String path, boolean z16) throws JSONException {
        o.g(path, "path");
        if (path.length() == 0) {
            return;
        }
        m(path, 1);
        e(path, z16);
        kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0(path);
        if (kr2VarG0 != null && kr2VarG0.f403385t > 0) {
            m2.j("FinderLiveRedDotNotifier", "reddot path " + kr2VarG0.f403377i + " exposed, exposeCount = " + ((w6) ((f5) n0.c(f5.class))).ke().S0(path), null);
        }
    }

    public final void k(y yVar, String path, l callback) {
        o.g(path, "path");
        o.g(callback, "callback");
        if (yVar == null) {
            return;
        }
        o(yVar, path, false);
        m2.j("FinderLiveRedDotNotifier", "register reddot ".concat(path), null);
        v.x(g(path), yVar, new d(callback));
    }

    public final void m(String str, int i16) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("task_red", str);
        lk2 lk2VarF = f422337a.f(str);
        if (lk2VarF != null && (str2 = lk2VarF.f404138h) != null) {
            jSONObject.put("task_id", str2);
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        if (k4.f304092a.A1()) {
            m mVarC = n0.c(h0.class);
            o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.f434033y1, string, null, 4, null);
        } else {
            m mVarC2 = n0.c(h0.class);
            o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            a1 a1Var = a1.f433727e;
            qa.wf(qaVar, 38L, string, null, 4, null);
        }
    }

    public final void n(String currUI, String path, int i16) {
        o.g(currUI, "currUI");
        o.g(path, "path");
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        kr2 kr2VarG0 = z8VarKe.G0(path);
        ra raVarI0 = z8VarKe.I0(path);
        if (kr2VarG0 == null || raVarI0 == null) {
            m2.s("FinderLiveRedDotNotifier", "reportRedDotAction: showInfo or ctrInfo is null", null);
        } else {
            ((a8) ((i9) n0.c(i9.class))).sa(currUI, raVarI0, kr2VarG0, i16, "", 0, 0, 0);
        }
    }

    public final void o(y yVar, String path, boolean z16) {
        o.g(path, "path");
        if (yVar != null) {
            if (z16) {
                m2.j("FinderLiveRedDotNotifier", "unregister reddot ".concat(path), null);
            }
            f422337a.g(path).removeObservers(yVar);
        }
    }
}
