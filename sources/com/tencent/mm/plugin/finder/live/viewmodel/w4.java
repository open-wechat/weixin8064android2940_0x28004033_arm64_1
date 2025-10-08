package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.hu1;
import wq4.ik1;
import wq4.it3;
import wq4.jt3;
import wq4.k52;
import wq4.ny2;
import wq4.py1;
import wq4.s62;
import wq4.sf1;
import wq4.zw2;
import y62.zn;

/* loaded from: classes.dex */
public final class w4 extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f111015m;

    /* renamed from: n */
    public RecyclerView f111016n;

    /* renamed from: o */
    public final ArrayList f111017o;

    /* renamed from: p */
    public di5.l f111018p;

    /* renamed from: q */
    public qe2.a2 f111019q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f111015m = "FinderLivePostCameraOptPanelUIC";
        this.f111017o = new ArrayList();
    }

    public static final void N3(w4 w4Var, hu1 hu1Var) {
        w4Var.V3(hu1Var);
        RecyclerView recyclerView = (RecyclerView) w4Var.F3(R.id.eqg);
        w4Var.f111016n = recyclerView;
        w4Var.f111018p = new o4(w4Var);
        if (recyclerView != null) {
            recyclerView.setAdapter(new j4(w4Var));
        }
        RecyclerView recyclerView2 = w4Var.f111016n;
        if (recyclerView2 == null) {
            return;
        }
        final Context contextB3 = w4Var.B3();
        recyclerView2.setLayoutManager(new LinearLayoutManager(contextB3) { // from class: com.tencent.mm.plugin.finder.live.viewmodel.FinderLivePostCameraOptPanelUIC$initPostLayout$2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollHorizontally */
            public boolean getF92972n() {
                return false;
            }
        });
    }

    public final void O3(Intent intent) throws JSONException {
        Intent intent2;
        Intent intent3;
        Intent intent4;
        com.tencent.mm.sdk.platformtools.m2.j(this.f111015m, "[checkAutoShow3D]", null);
        if (intent == null) {
            MMActivity mMActivityA3 = A3();
            intent = mMActivityA3 != null ? mMActivityA3.getIntent() : null;
        }
        int intExtra = intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0;
        if (intExtra == 7) {
            Q3();
            MMActivity mMActivityA32 = A3();
            if (mMActivityA32 == null || (intent2 = mMActivityA32.getIntent()) == null) {
                return;
            }
            intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            return;
        }
        if (intExtra == 11) {
            ah0.v.T(1000L, new l4(this));
            MMActivity mMActivityA33 = A3();
            if (mMActivityA33 == null || (intent3 = mMActivityA33.getIntent()) == null) {
                return;
            }
            intent3.putExtra("KEY_PARAMS_DO_ACTION", 0);
            return;
        }
        if (intExtra != 16) {
            return;
        }
        ah0.v.T(1000L, new m4(intent, this));
        MMActivity mMActivityA34 = A3();
        if (mMActivityA34 == null || (intent4 = mMActivityA34.getIntent()) == null) {
            return;
        }
        intent4.putExtra("KEY_PARAMS_DO_ACTION", 0);
    }

    public final boolean P3(int i16) {
        Object next;
        Iterator it = this.f111017o.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((e6) next).f110625a == i16) {
                break;
            }
        }
        return next != null;
    }

    public final void Q3() throws JSONException {
        int iB;
        ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444365i).getValue();
        zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
        com.tencent.mm.plugin.finder.assist.b3.f96532a.o(getStore().getLiveRoomData(), 2, 2 - (zw2Var != null ? zw2Var.getInteger(13) : 0), zw2Var != null ? zw2Var.getString(0) : null);
        FinderJumpInfo finderJumpInfo = ((zd2.v0) business(zd2.v0.class)).M2;
        if (finderJumpInfo != null) {
            b43.x0 x0Var = b43.x0.f11923a;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int i16 = x0Var.a(context).y;
            MMActivity mMActivityA3 = A3();
            int i17 = i16 - (mMActivityA3 != null ? oj.m(mMActivityA3).bottom : 0);
            MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
            int half_page_custom_height = mini_app_info != null ? mini_app_info.getHalf_page_custom_height() : 0;
            boolean zK = oj.k(B3());
            if (half_page_custom_height > 0) {
                iB = is4.a.b(B3(), half_page_custom_height) + (zK ? i17 : 0);
            } else {
                iB = 544;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f111015m, "half_page_custom_height=" + half_page_custom_height + " navHeight=" + i17 + " isNavigationBarVisibility=" + zK, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context contextB3 = B3();
            it3 it3Var = new it3();
            jt3 jt3Var = new jt3();
            jt3Var.set(3, Integer.valueOf(iB));
            Boolean bool = Boolean.FALSE;
            jt3Var.set(0, bool);
            jt3Var.set(1, bool);
            jt3Var.set(2, Boolean.TRUE);
            it3Var.set(2, jt3Var);
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429611c = it3Var;
            y42.t2.g(t2Var, contextB3, l0Var, 0, null, 8, null);
        }
    }

    public final void R3() throws JSONException {
        k72.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "clickMusic", null);
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.N() && k4Var.M(getStore().getLiveRoomData())) {
            MMActivity mMActivityA3 = A3();
            if (mMActivityA3 != null) {
                ((w7) d05.z.f207384a.a(mMActivityA3).a(w7.class)).B = ((w7) d05.z.f207384a.a(mMActivityA3).a(w7.class)).f111025e;
                ((w7) d05.z.f207384a.a(mMActivityA3).a(w7.class)).D3();
            }
            d72.b.M3(this, aj0.b.f3770j2, null, 2, null);
        } else if (k4Var.N()) {
            kc kcVar = this.f208501e;
            if (kcVar != null && (fVar = (k72.f) kcVar.getController(k72.f.class)) != null) {
                fVar.T3();
            }
        } else {
            d72.b.M3(this, aj0.b.f3759g2, null, 2, null);
        }
        if (!k4Var.N() || !k4Var.M(getStore().getLiveRoomData())) {
            xc2.e eVar = xc2.e.f422337a;
            eVar.j("anchorlive.bottom.music.bgmusic", false);
            eVar.j("anchorlive.bottom.music.song", false);
        }
        xc2.e.b(xc2.e.f422337a, "startlive.bottom.music", false, false, 6, null);
    }

    public final void S3() {
        Context contextB3 = B3();
        zp2.v0 v0Var = zp2.v0.f446720a;
        Intent intent = new Intent(contextB3, (Class<?>) ((oh5.n) zp2.v0.f446728i).getValue());
        intent.putExtra("titile", B3().getResources().getString(R.string.ecg));
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("KEY_LUCKY_MONEY_CHAT_ROOM_MAX_COUNT", ((zd2.x0) business(zd2.x0.class)).M3() ? ((zd2.g2) business(zd2.g2.class)).f443789h.getInteger(0) : ((zd2.v0) business(zd2.v0.class)).S3.getInteger(0));
        intent.putStringArrayListExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME", new ArrayList<>(((zd2.v0) business(zd2.v0.class)).U3.f422782a));
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            mMActivityA3.startActivityForResult(intent, 1004);
        }
    }

    public final oh5.l T3(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (md2.k4.f304092a.M(getStore().getLiveRoomData())) {
            return new oh5.l(context.getString(R.string.due), Integer.valueOf(z16 ? R.raw.icon_finder_live_add_bg_music_filled : R.raw.icon_finder_live_add_bg_music));
        }
        return new oh5.l(context.getString(R.string.d5l), Integer.valueOf(R.raw.icon_song_filled));
    }

    public final View U3(py1 type) {
        int i16;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        int i17 = -1;
        ArrayList arrayList = this.f111017o;
        if (iOrdinal == 4) {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((e6) it.next()).f110625a == 7) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        } else if (iOrdinal == 15) {
            Iterator it5 = arrayList.iterator();
            i16 = 0;
            while (it5.hasNext()) {
                if (((e6) it5.next()).f110625a == 9) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        } else if (iOrdinal == 22) {
            Iterator it6 = arrayList.iterator();
            i16 = 0;
            while (it6.hasNext()) {
                if (((e6) it6.next()).f110625a == 8) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        } else if (iOrdinal == 59) {
            Iterator it7 = arrayList.iterator();
            int i18 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                if (((e6) it7.next()).f110625a == 4) {
                    i17 = i18;
                    break;
                }
                i18++;
            }
        } else if (iOrdinal == 60) {
            Iterator it8 = arrayList.iterator();
            i16 = 0;
            while (it8.hasNext()) {
                if (((e6) it8.next()).f110625a == 6) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        }
        Integer numValueOf = Integer.valueOf(i17);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : arrayList.size() - 1;
        RecyclerView recyclerView = this.f111016n;
        if (recyclerView != null) {
            return g4.x1.a(recyclerView, iIntValue);
        }
        return null;
    }

    public final void V3(hu1 hu1Var) {
        k52 k52Var;
        Object next;
        StringBuilder sb6 = new StringBuilder("loadOptions exptFilterEnable:");
        zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
        sb6.append(v0Var != null ? Boolean.valueOf(v0Var.D3) : null);
        sb6.append(", exptBeautyEnable:");
        zd2.v0 v0Var2 = (zd2.v0) business(zd2.v0.class);
        sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.C3) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", sb6.toString(), null);
        ArrayList arrayList = this.f111017o;
        arrayList.clear();
        if (hu1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f111015m, "[loadOptions] mode null, return", null);
            return;
        }
        for (int i16 = 0; i16 < 12; i16++) {
            if (i16 == 11 || arrayList.size() < 5) {
                switch (i16) {
                    case 0:
                        if (md2.k4.f304092a.n2(hu1Var)) {
                            arrayList.add(new e6(i16));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        boolean z16 = ((zd2.v0) business(zd2.v0.class)).N2;
                        if (!md2.k4.f304092a.T1(hu1Var) || !z16) {
                            break;
                        } else {
                            arrayList.add(new e6(i16));
                            break;
                        }
                        break;
                    case 2:
                        if (I3()) {
                            break;
                        } else if (md2.k4.f304092a.T1(hu1Var)) {
                            if (kotlin.jvm.internal.o.b(((zd2.v0) business(zd2.v0.class)).R5.getValue(), Boolean.TRUE)) {
                                arrayList.add(new e6(i16));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            tb2.e buContext = getStore().getLiveRoomData();
                            kotlin.jvm.internal.o.g(buContext, "buContext");
                            k52 k52Var2 = (k52) ((kotlinx.coroutines.flow.g3) ((zd2.z0) buContext.a(zd2.z0.class)).f444366m).getValue();
                            ik1 ik1Var = ((zd2.v0) buContext.a(zd2.v0.class)).U5;
                            LinkedList list = ik1Var != null ? ik1Var.getList(0) : null;
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (k52Var2 != null && ((k52) next).getInteger(0) == k52Var2.getInteger(0)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                k52Var = (k52) next;
                            } else {
                                k52Var = null;
                            }
                            if (k52Var != null) {
                                arrayList.add(new e6(i16));
                                break;
                            } else {
                                break;
                            }
                        }
                        break;
                    case 3:
                        md2.k4 k4Var = md2.k4.f304092a;
                        if (!k4Var.p2(hu1Var) && !k4Var.Y1(hu1Var)) {
                            arrayList.add(new e6(i16));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                    case 5:
                    default:
                        arrayList.add(new e6(i16));
                        break;
                    case 6:
                        md2.k4 k4Var2 = md2.k4.f304092a;
                        if (k4Var2.Y1(hu1Var) || (!k4Var2.M(getStore().getLiveRoomData()) && !k4Var2.N())) {
                            break;
                        } else {
                            arrayList.add(new e6(i16));
                            W3();
                            break;
                        }
                        break;
                    case 7:
                        md2.k4 k4Var3 = md2.k4.f304092a;
                        if ((!k4Var3.p2(hu1Var) && !k4Var3.Y1(hu1Var)) || !md2.j4.f304079a.D(getStore().getLiveRoomData())) {
                            break;
                        } else {
                            arrayList.add(new e6(i16));
                            break;
                        }
                    case 8:
                        md2.k4 k4Var4 = md2.k4.f304092a;
                        if (!k4Var4.p2(hu1Var) && !k4Var4.Y1(hu1Var)) {
                            break;
                        } else {
                            arrayList.add(new e6(i16));
                            break;
                        }
                        break;
                    case 9:
                        if (md2.k4.f304092a.Y1(hu1Var)) {
                            arrayList.add(new e6(i16));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        break;
                }
            }
        }
    }

    public final void W3() {
        MMActivity mMActivityA3;
        List list = ((zd2.v0) business(zd2.v0.class)).N3().f334752c;
        if (!(!list.isEmpty()) || (mMActivityA3 = A3()) == null) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e liveRoomData = getStore().getLiveRoomData();
        sf1 sf1Var = new sf1();
        sf1Var.set(1, new LinkedList(list));
        k4Var.L2(mMActivityA3, liveRoomData, sf1Var, null);
    }

    public final void X3() {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f111016n;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        s5 s5Var;
        s62 s62Var;
        LinkedList list;
        LinkedList list2;
        s62 s62Var2;
        LinkedList list3;
        LinkedList list4;
        boolean z16 = false;
        String tag = this.f111015m;
        int intExtra = -1;
        if (i17 == -1 && i16 == 1004) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            com.tencent.mm.sdk.platformtools.m2.j(tag, "onActivityResult REQUEST_CODE_SELECT_LUCKY_MONEY_ROOM chatroomList:" + stringArrayListExtra, null);
            ((zd2.v0) business(zd2.v0.class)).U3.f422782a.clear();
            ((zd2.v0) business(zd2.v0.class)).U3.f422782a.addAll(stringArrayListExtra);
            zd2.q6 q6Var = (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444372s).getValue();
            q6Var.getClass();
            if (q6Var.d() || q6Var.f444032e == 0) {
                q6Var.b();
            } else {
                for (String str : stringArrayListExtra) {
                    ArrayList arrayList = q6Var.f444034g;
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                    if (q6Var.f444040m == null) {
                        q6Var.j(new s62());
                    }
                    s62 s62Var3 = q6Var.f444040m;
                    if (((s62Var3 == null || (list4 = s62Var3.getList(0)) == null || list4.contains(str)) ? false : true) && (s62Var2 = q6Var.f444040m) != null && (list3 = s62Var2.getList(0)) != null) {
                        list3.add(str);
                    }
                    s62 s62Var4 = q6Var.f444040m;
                    if (((s62Var4 == null || (list2 = s62Var4.getList(2)) == null || list2.contains(str)) ? false : true) && (s62Var = q6Var.f444040m) != null && (list = s62Var.getList(2)) != null) {
                        list.add(str);
                    }
                }
            }
            if (A3() != null && (s5Var = (s5) controller(s5.class)) != null) {
                s5.Q3(s5Var, null, 1, null);
            }
        }
        kotlin.jvm.internal.o.g(tag, "tag");
        if (i17 == -1 && i16 == 1002) {
            if (intent != null && intent.hasExtra("KEY_PARAMS_LOTTERY_SOURCE")) {
                intExtra = intent.getIntExtra("KEY_PARAMS_LOTTERY_SOURCE", -1);
                com.tencent.mm.sdk.platformtools.m2.j(tag, "onActivityResult source:" + intExtra + '!', null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(tag, "onActivityResult but KEY_PARAMS_LOTTERY_SOURCE is null!", null);
            }
            if (intExtra == 1) {
                z16 = true;
            }
        }
        if (z16) {
            if (this.f111019q == null) {
                this.f111019q = new qe2.a2(B3(), getStore().getLiveRoomData(), 1);
            }
            zn znVar = (zn) controller(zn.class);
            if (znVar != null) {
                znVar.P3();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.e
    public void onNewIntent(Intent intent) throws JSONException {
        O3(intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        O3(null);
        ld2.u.p(this, null, null, new q4(this, null), 3, null);
        ld2.u.p(this, null, null, new s4(this, null), 3, null);
        ld2.u.p(this, null, null, new u4(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) throws JSONException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        xc2.e eVar = xc2.e.f422337a;
        eVar.e("startlive.bottom.videosetting", false);
        eVar.e("startlive.bottom.audiosetting", false);
        eVar.e("startlive.bottom.link", false);
        eVar.e("startlive.bottom.music", false);
        eVar.e("startlive.bottom.lottery", false);
        eVar.e("startlive.bottom.shopping", false);
        this.f111016n = null;
    }
}
