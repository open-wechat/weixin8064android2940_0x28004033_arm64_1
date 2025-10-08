package gc4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditInfoStruct;
import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dc4.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l65.w;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import ph5.n0;
import tb4.f4;
import ub4.r;
import ui3.y;
import wk5.i0;

/* loaded from: classes13.dex */
public final class b extends k {

    /* renamed from: e, reason: collision with root package name */
    public final BasePluginLayout f237251e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f237252f;

    public b(BasePluginLayout pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f237251e = pluginLayout;
    }

    @Override // gc4.k
    public void a(Intent intent) {
        o.g(intent, "intent");
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = new MultiMediaEditInfoStruct();
        this.f237277d = multiMediaEditInfoStruct;
        multiMediaEditInfoStruct.f56399j = multiMediaEditInfoStruct.b("isSlowMotion", "", true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct2 = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct2 == null) {
            return;
        }
        multiMediaEditInfoStruct2.f56395f = multiMediaEditInfoStruct2.b("ExtraInfo", "", true);
    }

    @Override // gc4.k
    public void d() throws JSONException {
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct != null) {
            multiMediaEditInfoStruct.f56409t = 1L;
        }
        i();
    }

    @Override // gc4.k
    public String f() {
        return "19904";
    }

    public final void i() throws JSONException {
        w wVar;
        boolean z16;
        VLogThumbView vLogThumbView;
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = (MultiMediaEditInfoStruct) this.f237277d;
        BasePluginLayout basePluginLayout = this.f237251e;
        if (multiMediaEditInfoStruct != null) {
            f4 f4Var = (f4) basePluginLayout.j(f4.class);
            multiMediaEditInfoStruct.f56407r = (f4Var == null || (vLogThumbView = f4Var.f363105h) == null) ? 0L : vLogThumbView.getScrollCount();
        }
        u uVar = (u) basePluginLayout.j(u.class);
        if (uVar != null && (wVar = uVar.f210088h) != null) {
            h1 h1VarA = fc4.a.a(wVar);
            MultiMediaEditInfoStruct multiMediaEditInfoStruct2 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct2 != null) {
                yb4.j jVar = (yb4.j) basePluginLayout.j(yb4.j.class);
                multiMediaEditInfoStruct2.f56412w = multiMediaEditInfoStruct2.b("TextInfo", jVar != null ? jVar.M(h1VarA.m(), false) : null, true);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct3 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct3 != null) {
                yb4.j jVar2 = (yb4.j) basePluginLayout.j(yb4.j.class);
                multiMediaEditInfoStruct3.f56413x = multiMediaEditInfoStruct3.b("EmojiInfo", jVar2 != null ? jVar2.L(h1VarA.m(), false) : null, true);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct4 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct4 != null) {
                multiMediaEditInfoStruct4.f56414y = multiMediaEditInfoStruct4.b("TransitionInfo", h1VarA.o(), true);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct5 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct5 != null) {
                multiMediaEditInfoStruct5.f56415z = multiMediaEditInfoStruct5.b("TrSpeedInfo", h1VarA.n(), true);
            }
            ArrayList arrayList = h1VarA.f165526c;
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((i1) it.next()).f165555k);
            }
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it5.next()).isBeauty ? 1 : 0));
            }
            String strE0 = n0.e0(arrayList3, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList4 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                arrayList4.add(Integer.valueOf(x8.W1(((MediaEditReportInfo.EditItem) it6.next()).targetDuration)));
            }
            String strE02 = n0.e0(arrayList4, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList5 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                arrayList5.add(Integer.valueOf(x8.W1(((MediaEditReportInfo.EditItem) it7.next()).originDuration)));
            }
            String strE03 = n0.e0(arrayList5, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList6 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it8 = arrayList2.iterator();
            while (it8.hasNext()) {
                arrayList6.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it8.next()).dragCount));
            }
            String strE04 = n0.e0(arrayList6, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList7 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it9 = arrayList2.iterator();
            while (it9.hasNext()) {
                arrayList7.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it9.next()).scaleCount));
            }
            String strE05 = n0.e0(arrayList7, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList8 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it10 = arrayList2.iterator();
            while (it10.hasNext()) {
                arrayList8.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it10.next()).clickEditCount));
            }
            String strE06 = n0.e0(arrayList8, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList9 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it11 = arrayList2.iterator();
            while (it11.hasNext()) {
                arrayList9.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it11.next()).durationCutCount));
            }
            String strE07 = n0.e0(arrayList9, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList10 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it12 = arrayList2.iterator();
            while (it12.hasNext()) {
                arrayList10.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it12.next()).durationScrollCount));
            }
            String strE08 = n0.e0(arrayList10, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList11 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it13 = arrayList2.iterator();
            while (it13.hasNext()) {
                MediaEditReportInfo.EditItem editItem = (MediaEditReportInfo.EditItem) it13.next();
                ArrayList arrayList12 = arrayList2;
                String str = strE02;
                arrayList11.add(Integer.valueOf(editItem.targetDuration < editItem.originDuration ? 1 : 0));
                arrayList2 = arrayList12;
                strE02 = str;
            }
            ArrayList arrayList13 = arrayList2;
            String str2 = strE02;
            String strE09 = n0.e0(arrayList11, "#", null, null, 0, null, null, 62, null);
            ArrayList arrayList14 = new ArrayList(d0.q(arrayList13, 10));
            Iterator it14 = arrayList13.iterator();
            while (it14.hasNext()) {
                arrayList14.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it14.next()).type));
            }
            String strE010 = n0.e0(arrayList14, "#", null, null, 0, null, null, 62, null);
            MultiMediaEditInfoStruct multiMediaEditInfoStruct6 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct6 == null) {
                z16 = true;
            } else {
                z16 = true;
                multiMediaEditInfoStruct6.f56396g = multiMediaEditInfoStruct6.b("isBeauty", strE0, true);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct7 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct7 != null) {
                multiMediaEditInfoStruct7.f56397h = multiMediaEditInfoStruct7.b("targetDuration", str2, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct8 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct8 != null) {
                multiMediaEditInfoStruct8.f56398i = multiMediaEditInfoStruct8.b("originDuration", strE03, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct9 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct9 != null) {
                multiMediaEditInfoStruct9.f56400k = multiMediaEditInfoStruct9.b("dragCount", strE04, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct10 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct10 != null) {
                multiMediaEditInfoStruct10.f56401l = multiMediaEditInfoStruct10.b("scaleCount", strE05, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct11 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct11 != null) {
                multiMediaEditInfoStruct11.f56402m = multiMediaEditInfoStruct11.b("clickEditCount", strE06, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct12 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct12 != null) {
                multiMediaEditInfoStruct12.f56403n = multiMediaEditInfoStruct12.b("durationCutCount", strE07, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct13 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct13 != null) {
                multiMediaEditInfoStruct13.f56404o = multiMediaEditInfoStruct13.b("durationScrollCount", strE08, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct14 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct14 != null) {
                multiMediaEditInfoStruct14.f56405p = multiMediaEditInfoStruct14.b("isDurationCut", strE09, z16);
            }
            MultiMediaEditInfoStruct multiMediaEditInfoStruct15 = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct15 != null) {
                multiMediaEditInfoStruct15.f56410u = multiMediaEditInfoStruct15.b("VideoType", strE010, z16);
            }
        }
        MultiMediaEditInfoStruct multiMediaEditInfoStruct16 = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct16 != null) {
            r rVar = (r) basePluginLayout.j(r.class);
            multiMediaEditInfoStruct16.f56411v = multiMediaEditInfoStruct16.b("CaptionInfo", rVar != null ? rVar.F() : null, true);
        }
        MultiMediaEditInfoStruct multiMediaEditInfoStruct17 = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct17 != null) {
            multiMediaEditInfoStruct17.D = 101L;
        }
        boolean z17 = this.f237252f;
        HashMap map = kb4.g.f288279h;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", map.size());
        StringBuffer stringBuffer = new StringBuffer();
        Collection<Pair> collectionValues = map.values();
        o.f(collectionValues, "<get-values>(...)");
        for (Pair pair : collectionValues) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(pair.first);
            sb6.append('#');
            stringBuffer.append(sb6.toString());
        }
        jSONObject.put("labelList", stringBuffer);
        jSONObject.put("enable", z17 ? 1 : 0);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct18 = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct18 != null) {
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            multiMediaEditInfoStruct18.A = multiMediaEditInfoStruct18.b("FilterInfo", i0.r(string, ",", ";", false), true);
        }
        String strH = h();
        StringBuilder sb7 = new StringBuilder("filterInfo:");
        MultiMediaEditInfoStruct multiMediaEditInfoStruct19 = (MultiMediaEditInfoStruct) this.f237277d;
        sb7.append(multiMediaEditInfoStruct19 != null ? multiMediaEditInfoStruct19.A : null);
        m2.j(strH, sb7.toString(), null);
        g();
        this.f237277d = null;
        MultiMediaEditInfoStruct multiMediaEditInfoStruct20 = new MultiMediaEditInfoStruct();
        this.f237277d = multiMediaEditInfoStruct20;
        multiMediaEditInfoStruct20.f56399j = multiMediaEditInfoStruct20.b("isSlowMotion", "", true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct21 = (MultiMediaEditInfoStruct) this.f237277d;
        if (multiMediaEditInfoStruct21 == null) {
            return;
        }
        multiMediaEditInfoStruct21.f56395f = multiMediaEditInfoStruct21.b("ExtraInfo", "", true);
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) throws JSONException {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 64) {
            if (iOrdinal != 141) {
                return;
            }
            this.f237252f = bundle != null ? bundle.getBoolean("PARAM_1_BOOLEAN", false) : false;
        } else {
            MultiMediaEditInfoStruct multiMediaEditInfoStruct = (MultiMediaEditInfoStruct) this.f237277d;
            if (multiMediaEditInfoStruct != null) {
                multiMediaEditInfoStruct.f56409t = 2L;
            }
            i();
        }
    }
}
