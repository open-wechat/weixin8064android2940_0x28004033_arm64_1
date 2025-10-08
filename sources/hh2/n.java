package hh2;

import android.view.View;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import ug2.c0;
import wk5.i0;
import wq4.ac2;
import wq4.al2;
import wq4.d22;
import wq4.jp1;
import wq4.rv1;
import wq4.y22;
import yc2.h0;
import yc2.u1;

/* loaded from: classes9.dex */
public final class n implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f261654d;

    public n(z zVar) {
        this.f261654d = zVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        String string;
        String string2;
        d22 d22Var;
        y22 y22Var;
        rv1 rv1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        d22 d22Var2;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        z zVar = this.f261654d;
        Object obj = zVar.f261706p.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        j5 j5Var = (j5) obj;
        al2 al2Var = zVar.f261704n;
        String string3 = al2Var.getString(2);
        String str = string3 == null ? "" : string3;
        sg2.e eVar = zVar.f261713w;
        ArrayList arrayList = zVar.f261706p;
        bh2.l lVar = bh2.l.f15935a;
        ac2 ac2Var = zVar.f261709s;
        sg2.e.d(eVar, j5Var, i16, i17, view, arrayList, str, 3, bh2.l.f(lVar, i17, j5Var, view, (ac2Var == null || (d22Var2 = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var2.getInteger(0), zVar.f261693c, zVar.e(), false, false, 192, null), null, zVar.f261693c, 0L, 1280, null);
        MMActivity activity = zVar.f261691a;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar2 = d05.z.f207384a;
        c1 c1VarA = zVar2.a(activity).a(qh2.w.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        qh2.w wVar = (qh2.w) c1VarA;
        boolean z16 = j5Var instanceof vg2.b;
        if (!z16 && !(j5Var instanceof c0)) {
            if ((j5Var instanceof ug2.c) && ((ug2.c) j5Var).f372832d.B == 2) {
                String string4 = al2Var.getString(1);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("card_index", i17);
                String string5 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                wVar.D3(string4, "main_page_chatroom_card", i0.r(string5, ",", ";", false));
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean z17 = j5Var instanceof c0;
        int i18 = z17 ? 2 : 1;
        jSONObject2.putOpt("page_index", Integer.valueOf(wVar.f337116f));
        jSONObject2.putOpt("card_type", Integer.valueOf(i18));
        jSONObject2.putOpt("card_index", String.valueOf(i17));
        vg2.b bVar = z16 ? (vg2.b) j5Var : null;
        jSONObject2.putOpt("liveid", (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? "" : Long.valueOf(liveInfo.getLong(0)));
        c0 c0Var = z17 ? (c0) j5Var : null;
        if (c0Var == null || (y22Var = c0Var.f372835d) == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null || (string = rv1Var.getString(4)) == null) {
            string = "";
        }
        jSONObject2.putOpt("Noticeid", string);
        String string6 = al2Var.getString(1);
        String string7 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        wVar.D3(string6, "main_page_recmd_card", i0.r(string7, ",", ";", false));
        MMActivity mMActivity = zVar.f261691a;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        ac2 ac2Var2 = zVar.f261709s;
        JSONObject jSONObjectD = lVar.d(mMActivity, i17, baseFinderFeed, (ac2Var2 == null || (d22Var = (d22) ac2Var2.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : zVar.f261693c.f270040b, (176 & 32) != 0 ? 0 : zVar.e(), (176 & 64) != 0, (176 & 128) != 0);
        h0 h0Var = (h0) n0.c(h0.class);
        vg2.b bVar2 = z16 ? (vg2.b) j5Var : null;
        long j16 = i17;
        u1 u1Var = u1.f434591n;
        jz jzVar = (jz) zVar2.a(activity).a(jz.class);
        String str2 = (jzVar == null || (string2 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string2;
        String string8 = jSONObjectD.toString();
        kotlin.jvm.internal.o.f(string8, "toString(...)");
        h0Var.ob(bVar2, j16, u1Var, str2, "", "", string8);
    }
}
