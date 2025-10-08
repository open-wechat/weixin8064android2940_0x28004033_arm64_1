package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupUpgradeGuideFlowStruct;
import com.tencent.mm.autogen.mmdata.rpt.GroupUpgradeResultStruct;
import com.tencent.mm.autogen.mmdata.rpt.GroupUpgradeSelectGroupStruct;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.c13;
import wq4.ig6;

/* loaded from: classes4.dex */
public class ManagerRoomByWeworkUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f60865J = 0;
    public LinearLayout A;
    public LinearLayout B;
    public RecyclerView C;
    public LinearLayout D;
    public ImageView E;
    public LinearLayoutManager F;
    public f4 G;

    /* renamed from: e, reason: collision with root package name */
    public String f60866e;

    /* renamed from: f, reason: collision with root package name */
    public int f60867f;

    /* renamed from: g, reason: collision with root package name */
    public String f60868g;

    /* renamed from: t, reason: collision with root package name */
    public Button f60878t;

    /* renamed from: u, reason: collision with root package name */
    public Button f60879u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f60880v;

    /* renamed from: w, reason: collision with root package name */
    public CdnImageView f60881w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f60882x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f60883y;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f60884z;

    /* renamed from: h, reason: collision with root package name */
    public final List f60869h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final List f60870i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final List f60871m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f60872n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f60873o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public int f60874p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f60875q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f60876r = 0;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f60877s = null;
    public int H = 0;
    public int I = 0;

    public static void K6(String str, int i16, int i17, int i18) {
        GroupUpgradeGuideFlowStruct groupUpgradeGuideFlowStruct = new GroupUpgradeGuideFlowStruct();
        groupUpgradeGuideFlowStruct.f55560d = groupUpgradeGuideFlowStruct.b("Roomid", str, true);
        groupUpgradeGuideFlowStruct.f55561e = i16;
        groupUpgradeGuideFlowStruct.f55562f = i17;
        groupUpgradeGuideFlowStruct.f55563g = i18;
        groupUpgradeGuideFlowStruct.k();
    }

    public static void L6(String str, CdnImageView cdnImageView) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || cdnImageView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "username or avatarIv null", null);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(cdnImageView, str);
        }
    }

    public static void O6(Context context, String str, TextView textView, TextView textView2, boolean z16) {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        CharSequence charSequenceIa = ((w90.e) xVar).Ia(context, nt0.x1.c(str), is4.a.h(context, R.dimen.f36708ia));
        if (z16) {
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            charSequenceIa = com.tencent.mm.pluginsdk.ui.span.a0.a(context, charSequenceIa, R.raw.open_im_title_logo);
        }
        textView.setText(charSequenceIa);
        int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).h1());
        if (iAa == 0) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        textView2.setText(context.getString(R.string.k4y, iAa + ""));
    }

    public void M6(int i16) {
        GroupUpgradeSelectGroupStruct groupUpgradeSelectGroupStruct = new GroupUpgradeSelectGroupStruct();
        groupUpgradeSelectGroupStruct.f55572d = this.H;
        groupUpgradeSelectGroupStruct.f55573e = this.I;
        f4 f4Var = this.G;
        groupUpgradeSelectGroupStruct.f55574f = f4Var == null ? 0L : f4Var.f61235m;
        groupUpgradeSelectGroupStruct.f55575g = f4Var != null ? f4Var.f61236n : 0L;
        groupUpgradeSelectGroupStruct.f55576h = i16;
        String str = this.f60868g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        groupUpgradeSelectGroupStruct.f55577i = groupUpgradeSelectGroupStruct.b("TicketId", str, true);
        groupUpgradeSelectGroupStruct.f55578j = this.f60876r;
        groupUpgradeSelectGroupStruct.k();
    }

    public final boolean N6() {
        List listE1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().e1(nt0.s1.q());
        HashSet hashSet = new HashSet(this.f60871m);
        Iterator it = ((ArrayList) listE1).iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void P6(com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f60877s;
        if (r3Var == null) {
            this.f60877s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46439vx), true, z16, new d4(this, n1Var));
        } else {
            if (r3Var.isShowing()) {
                return;
            }
            this.f60877s.show();
        }
    }

    public final void Q6() {
        if (this.f60867f != 3) {
            this.f60878t.setVisibility(0);
            this.f60879u.setVisibility(8);
            return;
        }
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wework_select_other_room_switch, 1) == 1) && N6() && ((ArrayList) this.f60869h).size() == 0 && ((ArrayList) this.f60871m).size() == 0) {
            this.f60878t.setVisibility(8);
            this.f60879u.setVisibility(0);
            return;
        }
        this.f60878t.setVisibility(0);
        this.f60879u.setVisibility(8);
        f4 f4Var = this.G;
        if (f4Var == null || f4Var.f61233h <= 0) {
            this.f60878t.setEnabled(false);
        } else {
            this.f60878t.setEnabled(true);
        }
    }

    public final boolean R6() {
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wework_select_other_room_switch, 1) == 1) || !N6()) {
            this.D.setVisibility(8);
            this.E.setVisibility(8);
            return false;
        }
        if (((ArrayList) this.f60869h).size() == 0 && ((ArrayList) this.f60871m).size() == 0) {
            this.D.setVisibility(8);
        } else {
            this.D.setVisibility(0);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44511si;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "requestCode=%d | resultCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1 && i16 == 0) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            ArrayList arrayList = (ArrayList) this.f60870i;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (com.tencent.mm.sdk.platformtools.x8.D0(((com.tencent.mm.storage.d3) it.next()).h1(), stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "onActivityResult contain", null);
                    return;
                }
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(stringExtra, true);
            arrayList.add(d3VarN);
            ((ArrayList) this.f60871m).add(stringExtra);
            this.f60872n.put(d3VarN.h1(), Boolean.TRUE);
            this.G.notifyDataSetChanged();
            R6();
            f4 f4Var = this.G;
            f4Var.f61236n++;
            f4Var.f61233h++;
            NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.root_view);
            View viewFindViewById = findViewById(R.id.cgc);
            View viewFindViewById2 = findViewById(R.id.f43659ot1);
            View viewFindViewById3 = findViewById(R.id.auq);
            if (nestedScrollView != null) {
                nestedScrollView.post(new com.tencent.mm.ui.tools.q6(viewFindViewById, viewFindViewById3, this, 48, viewFindViewById2, 0.0f, nestedScrollView, false));
            }
            Q6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        setMMTitle("");
        this.f60866e = getIntent().getStringExtra("RoomInfo_Id");
        this.f60867f = getIntent().getIntExtra("upgrade_openim_room_from_scene", 0);
        this.f60868g = getIntent().getStringExtra("ticket");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "mFromScene:%s", Integer.valueOf(this.f60867f));
        if (this.f60867f == 3) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f60868g)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "mTicket is null", null);
                finish();
                z16 = false;
            }
            z16 = true;
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f60866e)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "mRoomId is null", null);
                finish();
                z16 = false;
            }
            z16 = true;
        }
        if (z16) {
            rg0.j1.d().a(3553, this);
            rg0.j1.d().a(3927, this);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "doFetchCollectPubFill() roomId:%s", this.f60866e);
            km.r rVar = this.f60867f == 3 ? new km.r(this.f60868g, true) : new km.r(this.f60866e);
            rg0.j1.d().g(rVar);
            P6(rVar, this.f60867f != 3);
            setMMTitle("");
            hideActionbarLine();
            setActionbarColor(getResources().getColor(R.color.f35332c));
            setBackGroundColorResource(R.color.f35332c);
            setBackBtn(new z3(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(3553, this);
        rg0.j1.d().s(3927, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        int i17 = this.f60867f;
        if (i17 != 3) {
            K6(this.f60866e, i17, 0, 0);
        } else {
            M6(0);
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        List list;
        List list2;
        int i18;
        boolean z16;
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "onSceneEnd errType = %d, errCode = %d, errMsg = %s, scenetype:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        int i19 = 0;
        if (this.f60867f != 3 || (n1Var instanceof km.r)) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f60877s;
            if (r3Var2 != null && r3Var2.isShowing()) {
                this.f60877s.dismiss();
            }
        } else {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "NetSceneUpgradeAssociateChatRoom %s", ((km.d0) n1Var).f291359g);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "NetSceneUpgradeAssociateChatRoom Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
            int i26 = this.f60874p + 1;
            this.f60874p = i26;
            if (i26 == this.f60875q && (r3Var = this.f60877s) != null && r3Var.isShowing()) {
                this.f60877s.dismiss();
            }
        }
        List list3 = this.f60869h;
        HashMap map = this.f60873o;
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof km.r) {
                c13 c13Var = ((km.r) n1Var).f291423f;
                if (c13Var == null) {
                    c13Var = null;
                }
                if (c13Var == null) {
                    tw4.u7.makeText(getContext(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.k4u) : str, 0).show();
                    finish();
                    return;
                }
                super.initView();
                this.f60878t = (Button) findViewById(R.id.f43667ou4);
                this.f60879u = (Button) findViewById(R.id.mj6);
                this.f60880v = (TextView) findViewById(R.id.bhd);
                this.f60881w = (CdnImageView) findViewById(R.id.bgj);
                this.f60882x = (TextView) findViewById(R.id.f40312bh5);
                this.f60883y = (TextView) findViewById(R.id.f40568ci1);
                this.f60884z = (LinearLayout) findViewById(R.id.chj);
                this.A = (LinearLayout) findViewById(R.id.gu5);
                this.B = (LinearLayout) findViewById(R.id.bgr);
                this.C = (RecyclerView) findViewById(R.id.a5b);
                this.D = (LinearLayout) findViewById(R.id.mj8);
                this.E = (ImageView) findViewById(R.id.mj7);
                View viewFindViewById = findViewById(R.id.cgc);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f60878t.setOnClickListener(new a4(this));
                int i27 = this.f60867f;
                if (i27 == 1 || i27 == 2) {
                    this.B.setVisibility(0);
                    this.A.setVisibility(8);
                    L6(this.f60866e, this.f60881w);
                    String str2 = this.f60866e;
                    TextView textView = this.f60882x;
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                    String string = com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0()) ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(d3VarN.h1()) == 0 ? getString(R.string.f48303gt1) : getString(R.string.f47980fc0, getString(R.string.f48303gt1), Integer.valueOf(((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(d3VarN.h1()))) : getString(R.string.f47980fc0, d3VarN.k2(), Integer.valueOf(((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(d3VarN.h1())));
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    SpannableString spannableStringIa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(this, string, is4.a.h(this, R.dimen.f36385k));
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.a(this, spannableStringIa, R.raw.open_im_title_logo));
                } else if (i27 == 3) {
                    this.B.setVisibility(8);
                    this.A.setVisibility(0);
                    b4 b4Var = new b4(this);
                    this.D.setOnClickListener(b4Var);
                    this.f60879u.setOnClickListener(b4Var);
                    ArrayList arrayList2 = (ArrayList) nt0.b2.h();
                    if (arrayList2.size() == 0) {
                        i18 = 8;
                    } else {
                        Iterator it = arrayList2.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            list = this.f60871m;
                            list2 = this.f60870i;
                            if (!zHasNext) {
                                break;
                            }
                            com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) it.next();
                            if (nt0.b2.D(d3Var.h1())) {
                                com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(d3Var.h1());
                                if (e2VarG0 == null) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "initContactList %s member is null", d3Var.h1());
                                } else if (e2VarG0.field_memberCount < nt0.s1.q() && com.tencent.mm.sdk.platformtools.x8.D0(e2VarG0.field_roomowner, nt0.w1.s())) {
                                    ((ArrayList) list2).add(d3Var);
                                    ((ArrayList) list).add(d3Var.h1());
                                    ((ArrayList) list3).add(d3Var.h1());
                                }
                            }
                        }
                        ArrayList arrayList3 = (ArrayList) list2;
                        int size = arrayList3.size();
                        this.H = size;
                        if (size == 0) {
                            List<String> listC = es2.n.c();
                            HashSet hashSet = new HashSet(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().e1(nt0.s1.q()));
                            LinkedList linkedList = new LinkedList();
                            for (String str3 : listC) {
                                if (linkedList.size() >= 5) {
                                    break;
                                } else if (hashSet.contains(str3) && !nt0.b2.C(str3)) {
                                    linkedList.add(str3);
                                }
                            }
                            Iterator it5 = ((ArrayList) zu4.e.f447591a.f(linkedList)).iterator();
                            while (it5.hasNext()) {
                                com.tencent.mm.storage.d3 d3Var2 = (com.tencent.mm.storage.d3) it5.next();
                                arrayList3.add(d3Var2);
                                ((ArrayList) list).add(d3Var2.h1());
                                ((ArrayList) list3).add(d3Var2.h1());
                            }
                            this.H = arrayList3.size();
                        }
                        this.f60876r = ((ArrayList) ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().e1(nt0.s1.q())).size() - this.H;
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                        this.F = linearLayoutManager;
                        linearLayoutManager.Q(1);
                        this.C.setLayoutManager(this.F);
                        this.C.N(new g4(getContext(), 0.5f, 96.0f));
                        i18 = 8;
                        f4 f4Var = new f4(getContext(), list2, this.f60872n, list3, new c4(this));
                        this.G = f4Var;
                        this.C.setAdapter(f4Var);
                        this.C.setNestedScrollingEnabled(false);
                        this.G.notifyDataSetChanged();
                        if (((ArrayList) list2).size() != 0) {
                            z16 = true;
                        }
                        if (!z16 && !R6()) {
                            View viewFindViewById2 = findViewById(R.id.f40818dg2);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(viewFindViewById2, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById3 = findViewById(R.id.f43667ou4);
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(Integer.valueOf(i18));
                            Collections.reverse(arrayList5);
                            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(viewFindViewById3, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            this.A.setVisibility(i18);
                        }
                    }
                    z16 = false;
                    if (!z16) {
                        View viewFindViewById22 = findViewById(R.id.f40818dg2);
                        ArrayList arrayList42 = new ArrayList();
                        arrayList42.add(0);
                        Collections.reverse(arrayList42);
                        ie0.a.d(viewFindViewById22, arrayList42.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById22.setVisibility(((Integer) arrayList42.get(0)).intValue());
                        ie0.a.f(viewFindViewById22, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View viewFindViewById32 = findViewById(R.id.f43667ou4);
                        ArrayList arrayList52 = new ArrayList();
                        arrayList52.add(Integer.valueOf(i18));
                        Collections.reverse(arrayList52);
                        ie0.a.d(viewFindViewById32, arrayList52.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById32.setVisibility(((Integer) arrayList52.get(0)).intValue());
                        ie0.a.f(viewFindViewById32, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "initView", "(Lcom/tencent/mm/protocal/protobuf/GetAssociateChatRoomManageInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.A.setVisibility(i18);
                    }
                }
                Q6();
                this.f60880v.setText(c13Var.f396074g);
                TextView textView2 = this.f60883y;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String str4 = c13Var.f396071d;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                textView2.setText(((w90.e) xVar2).Na(context, str4 == null ? "" : str4, (int) this.f60883y.getTextSize(), 1, null));
                LinkedList linkedList2 = c13Var.f396072e;
                if (linkedList2 != null && linkedList2.size() > 0) {
                    this.f60884z.removeAllViews();
                    LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
                    Iterator it6 = linkedList2.iterator();
                    int i28 = 0;
                    while (it6.hasNext()) {
                        String str5 = (String) it6.next();
                        View viewInflate = layoutInflater.inflate(R.layout.f44513sk, (ViewGroup) this.f60884z, false);
                        i28++;
                        ((TextView) viewInflate.findViewById(R.id.klr)).setText(i28 + ".");
                        ((TextView) viewInflate.findViewById(R.id.cut)).setText(str5);
                        this.f60884z.addView(viewInflate);
                    }
                }
                NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.root_view);
                View viewFindViewById4 = findViewById(R.id.cgc);
                View viewFindViewById5 = findViewById(R.id.f43659ot1);
                View viewFindViewById6 = findViewById(R.id.auq);
                if (nestedScrollView == null) {
                    return;
                }
                nestedScrollView.post(new com.tencent.mm.ui.tools.q6(viewFindViewById4, viewFindViewById6, this, 48, viewFindViewById5, 0.0f, nestedScrollView, false));
                return;
            }
            if (n1Var instanceof km.d0) {
                km.d0 d0Var = (km.d0) n1Var;
                ig6 ig6Var = d0Var.f291358f;
                if (ig6Var == null) {
                    ig6Var = null;
                }
                int i29 = this.f60867f;
                if (i29 != 3) {
                    if (ig6Var == null) {
                        tw4.u7.makeText(getContext(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.k4u) : str, 0).show();
                        K6(this.f60866e, this.f60867f, 2, 4);
                        finish();
                        return;
                    }
                    K6(this.f60866e, i29, 1, 0);
                    Intent intent = new Intent();
                    intent.setClass(this, WeworkRoomUpgradeResultUI.class);
                    intent.putExtra("RoomInfo_Id", this.f60866e);
                    String str6 = ig6Var.f401576d;
                    if (str6 == null) {
                        str6 = "";
                    }
                    intent.putExtra("popup_wording", str6);
                    intent.putExtra("upgrade_openim_room_from_scene", this.f60867f);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(intent);
                    Collections.reverse(arrayList6);
                    ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList6.get(0));
                    ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    finish();
                    super.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
                    return;
                }
                String str7 = d0Var.f291359g;
                if (ig6Var != null) {
                    map.put(str7, Boolean.TRUE);
                } else {
                    map.put(str7, Boolean.FALSE);
                }
            }
        } else if (n1Var instanceof km.r) {
            tw4.u7.makeText(getContext(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.k4u) : str, 0).show();
            finish();
            return;
        } else if (n1Var instanceof km.d0) {
            int i36 = this.f60867f;
            if (i36 != 3) {
                K6(this.f60866e, i36, 2, 4);
                tw4.u7.makeText(getContext(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.k4u) : str, 0).show();
                return;
            }
            map.put(((km.d0) n1Var).f291359g, Boolean.FALSE);
        }
        if (this.f60867f == 3 && (n1Var instanceof km.d0) && this.f60874p == this.f60875q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "NetSceneUpgradeAssociateChatRoom finish", null);
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    arrayList7.add((String) entry.getKey());
                } else {
                    arrayList8.add((String) entry.getKey());
                }
            }
            Intent intent2 = new Intent();
            intent2.setClass(this, WeworkRoomUpgradeResultUI.class);
            intent2.putExtra("upgrade_openim_room_from_scene", this.f60867f);
            intent2.putExtra("wework_upgrade_success_list", arrayList7);
            intent2.putExtra("wework_upgrade_fail_list", arrayList8);
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(intent2);
            Collections.reverse(arrayList9);
            ie0.a.d(this, arrayList9.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList9.get(0));
            ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            super.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
            StringBuilder sb6 = new StringBuilder();
            Iterator it7 = arrayList7.iterator();
            int i37 = 0;
            while (it7.hasNext()) {
                String str8 = (String) it7.next();
                if (((ArrayList) list3).contains(str8)) {
                    i19++;
                } else {
                    i37++;
                }
                sb6.append(str8);
                sb6.append("|");
            }
            if (sb6.length() - 1 >= 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            GroupUpgradeResultStruct groupUpgradeResultStruct = new GroupUpgradeResultStruct();
            groupUpgradeResultStruct.f55566d = i19;
            f4 f4Var2 = this.G;
            groupUpgradeResultStruct.f55567e = f4Var2 == null ? 0L : f4Var2.f61235m - i19;
            groupUpgradeResultStruct.f55568f = i37;
            groupUpgradeResultStruct.f55569g = f4Var2 != null ? f4Var2.f61236n - i37 : 0L;
            groupUpgradeResultStruct.f55570h = groupUpgradeResultStruct.b("sucRoomList", sb6.toString(), true);
            String str9 = this.f60868g;
            if (str9 == null) {
                str9 = "";
            }
            groupUpgradeResultStruct.f55571i = groupUpgradeResultStruct.b("ticketId", str9, true);
            groupUpgradeResultStruct.k();
        }
    }
}
