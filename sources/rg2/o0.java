package rg2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import wq4.ac2;
import wq4.al2;
import wq4.d22;
import wq4.jp1;
import wq4.rv1;
import wq4.y22;

/* loaded from: classes9.dex */
public final class o0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345765d;

    public o0(z1 z1Var) {
        this.f345765d = z1Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        String string;
        String string2;
        d22 d22Var;
        d22 d22Var2;
        y22 y22Var;
        rv1 rv1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        d22 d22Var3;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        z1 z1Var = this.f345765d;
        Object obj = z1Var.f345887m.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        j5 j5Var = (j5) obj;
        al2 al2Var = z1Var.f345869d;
        String string3 = al2Var.getString(2);
        String str = string3 == null ? "" : string3;
        MMActivity activity = z1Var.f345863a;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(qh2.w.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        qh2.w wVar = (qh2.w) c1VarA;
        boolean z16 = j5Var instanceof vg2.b;
        bh2.l lVar = bh2.l.f15935a;
        if (z16 || (j5Var instanceof ug2.c0)) {
            lf0.g gVar = new lf0.g();
            boolean z17 = j5Var instanceof ug2.c0;
            int i18 = z17 ? 2 : 1;
            int i19 = wVar.f337116f;
            if (i19 < 0) {
                i19 = 0;
            }
            gVar.s("page_index", Integer.valueOf(i19));
            gVar.s("card_type", Integer.valueOf(i18));
            int i26 = wVar.f337116f;
            if (i26 < 0) {
                i26 = 0;
            }
            gVar.s("card_index", String.valueOf(i17 - i26));
            vg2.b bVar = z16 ? (vg2.b) j5Var : null;
            gVar.s("liveid", (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? "" : Long.valueOf(liveInfo.getLong(0)));
            ug2.c0 c0Var = z17 ? (ug2.c0) j5Var : null;
            if (c0Var == null || (y22Var = c0Var.f372835d) == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null || (string = rv1Var.getString(4)) == null) {
                string = "";
            }
            gVar.s("Noticeid", string);
            ac2 ac2Var = z1Var.f345901y;
            if (ac2Var != null && (d22Var2 = (d22) ac2Var.getCustom(12)) != null) {
                gVar.s("card_size", d22Var2.getInteger(0) == 0 ? "16:9" : "4:3");
            }
            boolean z18 = j5Var instanceof ug2.s;
            if (z18) {
                gVar.s("ref_objectid", ah0.v.t(((ug2.s) j5Var).getFeedObject().getId()));
            }
            String string4 = al2Var.getString(1);
            String str2 = z18 ? "play_back_video_card" : "main_page_recmd_card";
            String string5 = gVar.toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            wVar.D3(string4, str2, wk5.i0.r(string5, ",", ";", false));
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int iL = z1Var.l(i17, j5Var);
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            ac2 ac2Var2 = z1Var.f345901y;
            JSONObject jSONObjectD = lVar.d(context, iL, baseFinderFeed, (ac2Var2 == null || (d22Var = (d22) ac2Var2.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : 0, (176 & 32) != 0 ? 0 : 0, (176 & 64) != 0 ? true : z1Var.s(), (176 & 128) != 0);
            z1Var.f(jSONObjectD, j5Var);
            NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) view.findViewWithTag("nearby-live-preview-view-tag");
            if (nearbyLivePreviewView != null) {
                jSONObjectD.put("playstatus", nearbyLivePreviewView.getPlayStatus());
                vi0.g0 g0Var = vi0.g0.f381988a;
                xh0.w player = nearbyLivePreviewView.getPlayer();
                String strD = g0Var.d(player != null ? ((xh0.t) player).f423681m : null);
                if (strD == null) {
                    strD = "";
                }
                jSONObjectD.put("streamid", strD);
            }
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            vg2.b bVar2 = z16 ? (vg2.b) j5Var : null;
            long j16 = i17;
            yc2.u1 u1Var = yc2.u1.f434591n;
            jz jzVar = (jz) zVar.a(activity).a(jz.class);
            String str3 = (jzVar == null || (string2 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string2;
            String string6 = jSONObjectD.toString();
            kotlin.jvm.internal.o.f(string6, "toString(...)");
            h0Var.ob(bVar2, j16, u1Var, str3, "", "", string6);
        } else if ((j5Var instanceof ug2.c) && ((ug2.c) j5Var).f372832d.B == 2) {
            String string7 = al2Var.getString(1);
            JSONObject jSONObject = new JSONObject();
            int i27 = wVar.f337116f;
            if (i27 < 0) {
                i27 = 0;
            }
            jSONObject.put("card_index", i17 - i27);
            String string8 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string8, "toString(...)");
            wVar.D3(string7, "main_page_chatroom_card", wk5.i0.r(string8, ",", ";", false));
        }
        ac2 ac2Var3 = z1Var.f345901y;
        Bundle bundleF = bh2.l.f(lVar, i17, j5Var, view, (ac2Var3 == null || (d22Var3 = (d22) ac2Var3.getCustom(12)) == null) ? 0 : d22Var3.getInteger(0), null, 0, z1Var.s(), false, 176, null);
        z1.a(z1Var, j5Var, bundleF);
        sg2.e.d(z1Var.B, j5Var, i16, i17, view, z1Var.f345887m, str, 3, bundleF, null, null, 0L, 1792, null);
    }
}
