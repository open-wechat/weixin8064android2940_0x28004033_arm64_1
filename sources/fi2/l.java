package fi2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.bg;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.c7;
import sf2.j5;
import v52.f1;
import wq4.a04;
import wq4.c22;
import wq4.dr2;
import wq4.i71;
import wq4.ji1;
import wq4.mx3;
import wq4.oz1;
import wq4.qw1;
import wq4.rw1;
import wq4.xz3;
import wq4.y61;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f229540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f229542f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f229543g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f229544h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f229545i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f229546m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f229547n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Bundle f229548o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ j5 f229549p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f229550q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, int i16, j5 j5Var, ArrayList arrayList, View view, String str, String str2, int i17, Bundle bundle, j5 j5Var2, long j16) {
        super(2);
        this.f229540d = oVar;
        this.f229541e = i16;
        this.f229542f = j5Var;
        this.f229543g = arrayList;
        this.f229544h = view;
        this.f229545i = str;
        this.f229546m = str2;
        this.f229547n = i17;
        this.f229548o = bundle;
        this.f229549p = j5Var2;
        this.f229550q = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        long id6;
        int i16;
        String string;
        Object string2;
        String nickName;
        int i17;
        FinderObject feedObject;
        FinderItem feedObject2;
        FinderItem feedObject3;
        FinderItem feedObject4;
        FinderItem feedObject5;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        ji1 liveDesc;
        FinderItem feedObject6;
        FinderItem feedObject7;
        FinderItem feedObject8;
        int i18;
        String string3;
        Object string4;
        int i19;
        String nickName2;
        FinderItem feedObject9;
        dr2 dr2Var;
        FinderItem feedObject10;
        FinderItem feedObject11;
        FinderItem feedObject12;
        FinderObject finderObject2;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc2;
        FinderItem feedObject13;
        FinderItem feedObject14;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = intent;
        o oVar = this.f229540d;
        oVar.getClass();
        j5 j5Var = this.f229542f;
        if (j5Var instanceof ug2.h0) {
            i71 i71Var = new i71();
            ug2.h0 h0Var = (ug2.h0) j5Var;
            i71Var.set(0, new LinkedList(h0Var.f372850t));
            oz1 oz1Var = h0Var.f372851u;
            i71Var.set(1, oz1Var != null ? (FinderJumpInfo) oz1Var.getCustom(0) : null);
            intent2.putExtra("FINDER_JUMP_INFO_WITH_OUTSIDE", i71Var.toByteArray());
        }
        if (j5Var instanceof ug2.g0) {
            ug2.g0 g0Var = (ug2.g0) j5Var;
            if (g0Var.f372849t) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 13);
                g0Var.f372849t = false;
            }
        }
        md2.g gVar = md2.g.f304041a;
        int i26 = this.f229541e;
        View view = this.f229544h;
        String str2 = this.f229545i;
        String str3 = this.f229546m;
        int i27 = this.f229547n;
        Bundle bundle = this.f229548o;
        Context context = oVar.f229557a;
        long id7 = 0;
        if (i27 == 3 || i27 == 6) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(j5Var);
            intent2.putExtra("key_chnl_extra", oVar.b(i26, view, "onItemClick"));
            boolean z16 = j5Var instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed = z16 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed == null || (feedObject8 = baseFinderFeed.getFeedObject()) == null) {
                str = "key_chnl_extra";
                id6 = 0;
            } else {
                str = "key_chnl_extra";
                id6 = feedObject8.getId();
            }
            intent2.putExtra("CURRENT_FEED_ID", id6);
            intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
            rw1 rw1Var = new rw1();
            qw1 qw1Var = new qw1();
            y61 y61Var = new y61();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            boolean z17 = context instanceof AppCompatActivity;
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            String str4 = str;
            c7 c7Var = (c7) zVar.a(appCompatActivity).c(c7.class);
            BaseFinderFeed baseFinderFeed2 = z16 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed2 != null && (feedObject7 = baseFinderFeed2.getFeedObject()) != null) {
                id7 = feedObject7.getId();
            }
            y61 y61VarC3 = ((bg) c7Var).C3(id7);
            if (y61VarC3 != null) {
                i16 = 0;
                string = y61VarC3.getString(0);
            } else {
                i16 = 0;
                string = null;
            }
            y61Var.set(i16, string);
            qw1Var.set(i16, y61Var);
            rw1Var.set(i16, qw1Var);
            BaseFinderFeed baseFinderFeed3 = z16 ? (BaseFinderFeed) j5Var : null;
            rw1Var.set(1, (baseFinderFeed3 == null || (feedObject6 = baseFinderFeed3.getFeedObject()) == null) ? null : feedObject6.getDescription());
            BaseFinderFeed baseFinderFeed4 = z16 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed4 == null || (feedObject5 = baseFinderFeed4.getFeedObject()) == null || (finderObject = feedObject5.getFinderObject()) == null || (objectDesc = finderObject.getObjectDesc()) == null || (liveDesc = objectDesc.getLiveDesc()) == null || (string2 = liveDesc.getString(1)) == null) {
                string2 = "";
            }
            rw1Var.set(3, string2);
            BaseFinderFeed baseFinderFeed5 = z16 ? (BaseFinderFeed) j5Var : null;
            rw1Var.set(2, (baseFinderFeed5 == null || (feedObject4 = baseFinderFeed5.getFeedObject()) == null) ? null : feedObject4.getLocation());
            intent2.putExtra("PRE_JOIN_LIVE_INFO", rw1Var.toByteArray());
            if (z16) {
                intent2.putExtra("CURRENT_FEED_ID", ((BaseFinderFeed) j5Var).getFeedObject().getId());
            }
            intent2.putExtra("KEY_PARAMS_NOT_KEEP_CUR_LIVE", true);
            if (bundle != null) {
                intent2.putExtra("KEY_PARAMS_ENTRANCE_REPORT_INFO", bundle);
                intent2.putExtra(str4, oVar.a(bundle));
            }
            oh5.l lVarC = gVar.c(arrayList, j5Var, false);
            List list = (List) lVarC.f319907d;
            int iIntValue = ((Number) lVarC.f319908e).intValue();
            zg0 zg0Var = new zg0();
            zg0Var.set(0, str2);
            zg0Var.set(1, str3);
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            mx3Var.set(1, Integer.valueOf(((jz) zVar.a(appCompatActivity).a(jz.class)).J3().getInteger(5)));
            boolean z18 = j5Var instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed6 = z18 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed6 == null || (feedObject3 = baseFinderFeed6.getFeedObject()) == null || (nickName = feedObject3.getNickName()) == null) {
                nickName = "";
            }
            mx3Var.set(2, nickName);
            BaseFinderFeed baseFinderFeed7 = z18 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed7 == null || (feedObject2 = baseFinderFeed7.getFeedObject()) == null) {
                i17 = 5;
                feedObject = null;
            } else {
                feedObject = feedObject2.getFeedObject();
                i17 = 5;
            }
            mx3Var.set(i17, feedObject);
            zg0Var.set(6, mx3Var);
            a04 a04Var = new a04();
            LinkedList list2 = a04Var.getList(20);
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(this.f229550q));
            list2.add(xz3Var);
            zg0Var.set(7, a04Var);
            ((f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(oVar.f229557a, intent2, list, iIntValue, zg0Var, null);
        } else {
            intent2.putExtra("key_chnl_extra", oVar.b(i26, view, "onItemClick"));
            intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
            boolean z19 = j5Var instanceof BaseFinderFeed;
            if (z19) {
                intent2.putExtra("CURRENT_FEED_ID", ((BaseFinderFeed) j5Var).getFeedObject().getId());
            }
            if (bundle != null) {
                intent2.putExtra("KEY_PARAMS_ENTRANCE_REPORT_INFO", bundle);
                intent2.putExtra("key_chnl_extra", oVar.a(bundle));
            }
            rw1 rw1Var2 = new rw1();
            qw1 qw1Var2 = new qw1();
            y61 y61Var2 = new y61();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar2 = d05.z.f207384a;
            boolean z26 = context instanceof AppCompatActivity;
            if (!z26) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity2 = (AppCompatActivity) context;
            c7 c7Var2 = (c7) zVar2.a(appCompatActivity2).c(c7.class);
            BaseFinderFeed baseFinderFeed8 = z19 ? (BaseFinderFeed) j5Var : null;
            y61 y61VarC32 = ((bg) c7Var2).C3((baseFinderFeed8 == null || (feedObject14 = baseFinderFeed8.getFeedObject()) == null) ? 0L : feedObject14.getId());
            if (y61VarC32 != null) {
                i18 = 0;
                string3 = y61VarC32.getString(0);
            } else {
                i18 = 0;
                string3 = null;
            }
            y61Var2.set(i18, string3);
            qw1Var2.set(i18, y61Var2);
            rw1Var2.set(i18, qw1Var2);
            BaseFinderFeed baseFinderFeed9 = z19 ? (BaseFinderFeed) j5Var : null;
            rw1Var2.set(1, (baseFinderFeed9 == null || (feedObject13 = baseFinderFeed9.getFeedObject()) == null) ? null : feedObject13.getDescription());
            BaseFinderFeed baseFinderFeed10 = z19 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed10 == null || (feedObject12 = baseFinderFeed10.getFeedObject()) == null || (finderObject2 = feedObject12.getFinderObject()) == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc2 = objectDesc2.getLiveDesc()) == null || (string4 = liveDesc2.getString(1)) == null) {
                string4 = "";
            }
            rw1Var2.set(3, string4);
            BaseFinderFeed baseFinderFeed11 = z19 ? (BaseFinderFeed) j5Var : null;
            rw1Var2.set(2, (baseFinderFeed11 == null || (feedObject11 = baseFinderFeed11.getFeedObject()) == null) ? null : feedObject11.getLocation());
            intent2.putExtra("PRE_JOIN_LIVE_INFO", rw1Var2.toByteArray());
            intent2.putExtra("KEY_PARAMS_NOT_KEEP_CUR_LIVE", true);
            c22 c22Var = new c22();
            ArrayList<j5> arrayList2 = this.f229543g;
            for (j5 j5Var2 : arrayList2) {
                if (j5Var2 instanceof vg2.b) {
                    vg2.b bVar = (vg2.b) j5Var2;
                    if (bVar.getFeedObject().field_id != 0) {
                        c22Var.getList(0).add(Long.valueOf(bVar.getFeedObject().field_id));
                    }
                }
            }
            j5 j5Var3 = this.f229549p;
            boolean z27 = j5Var3 instanceof ug2.q;
            if (z27) {
                LinkedList list3 = c22Var.getList(0);
                ArrayList arrayList3 = ((ug2.q) j5Var3).f372871e;
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    j5 j5Var4 = (j5) it.next();
                    ug2.p pVar = j5Var4 instanceof ug2.p ? (ug2.p) j5Var4 : null;
                    arrayList4.add((pVar == null || (feedObject10 = pVar.getFeedObject()) == null) ? null : Long.valueOf(feedObject10.field_id));
                }
                list3.addAll(arrayList4);
            }
            c22Var.set(2, j5Var instanceof vg2.b ? ((vg2.b) j5Var).f381531o.f407003n : z27 ? ((ug2.q) j5Var3).f372870d.f407003n : null);
            ci2.c cVar = oVar.f229559c;
            c22Var.set(1, (cVar == null || (dr2Var = ((vh2.e) cVar).f381769a.f381779d) == null) ? null : dr2Var.f397529i);
            if (!c22Var.getList(0).isEmpty()) {
                intent2.putExtra("KEY_ENTER_LIVE_PARAM_SQUARE_EXTRA_INFO", c22Var.toByteArray());
            }
            oh5.l lVarC2 = gVar.c(arrayList2, j5Var, false);
            List list4 = (List) lVarC2.f319907d;
            int iIntValue2 = ((Number) lVarC2.f319908e).intValue();
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar3 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((jz) zVar3.a((AppCompatActivity) context2).a(jz.class)).f126830m == 182) {
                for (int i28 = 0; i28 < iIntValue2; i28++) {
                    ArrayList arrayList5 = list4 instanceof ArrayList ? (ArrayList) list4 : null;
                    if (arrayList5 != null) {
                    }
                }
                i19 = 0;
                iIntValue2 = 0;
            } else {
                i19 = 0;
            }
            zg0 zg0Var2 = new zg0();
            zg0Var2.set(i19, str2);
            zg0Var2.set(1, str3);
            zg0Var2.set(2, Boolean.FALSE);
            zg0Var2.set(3, 1001);
            zg0Var2.set(4, -1);
            zg0Var2.set(5, 1);
            mx3 mx3Var2 = new mx3();
            d05.z zVar4 = d05.z.f207384a;
            if (!z26) {
                throw new IllegalStateException("Check failed.".toString());
            }
            mx3Var2.set(1, Integer.valueOf(((jz) zVar4.a(appCompatActivity2).a(jz.class)).J3().getInteger(5)));
            BaseFinderFeed baseFinderFeed12 = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed12 == null || (feedObject9 = baseFinderFeed12.getFeedObject()) == null || (nickName2 = feedObject9.getNickName()) == null) {
                nickName2 = "";
            }
            mx3Var2.set(2, nickName2);
            zg0Var2.set(6, mx3Var2);
            ((f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(oVar.f229557a, intent2, list4, iIntValue2, zg0Var2, null);
        }
        y72.o.f432763a.a("startActivity");
        return oh5.f0.f319900a;
    }
}
