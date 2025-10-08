package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import r53.i3;
import rg0.a2;
import vr.v1;
import wq4.pv3;
import wq4.uv3;
import wq4.vv3;

@a2
/* loaded from: classes9.dex */
public class NearbyFriendsUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int E = 0;
    public boolean B;

    /* renamed from: f */
    public q0 f143262f;

    /* renamed from: g */
    public ListView f143263g;

    /* renamed from: h */
    public sb3.f f143264h;

    /* renamed from: i */
    public sb3.f f143265i;

    /* renamed from: m */
    public sb3.g f143266m;

    /* renamed from: r */
    public ViewGroup f143271r;

    /* renamed from: s */
    public View f143272s;

    /* renamed from: u */
    public int f143274u;

    /* renamed from: w */
    public ru0.e f143276w;

    /* renamed from: z */
    public m0 f143279z;

    /* renamed from: e */
    public r3 f143261e = null;

    /* renamed from: n */
    public List f143267n = new LinkedList();

    /* renamed from: o */
    public final Map f143268o = new HashMap();

    /* renamed from: p */
    public boolean f143269p = false;

    /* renamed from: q */
    public int f143270q = 1;

    /* renamed from: t */
    public boolean f143273t = false;

    /* renamed from: v */
    public boolean f143275v = false;

    /* renamed from: x */
    public boolean f143277x = false;

    /* renamed from: y */
    public View f143278y = null;
    public final IListener A = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
    public boolean C = false;
    public final ru0.c D = new f0(this);

    /* renamed from: com.tencent.mm.plugin.nearby.ui.NearbyFriendsUI$1 */
    public class AnonymousClass1 extends IListener<LbsSayHiEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((LbsSayHiEvent) iEvent) == null) {
                return false;
            }
            x3.h(new s(this));
            return false;
        }
    }

    public static void K6(NearbyFriendsUI nearbyFriendsUI, ImageView imageView, String str) {
        nearbyFriendsUI.getClass();
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.NearbyFriend", "setImgBmp url is empty", null);
            return;
        }
        imageView.setImageBitmap(null);
        wu0.f fVar = new wu0.f();
        fVar.f417286g = py2.a.a();
        fVar.f417281b = true;
        fVar.f417298s = true;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    public final void L6() {
        this.f143277x = false;
        this.f143261e = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.h69), true, true, new d0(this));
        this.C = false;
        ru0.e eVar = this.f143276w;
        if (eVar != null) {
            ((ru0.p) eVar).j(this.D, true, false, false);
            com.tencent.mm.plugin.report.service.c1.e(22, 10);
        }
    }

    public final void M6() {
        int i16;
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i18 >= ((LinkedList) this.f143267n).size()) {
                break;
            }
            if (!(((pv3) ((LinkedList) this.f143267n).get(i18)).f407694m == 10000)) {
                linkedList.add((pv3) ((LinkedList) this.f143267n).get(i18));
            }
            i18++;
        }
        ((LinkedList) this.f143267n).clear();
        this.f143267n = linkedList;
        m2.j("MicroMsg.NearbyFriend", "insertPoiItemList()", null);
        boolean z16 = !this.f143267n.isEmpty();
        HashMap map = (HashMap) this.f143268o;
        for (String str : map.keySet()) {
            if (z16) {
                l0 l0Var = (l0) map.get(str);
                if (!l0Var.f143348m && ((i16 = l0Var.f143338c) < 1 || l0Var.f143345j < i16)) {
                    if (l0Var.f143346k < l0Var.f143339d) {
                        List list = this.f143267n;
                        int i19 = l0Var.f143337b;
                        int size = (i19 < 0 || i19 > ((LinkedList) list).size()) ? ((LinkedList) this.f143267n).size() : l0Var.f143337b + i17;
                        String str2 = l0Var.f143336a;
                        String str3 = l0Var.f143342g;
                        String str4 = l0Var.f143340e;
                        String str5 = l0Var.f143341f;
                        String str6 = l0Var.f143344i;
                        sb3.c cVar = new sb3.c();
                        cVar.f407694m = 10000;
                        cVar.f407688d = str2;
                        cVar.f407707z = str3;
                        cVar.f407693i = str5;
                        cVar.f407689e = str4;
                        cVar.f407690f = str6;
                        ((LinkedList) list).add(size, cVar);
                        i17++;
                    }
                }
            }
        }
    }

    public final void N6() {
        if (oo4.a.c()) {
            View view = this.f143278y;
            View view2 = null;
            if (view != null) {
                this.f143263g.removeHeaderView(view);
                this.f143278y = null;
            }
            View viewInflate = View.inflate(this, R.layout.c6_, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.m9z);
            rg0.j1.b().c();
            int iE1 = ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).e1();
            if (iE1 == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "getSayhiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewInflate, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "getSayhiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "getSayhiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewInflate, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "getSayhiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(getResources().getQuantityString(R.plurals.a1, iE1, Integer.valueOf(iE1)));
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jd0);
                w7 w7VarD1 = ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).d1();
                if (w7VarD1 != null) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, w7VarD1.field_sayhiuser);
                }
                viewInflate.setOnClickListener(new g0(this));
                view2 = viewInflate;
            }
            this.f143278y = view2;
            if (view2 != null) {
                this.f143263g.addHeaderView(view2);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c66;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f143263g = (ListView) findViewById(R.id.k5q);
        this.f143262f = new q0(this, this);
        ListView listView = this.f143263g;
        if (this.f143271r == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.f143271r = linearLayout;
            linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            ((LinearLayout) this.f143271r).setGravity(17);
        }
        this.f143273t = true;
        listView.addHeaderView(this.f143271r);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("LBSShowBindPhone");
        if (strD != null && strD.length() > 0) {
            try {
                this.f143274u = Integer.valueOf(strD).intValue();
            } catch (Exception unused) {
                this.f143274u = 0;
            }
        }
        String str = (String) rg0.j1.u().d().l(6, null);
        if (str != null && str.length() > 0) {
            this.f143274u = 0;
        }
        if (this.f143274u > 0) {
            this.f143263g.addHeaderView(new BindMobileOrQQHeaderView(this));
        }
        this.f143263g.setAdapter((ListAdapter) this.f143262f);
        this.f143263g.setOnItemClickListener(new h0(this));
        this.f143263g.setOnTouchListener(new i0(this));
        setBackBtn(new j0(this));
        setToTop(new k0(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new w(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 2009 && i17 == -1) {
                finish();
                return;
            }
            return;
        }
        if (i17 == -1) {
            this.f143269p = false;
            L6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int iO;
        Map map;
        com.tencent.mm.plugin.report.service.f0.a(11);
        super.onCreate(bundle);
        setMMTitle(R.string.h6j);
        rg0.j1.d().a(148, this);
        rg0.j1.d().a(376, this);
        rg0.j1.d().a(1087, this);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f143276w = ru0.p.d();
        initView();
        getResources().getString(R.string.h6b);
        getResources().getString(R.string.h6a);
        getResources().getString(R.string.h6_);
        getResources().getString(R.string.i8h);
        int iJ1 = x8.j1((Integer) rg0.j1.u().d().l(16386, null), 1);
        this.f143270q = iJ1;
        if (iJ1 == 3) {
            setTitleLogo(0, R.raw.ic_sex_male);
        } else if (iJ1 == 4) {
            setTitleLogo(0, R.raw.ic_sex_female);
        } else {
            setTitleLogo(0, 0);
            this.f143270q = 1;
        }
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.LOCAION;
        yt4.g0 g0Var = yt4.g0.f439609t;
        if (((yt4.e1) n0Var).sa(h0Var, g0Var)) {
            L6();
        } else {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(h0Var, g0Var, new c0(this));
        }
        if (k2.l()) {
            Map mapC = da.c(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_nearby_ad, "", true), "lbsads", null);
            if (mapC != null && (iO = x8.O((String) mapC.get(".lbsads.$count"), 0)) > 0) {
                int i16 = 0;
                while (true) {
                    map = this.f143268o;
                    if (i16 >= iO) {
                        break;
                    }
                    StringBuilder sb6 = new StringBuilder(".lbsads.lbsad");
                    sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                    String string = sb6.toString();
                    l0 l0Var = new l0(null);
                    l0Var.f143336a = (String) mapC.get(string + ".$id");
                    l0Var.f143337b = x8.O((String) mapC.get(string + ".$pos"), 0);
                    l0Var.f143338c = x8.O((String) mapC.get(string + ".$close_times"), 0);
                    l0Var.f143339d = x8.O((String) mapC.get(string + ".$show_times"), Integer.MAX_VALUE);
                    l0Var.f143340e = (String) mapC.get(string + ".name");
                    l0Var.f143341f = (String) mapC.get(string + ".desc");
                    l0Var.f143342g = (String) mapC.get(string + ".icon");
                    l0Var.f143343h = x8.O((String) mapC.get(string + ".jump.$type"), 0);
                    l0Var.f143344i = (String) mapC.get(string + ".jump");
                    ((HashMap) map).put(l0Var.f143336a, l0Var);
                    i16++;
                }
                Object objM = rg0.j1.u().d().m(y2.USERINFO_NEAR_BY_AD_STRING_SYNC, null);
                for (String str : (objM != null ? (String) objM : "").split("\\|")) {
                    String[] strArrSplit = str.split(":");
                    if (strArrSplit.length == 3) {
                        l0 l0Var2 = (l0) ((HashMap) map).get(strArrSplit[0]);
                        if (l0Var2 != null) {
                            l0Var2.f143345j = x8.O(strArrSplit[1], 0);
                            l0Var2.f143346k = x8.O(strArrSplit[2], 0);
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rw4.g gVar;
        com.tencent.mm.plugin.report.service.f0.e(11);
        rg0.j1.d().s(148, this);
        rg0.j1.d().s(376, this);
        rg0.j1.d().s(1087, this);
        r3 r3Var = this.f143261e;
        if (r3Var != null && r3Var.isShowing()) {
            this.f143261e.dismiss();
        }
        ru0.e eVar = this.f143276w;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.D);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().a();
        q0 q0Var = this.f143262f;
        if (q0Var != null && (gVar = q0Var.f143373e) != null) {
            gVar.a();
            q0Var.f143373e = null;
        }
        if (((LinkedList) this.f143267n).size() > 0) {
            String string = "";
            for (l0 l0Var : ((HashMap) this.f143268o).values()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append("|");
                sb6.append(l0Var.f143336a);
                sb6.append(":");
                sb6.append(l0Var.f143345j);
                sb6.append(":");
                int i16 = l0Var.f143346k + 1;
                l0Var.f143346k = i16;
                sb6.append(i16);
                string = sb6.toString();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17431, l0Var.f143336a, Integer.valueOf(l0Var.f143347l + 1));
            }
            rg0.j1.u().d().x(y2.USERINFO_NEAR_BY_AD_STRING_SYNC, string);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ru0.e eVar = this.f143276w;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.D);
        }
        this.A.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        N6();
        this.f143262f.notifyDataSetChanged();
        rg0.j1.b().c();
        if (((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).e1() == 0) {
            this.f143263g.removeHeaderView(null);
        }
        this.A.alive();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        String str3;
        r3 r3Var = this.f143261e;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f143261e = null;
        }
        if (n1Var.getType() != 148) {
            if (n1Var.getType() == 376) {
                sb3.g gVar = (sb3.g) n1Var;
                if (((vv3) gVar.f354629e.f66620a.f66594a).f412900d != 1) {
                    return;
                }
                r3 r3Var2 = this.f143261e;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                    this.f143261e = null;
                }
                if (i16 != 0 || i17 != 0 || (str2 = gVar.f354630f) == null) {
                    tw4.e1.m(getContext(), R.string.h6k, R.string.yv, new b0(this));
                    return;
                }
                String str4 = gVar.f354631g;
                d3 d3Var = new d3();
                d3Var.U1(str4);
                d3Var.c2(str2);
                o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
                if (!o3VarFa.j0(d3Var.h1())) {
                    o3VarFa.h0(d3Var);
                }
                rg0.j1.u().d().w(143873, str2);
                rg0.j1.u().d().w(143874, Long.valueOf(x8.i1()));
                Intent intent = new Intent();
                intent.putExtra("Chat_User", str2);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.getClass();
                m2.j("MicroMsg.WorkerUICallbackImpl with result", "startChattingUI %s", c4.b(true));
                intent.setClass(this, ChattingUI.class);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(1);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(this, arrayList.toArray(), "com/tencent/mm/app/WorkerUICallbackImpl", "startChattingUIForResult", "(Landroid/content/Intent;ILandroid/content/Context;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            }
            return;
        }
        r3 r3Var3 = this.f143261e;
        if (r3Var3 != null) {
            r3Var3.dismiss();
            this.f143261e = null;
        }
        sb3.f fVar = (sb3.f) n1Var;
        int iL = fVar.L();
        if (this.f143264h == null && (iL == 1 || iL == 3 || iL == 4)) {
            return;
        }
        if ((iL == 1 || iL == 3 || iL == 4) && this.f143269p) {
            return;
        }
        if (this.f143265i == null && iL == 2) {
            return;
        }
        m2.j("MicroMsg.NearbyFriend", "onSceneEnd: errType=%d, errCode=%d, errMsg=%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var.getType() != 148) {
            return;
        }
        if (i16 != 0 || i17 != 0) {
            if (iL == 1 || iL == 3 || iL == 4) {
                TextView textView = (TextView) findViewById(R.id.k5s);
                textView.setVisibility(0);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.e(this);
                tl.a aVarB = (str == null || str.length() <= 0) ? null : tl.a.b(str);
                if (aVarB != null && (str3 = aVarB.f365352b) != null && str3.length() > 0) {
                    textView.setText(aVarB.f365352b);
                } else if (i17 == -2001) {
                    textView.setText(getString(R.string.h60));
                } else {
                    textView.setText(getString(R.string.h63));
                }
                this.f143263g.setVisibility(8);
                this.f143264h = null;
            }
            if (fVar.L() == 2) {
                co.a.makeText(this, R.string.h5x, 1).show();
                this.f143265i = null;
                return;
            }
            return;
        }
        if (iL == 1 || iL == 3 || iL == 4) {
            List listK = fVar.K();
            this.f143267n = listK;
            if (listK == null || ((LinkedList) listK).size() == 0) {
                View viewFindViewById = findViewById(R.id.k5s);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f143263g.setVisibility(8);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.e(this);
                com.tencent.mm.plugin.report.service.f0.e(11);
            } else {
                LinkedList linkedList = new LinkedList();
                int i18 = 0;
                for (pv3 pv3Var : this.f143267n) {
                    if (((u1) ((i3) rg0.j1.s(i3.class))).fa().h(pv3Var.f407688d)) {
                        linkedList.add(i18, pv3Var);
                        i18++;
                    } else if (!x8.K0(pv3Var.f407688d) && !x8.K0(pv3Var.f407693i)) {
                        linkedList.add(pv3Var);
                    }
                }
                ((LinkedList) this.f143267n).clear();
                this.f143267n = linkedList;
                if (linkedList.size() == 0) {
                    View viewFindViewById2 = findViewById(R.id.k5s);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f143263g.setVisibility(8);
                } else {
                    View viewFindViewById3 = findViewById(R.id.k5s);
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    M6();
                    this.f143262f.notifyDataSetChanged();
                    if (this.f143262f.getCount() > 0) {
                        this.f143263g.setSelection(0);
                    }
                    this.f143263g.post(new z(this));
                }
            }
            int i19 = this.f143270q;
            if (i19 == 3) {
                setTitleLogo(0, R.raw.ic_sex_male);
            } else if (i19 == 4) {
                setTitleLogo(0, R.raw.ic_sex_female);
            } else {
                setTitleLogo(0, 0);
                this.f143270q = 1;
            }
            this.f143269p = true;
            this.f143264h = null;
        }
        if (fVar.L() == 2) {
            tw4.e1.s(getContext(), getString(R.string.h5y), "", new a0(this));
            this.f143265i = null;
        }
        com.tencent.mm.modelbase.o oVar = fVar.f354627e;
        if (((uv3) oVar.f66621b.f66604a).f412008h == 1) {
            String string = getString(R.string.h6m);
            int i26 = ((uv3) oVar.f66621b.f66604a).f412009i;
            if (this.f143271r != null) {
                View view = this.f143272s;
                if (view == null) {
                    View viewInflate = View.inflate(this, R.layout.c6a, null);
                    this.f143272s = viewInflate;
                    this.f143271r.addView(viewInflate);
                    this.f143272s.setOnClickListener(new x(this));
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "showLbsroomEntry", "(Ljava/lang/String;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "showLbsroomEntry", "(Ljava/lang/String;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ((TextView) this.f143272s.findViewById(R.id.k5y)).setText(string);
                if (i26 != 0) {
                    ((TextView) this.f143272s.findViewById(R.id.k5x)).setText(String.format(getResources().getQuantityString(R.plurals.w, i26, Integer.valueOf(i26)), new Object[0]));
                }
            }
        } else {
            View view2 = this.f143272s;
            if (view2 != null && this.f143271r != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "hideLbsroomEntryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI", "hideLbsroomEntryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.f143275v = true;
    }
}
