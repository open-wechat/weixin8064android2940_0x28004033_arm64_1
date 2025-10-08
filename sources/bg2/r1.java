package bg2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.feed.bg;
import com.tencent.mm.plugin.finder.feed.l10;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import pp2.c7;
import pp2.f5;
import sf2.j5;
import v52.p3;
import wq4.a04;
import wq4.i52;
import wq4.i71;
import wq4.ji1;
import wq4.jp1;
import wq4.le2;
import wq4.mx3;
import wq4.oz1;
import wq4.qw1;
import wq4.rw1;
import wq4.se2;
import wq4.xz3;
import wq4.y61;
import wq4.zd2;
import wq4.zg0;
import x52.nl;

/* loaded from: classes9.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f15616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f15618f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f15619g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f15620h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f15621i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f15622m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f15623n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u1 u1Var, int i16, j5 j5Var, ArrayList arrayList, View view, String str, String str2, long j16) {
        super(2);
        this.f15616d = u1Var;
        this.f15617e = i16;
        this.f15618f = j5Var;
        this.f15619g = arrayList;
        this.f15620h = view;
        this.f15621i = str;
        this.f15622m = str2;
        this.f15623n = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        int i16;
        String str3;
        String nickName;
        String str4;
        FinderItem feedObject;
        FinderItem feedObject2;
        FinderObject feedObject3;
        zd2 object_extend;
        le2 le2Var;
        se2 se2Var;
        String string;
        String string2;
        String string3;
        FinderItem feedObject4;
        jp1 liveInfo;
        i52 i52Var;
        i52 i52Var2;
        String strX;
        ArrayList arrayList;
        md2.g gVar;
        long j16;
        int i17;
        String string4;
        Object string5;
        String string6;
        String string7;
        String nickName2;
        FinderItem feedObject5;
        FinderObject feedObject6;
        zd2 object_extend2;
        le2 le2Var2;
        se2 se2Var2;
        FinderItem feedObject7;
        FinderItem feedObject8;
        i52 i52Var3;
        i52 i52Var4;
        FinderItem feedObject9;
        FinderItem feedObject10;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        ji1 liveDesc;
        FinderItem feedObject11;
        FinderItem feedObject12;
        FinderItem feedObject13;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = intent;
        u1 u1Var = this.f15616d;
        u1Var.getClass();
        StringBuilder sb6 = new StringBuilder("enterLiveRoom pos: ");
        int i18 = this.f15617e;
        sb6.append(i18);
        sb6.append(" launchWithAnim: ");
        sb6.append(zBooleanValue);
        m2.j("NearbyLiveViewCallback", sb6.toString(), null);
        j5 feed = this.f15618f;
        if (feed instanceof l10) {
            i71 i71Var = new i71();
            l10 l10Var = (l10) feed;
            i71Var.set(0, new LinkedList(l10Var.f101388n));
            oz1 oz1Var = l10Var.f101389o;
            i71Var.set(1, oz1Var != null ? (FinderJumpInfo) oz1Var.getCustom(0) : null);
            intent2.putExtra("FINDER_JUMP_INFO_WITH_OUTSIDE", i71Var.toByteArray());
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        p3 p3Var = p3.f378610a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420476j1).getValue()).p()).intValue() == 1;
        md2.g gVar2 = md2.g.f304041a;
        String str5 = this.f15621i;
        String str6 = this.f15622m;
        long j17 = this.f15623n;
        AbsNearByFragment absNearByFragment = u1Var.f15635b;
        if (z16) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(feed);
            intent2.putExtra("key_chnl_extra", u1Var.a(i18, this.f15620h, "onItemClick"));
            if (absNearByFragment == null || (strX = absNearByFragment.X()) == null) {
                strX = "";
            }
            intent2.putExtra("key_click_sub_tab_context_id", strX);
            boolean z17 = feed instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed = z17 ? (BaseFinderFeed) feed : null;
            long id6 = 0;
            if (baseFinderFeed == null || (feedObject13 = baseFinderFeed.getFeedObject()) == null) {
                arrayList = arrayList2;
                gVar = gVar2;
                j16 = 0;
            } else {
                long id7 = feedObject13.getId();
                gVar = gVar2;
                arrayList = arrayList2;
                j16 = id7;
            }
            intent2.putExtra("CURRENT_FEED_ID", j16);
            intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
            int i19 = xb5.z.f422320a;
            intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 1);
            rw1 rw1Var = new rw1();
            qw1 qw1Var = new qw1();
            y61 y61Var = new y61();
            MMActivity activity = u1Var.f15634a;
            kotlin.jvm.internal.o.g(activity, "activity");
            c7 c7Var = (c7) d05.z.f207384a.a(activity).c(c7.class);
            BaseFinderFeed baseFinderFeed2 = z17 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed2 != null && (feedObject12 = baseFinderFeed2.getFeedObject()) != null) {
                id6 = feedObject12.getId();
            }
            i16 = i18;
            y61 y61VarC3 = ((bg) c7Var).C3(id6);
            if (y61VarC3 != null) {
                i17 = 0;
                string4 = y61VarC3.getString(0);
            } else {
                i17 = 0;
                string4 = null;
            }
            y61Var.set(i17, string4);
            qw1Var.set(i17, y61Var);
            rw1Var.set(i17, qw1Var);
            BaseFinderFeed baseFinderFeed3 = z17 ? (BaseFinderFeed) feed : null;
            rw1Var.set(1, (baseFinderFeed3 == null || (feedObject11 = baseFinderFeed3.getFeedObject()) == null) ? null : feedObject11.getDescription());
            BaseFinderFeed baseFinderFeed4 = z17 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed4 == null || (feedObject10 = baseFinderFeed4.getFeedObject()) == null || (finderObject = feedObject10.getFinderObject()) == null || (objectDesc = finderObject.getObjectDesc()) == null || (liveDesc = objectDesc.getLiveDesc()) == null || (string5 = liveDesc.getString(1)) == null) {
                string5 = "";
            }
            rw1Var.set(3, string5);
            BaseFinderFeed baseFinderFeed5 = z17 ? (BaseFinderFeed) feed : null;
            rw1Var.set(2, (baseFinderFeed5 == null || (feedObject9 = baseFinderFeed5.getFeedObject()) == null) ? null : feedObject9.getLocation());
            intent2.putExtra("PRE_JOIN_LIVE_INFO", rw1Var.toByteArray());
            intent2.putExtra("KEY_PARAMS_NOT_KEEP_CUR_LIVE", true);
            Bundle bundle = new Bundle();
            boolean z18 = absNearByFragment instanceof NearbyLiveSquareTabFragment;
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = z18 ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
            if (nearbyLiveSquareTabFragment == null || (i52Var4 = nearbyLiveSquareTabFragment.f114605s) == null || (string6 = Integer.valueOf(i52Var4.getInteger(0)).toString()) == null) {
                string6 = "";
            }
            bundle.putString("tab_id", string6);
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = z18 ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
            if (nearbyLiveSquareTabFragment2 == null || (i52Var3 = nearbyLiveSquareTabFragment2.f114606t) == null || (string7 = Integer.valueOf(i52Var3.getInteger(0)).toString()) == null) {
                string7 = "";
            }
            bundle.putString("sub_tab_id", string7);
            str3 = "card_index";
            bundle.putString(str3, String.valueOf(i16));
            intent2.putExtra("KEY_PARAMS_ENTRANCE_REPORT_INFO", bundle);
            oh5.l lVarC = gVar.c(arrayList, feed, false);
            List list = (List) lVarC.f319907d;
            int iIntValue = ((Number) lVarC.f319908e).intValue();
            zg0 zg0Var = new zg0();
            zg0Var.set(0, str5);
            zg0Var.set(1, str6);
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            a04 a04Var = new a04();
            a04Var.set(8, Boolean.TRUE);
            zg0Var.set(7, a04Var);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            mx3Var.set(1, Integer.valueOf(u1Var.b().getInteger(5)));
            boolean z19 = feed instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed6 = z19 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed6 == null || (feedObject8 = baseFinderFeed6.getFeedObject()) == null || (nickName2 = feedObject8.getNickName()) == null) {
                nickName2 = "";
            }
            mx3Var.set(2, nickName2);
            BaseFinderFeed baseFinderFeed7 = z19 ? (BaseFinderFeed) feed : null;
            mx3Var.set(5, (baseFinderFeed7 == null || (feedObject7 = baseFinderFeed7.getFeedObject()) == null) ? null : feedObject7.getFeedObject());
            zg0Var.set(6, mx3Var);
            a04 a04Var2 = new a04();
            LinkedList list2 = a04Var2.getList(20);
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(j17));
            list2.add(xz3Var);
            BaseFinderFeed baseFinderFeed8 = z19 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed8 != null && (feedObject5 = baseFinderFeed8.getFeedObject()) != null && (feedObject6 = feedObject5.getFeedObject()) != null && (object_extend2 = feedObject6.getObject_extend()) != null && (le2Var2 = (le2) object_extend2.getCustom(12)) != null && (se2Var2 = (se2) le2Var2.getCustom(10)) != null) {
                a04Var2.set(30, new com.tencent.mm.protobuf.g(se2Var2.toByteArray()));
            }
            zg0Var.set(7, a04Var2);
            str = "";
            str4 = "sub_tab_id";
            str2 = "tab_id";
            ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(u1Var.f15634a, intent2, list, iIntValue, zg0Var, null);
        } else {
            str = "";
            str2 = "tab_id";
            i16 = i18;
            str3 = "card_index";
            oh5.l lVarC2 = gVar2.c(this.f15619g, feed, false);
            List list3 = (List) lVarC2.f319907d;
            int iIntValue2 = ((Number) lVarC2.f319908e).intValue();
            zg0 zg0Var2 = new zg0();
            zg0Var2.set(0, str5);
            zg0Var2.set(1, str6);
            zg0Var2.set(2, Boolean.FALSE);
            zg0Var2.set(3, 1001);
            zg0Var2.set(4, -1);
            zg0Var2.set(5, -1);
            a04 a04Var3 = new a04();
            a04Var3.set(8, Boolean.TRUE);
            LinkedList list4 = a04Var3.getList(20);
            xz3 xz3Var2 = new xz3();
            xz3Var2.set(0, "UserClick");
            xz3Var2.set(1, Long.valueOf(j17));
            list4.add(xz3Var2);
            boolean z26 = feed instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed9 = z26 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed9 != null && (feedObject2 = baseFinderFeed9.getFeedObject()) != null && (feedObject3 = feedObject2.getFeedObject()) != null && (object_extend = feedObject3.getObject_extend()) != null && (le2Var = (le2) object_extend.getCustom(12)) != null && (se2Var = (se2) le2Var.getCustom(10)) != null) {
                a04Var3.set(30, new com.tencent.mm.protobuf.g(se2Var.toByteArray()));
            }
            zg0Var2.set(7, a04Var3);
            mx3 mx3Var2 = new mx3();
            mx3Var2.set(1, Integer.valueOf(u1Var.b().getInteger(5)));
            BaseFinderFeed baseFinderFeed10 = z26 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed10 == null || (feedObject = baseFinderFeed10.getFeedObject()) == null || (nickName = feedObject.getNickName()) == null) {
                nickName = str;
            }
            mx3Var2.set(2, nickName);
            zg0Var2.set(6, mx3Var2);
            str4 = "sub_tab_id";
            ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(u1Var.f15634a, intent2, list3, iIntValue2, zg0Var2, null);
        }
        kotlin.jvm.internal.o.g(feed, "feed");
        lf0.g gVar3 = new lf0.g();
        boolean z27 = absNearByFragment instanceof NearbyLiveSquareTabFragment;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment3 = z27 ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
        if (nearbyLiveSquareTabFragment3 == null || (i52Var2 = nearbyLiveSquareTabFragment3.f114605s) == null || (string = Integer.valueOf(i52Var2.getInteger(0)).toString()) == null) {
            string = str;
        }
        gVar3.s(str2, string);
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment4 = z27 ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
        if (nearbyLiveSquareTabFragment4 == null || (i52Var = nearbyLiveSquareTabFragment4.f114606t) == null || (string2 = Integer.valueOf(i52Var.getInteger(0)).toString()) == null) {
            string2 = str;
        }
        gVar3.s(str4, string2);
        gVar3.s("card_type", 1);
        gVar3.s(str3, Integer.valueOf(i16));
        sf2.f1 f1Var = feed instanceof sf2.f1 ? (sf2.f1) feed : null;
        if (f1Var == null || (feedObject4 = f1Var.getFeedObject()) == null || (liveInfo = feedObject4.getLiveInfo()) == null || (string3 = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string3 = str;
        }
        gVar3.s("liveid", string3);
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z28 = x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        finderBroadcastEidClickStruct.u(str);
        finderBroadcastEidClickStruct.p(str);
        finderBroadcastEidClickStruct.B(str);
        finderBroadcastEidClickStruct.y(str);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = str;
        }
        finderBroadcastEidClickStruct.w(strYa);
        String string8 = u1Var.b().getString(1);
        if (string8 == null) {
            string8 = str;
        }
        finderBroadcastEidClickStruct.r(string8);
        finderBroadcastEidClickStruct.q(u1Var.c());
        finderBroadcastEidClickStruct.A(str);
        finderBroadcastEidClickStruct.x(str);
        finderBroadcastEidClickStruct.v(str);
        finderBroadcastEidClickStruct.s("more_page_card");
        String string9 = gVar3.toString();
        kotlin.jvm.internal.o.f(string9, "toString(...)");
        finderBroadcastEidClickStruct.t(wk5.i0.r(string9, ",", ";", false));
        finderBroadcastEidClickStruct.z(((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidClickStruct.k();
        y72.o.f432763a.a("startActivity");
        return oh5.f0.f319900a;
    }
}
