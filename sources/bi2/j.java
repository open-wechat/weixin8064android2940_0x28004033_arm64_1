package bi2;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.i7;
import fi2.p0;
import fk2.f3;
import fk2.i0;
import iw1.f0;
import java.util.ArrayList;
import java.util.LinkedList;
import md2.j4;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.xc;
import s00.x0;
import sf2.f1;
import sf2.j5;
import ug2.g0;
import wq4.a32;
import wq4.al2;
import wq4.d32;
import wq4.e32;
import wq4.o22;
import wq4.ug1;
import yc2.h0;
import yc2.u1;

/* loaded from: classes9.dex */
public final class j implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f16317d;

    public j(x xVar) {
        this.f16317d = xVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        ug1 ug1Var;
        Object obj;
        int i17;
        Bundle bundle;
        boolean z16;
        Object[] objArr;
        FinderItem feedObject;
        String str;
        o22 o22Var;
        ug1 ug1Var2;
        int i18;
        int size;
        d32 d32Var;
        e32 e32Var;
        String string;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i19 = i16 - iX;
        x xVar = this.f16317d;
        Object obj2 = xVar.f16367q.get(i19);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        j5 j5Var = (j5) obj2;
        MMActivity activity = xVar.f16351a;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        c1 c1VarA = zVar.a(activity).a(qh2.w.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        boolean z17 = j5Var instanceof vg2.b;
        di2.a aVar = xVar.f16354d;
        if (z17) {
            JSONObject jSONObjectG = bh2.l.f15935a.g(j5Var, aVar, i19);
            NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) view.findViewWithTag("nearby-live-preview-view-tag");
            if (nearbyLivePreviewView != null) {
                jSONObjectG.put("playstatus", nearbyLivePreviewView.getPlayStatus());
                String streamId = nearbyLivePreviewView.getStreamId();
                if (streamId == null) {
                    streamId = "";
                }
                jSONObjectG.put("streamid", streamId);
            }
            h0 h0Var = (h0) n0.c(h0.class);
            vg2.b bVar = z17 ? (vg2.b) j5Var : null;
            long j16 = i19;
            u1 u1Var = u1.f434591n;
            MMFinderFragment fragment = xVar.f16353c;
            kotlin.jvm.internal.o.g(fragment, "fragment");
            jz jzVar = (jz) zVar.b(fragment).a(jz.class);
            String str2 = (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string;
            String string2 = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            h0Var.ob(bVar, j16, u1Var, str2, "", "", string2);
        }
        al2 al2Var = xVar.f16366p;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        String string3 = al2Var.getString(2);
        if (string3 == null) {
            string3 = "";
        }
        ArrayList data = xVar.f16367q;
        int i26 = aVar.f211705i == 1 ? 6 : 5;
        Bundle bundle2 = new Bundle();
        bundle2.putString("topic_id", aVar.f211698b);
        bundle2.putString("topic_title", aVar.f211700d);
        bundle2.putString("tag_id", aVar.f211699c);
        if (j5Var instanceof g0) {
            bundle2.putInt("page_position", 1);
            bundle2.putInt("card_index", i19);
            a32 a32Var = (a32) ((g0) j5Var).f381530n.getCustom(15);
            if (a32Var == null || (d32Var = (d32) a32Var.getCustom(1)) == null || (e32Var = (e32) d32Var.getCustom(1)) == null) {
                i18 = 0;
            } else {
                i18 = 0;
                LinkedList list = e32Var.getList(0);
                if (list != null) {
                    size = list.size();
                }
                bundle2.putInt("card_profile_num", size + 1);
            }
            size = i18;
            bundle2.putInt("card_profile_num", size + 1);
        }
        if (z17) {
            vg2.b bVar2 = z17 ? (vg2.b) j5Var : null;
            if (bVar2 != null && (o22Var = bVar2.f381530n) != null && (ug1Var2 = (ug1) o22Var.getCustom(11)) != null) {
                String string4 = ug1Var2.getString(6);
                bundle2.putString("card_tag", string4 == null ? "null" : string4);
            }
        } else {
            f1 f1Var = j5Var instanceof f1 ? (f1) j5Var : null;
            if (f1Var != null && (ug1Var = f1Var.f355336d) != null) {
                String string5 = ug1Var.getString(6);
                bundle2.putString("card_tag", string5 == null ? "null" : string5);
            }
        }
        xc xcVar = ((vh2.e) ((p0) aVar.f211704h).f229565b).f381769a.f381781f;
        bundle2.putInt("tiling_switch", (xcVar == null || !xcVar.f335139f) ? 0 : 1);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        fi2.o oVar = xVar.f16372v;
        oVar.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar2 = (jz) zVar.a((AppCompatActivity) context).a(jz.class);
        String str3 = (jzVar2 == null || (str = jzVar2.f126832o) == null) ? "" : str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            obj = "Check failed.";
            i17 = i26;
            bundle = bundle2;
            z16 = false;
        } else {
            obj = "Check failed.";
            StringBuilder sb6 = new StringBuilder("[isFastClick] true, currentClickTime:");
            sb6.append(jCurrentTimeMillis);
            sb6.append(", lastClickTime:");
            i17 = i26;
            bundle = bundle2;
            sb6.append(q52.i.f333220a);
            m2.j("FinderFastClickHandler", sb6.toString(), null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            m2.j("NewEntranceViewItemClick", "onItemClick pos:" + i16 + " feed:" + j5Var + " return for fastClick", null);
            return;
        }
        m2.j("NewEntranceViewItemClick", "onItemClick pos:" + i16 + " feed:" + j5Var, null);
        Context context2 = oVar.f229557a;
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException(obj.toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3();
        boolean z18 = j5Var instanceof BaseFinderFeed;
        if (z18) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            if (j4.f304079a.C(baseFinderFeed)) {
                xf2.e.f422991a.a(new fi2.n(baseFinderFeed.getFeedObject()));
                BaseFinderFeed baseFinderFeed2 = z18 ? baseFinderFeed : null;
                FinderObject feedObject2 = (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null) ? null : feedObject.getFeedObject();
                if (feedObject2 != null) {
                    objArr = null;
                    m2.j("Finder.FeedFullLiveConvert", "handleClick rewrite commentScene:" + al2VarJ3.getInteger(5) + ", sessionBuffer:" + feedObject2.getSessionBuffer(), null);
                    bv4.m mVarC = n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((f3) mVarC).se(feedObject2, al2VarJ3.getInteger(5), null);
                } else {
                    objArr = null;
                }
                i7 i7Var = i7.f217222b;
                Context context3 = view.getContext();
                kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                i7Var.c(view, (AppCompatActivity) context3, baseFinderFeed, up2.a.f374657h, new fi2.l(oVar, i19, j5Var, data, view, str3, string3, i17, bundle, null, jElapsedRealtime));
                m2.j("FinderLiveSquareTabLifeCycleReport", "enterLiveRoom", objArr);
                hg2.a.f261458d = "page_live_flow";
                i0.f230361a.b(al2VarJ3, j5Var, 18);
                return;
            }
        }
        if (j5Var instanceof kr) {
            oVar.f229560d = ((kr) j5Var).f101356h;
            FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
            boolean z19 = x8.f182599a;
            finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
            finderBroadcastEidClickStruct.u("");
            finderBroadcastEidClickStruct.p(oVar.b(i19, view, "onItemClick"));
            finderBroadcastEidClickStruct.B("");
            finderBroadcastEidClickStruct.y("");
            String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderBroadcastEidClickStruct.w(strYa);
            finderBroadcastEidClickStruct.r(al2VarJ3.getString(1));
            finderBroadcastEidClickStruct.q(String.valueOf(al2VarJ3.getInteger(5)));
            finderBroadcastEidClickStruct.A(string3);
            finderBroadcastEidClickStruct.x("");
            finderBroadcastEidClickStruct.v("");
            finderBroadcastEidClickStruct.s("all_my_follow");
            finderBroadcastEidClickStruct.t("");
            finderBroadcastEidClickStruct.z(((v4) ((x0) n0.c(x0.class))).Md());
            finderBroadcastEidClickStruct.k();
        }
    }
}
