package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.zm3;

/* loaded from: classes7.dex */
public class DelChatroomMemberUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public ListView f60801e;

    /* renamed from: f */
    public w1 f60802f;

    /* renamed from: g */
    public String f60803g;

    /* renamed from: m */
    public com.tencent.mm.storage.e2 f60806m;

    /* renamed from: n */
    public int f60807n;

    /* renamed from: o */
    public int f60808o;

    /* renamed from: p */
    public int f60809p;

    /* renamed from: t */
    public com.tencent.mm.storage.i8 f60813t;

    /* renamed from: h */
    public final LinkedList f60804h = new LinkedList();

    /* renamed from: i */
    public List f60805i = new ArrayList();

    /* renamed from: q */
    public boolean f60810q = false;

    /* renamed from: r */
    public com.tencent.mm.roomsdk.model.factory.a f60811r = null;

    /* renamed from: s */
    public ProgressDialog f60812s = null;

    public static com.tencent.mm.roomsdk.model.factory.a K6(DelChatroomMemberUI delChatroomMemberUI, String str, boolean z16) {
        delChatroomMemberUI.getClass();
        if (str == null || str.equals("")) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        com.tencent.mm.roomsdk.model.factory.a aVarB = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(delChatroomMemberUI.f60803g).b(delChatroomMemberUI.f60803g, linkedList, delChatroomMemberUI.f60807n);
        aVarB.f181769b = new l1(delChatroomMemberUI, str, z16, linkedList);
        aVarB.f181770c = new o1(delChatroomMemberUI, str);
        if (z16) {
            aVarB.b();
            return aVarB;
        }
        aVarB.c(delChatroomMemberUI, delChatroomMemberUI.getString(R.string.yv), delChatroomMemberUI.getString(R.string.i4_), true, true, new p1(delChatroomMemberUI, aVarB));
        return aVarB;
    }

    public static void L6(DelChatroomMemberUI delChatroomMemberUI, com.tencent.mm.storage.i8 i8Var, int i16, List list, int i17, int i18, int i19, String str) {
        delChatroomMemberUI.getClass();
        r53.t3 t3Var = (r53.t3) bv4.n0.c(r53.t3.class);
        String str2 = delChatroomMemberUI.f60803g;
        int size = list != null ? list.size() : 0;
        long jE1 = com.tencent.mm.sdk.platformtools.x8.E1(i8Var != null ? i8Var.b2() : "");
        ((ap3.e) t3Var).getClass();
        cp3.h.a(str2, size, i17, i16, i18, i19, jE1, str);
    }

    public static s80.f M6(String str, com.tencent.mm.storage.i8 i8Var, int i16, String str2, ns4.f fVar) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DelChatroomMemberUI", "revokeRecord msgInfo is null", null);
            return null;
        }
        zm3 zm3Var = new zm3();
        zm3Var.f416197d = i8Var.P0();
        zm3Var.f416198e = Long.parseLong(i8Var.b2());
        zm3Var.f416199f = str;
        zm3Var.f416200g = i16;
        if (i16 == 2) {
            zm3Var.f416201h = str2;
        }
        zm3Var.f416202i = nt0.v1.a(nt0.w1.s(), i8Var.getCreateTime());
        ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.h hVar = new com.tencent.mm.roomsdk.model.factory.h(true);
        s53.h0 h0Var = new s53.h0(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, zm3Var);
        LinkedList linkedList = new LinkedList();
        linkedList.add(h0Var);
        hVar.f181784f = new lv0.k(linkedList);
        hVar.f181771d = fVar;
        hVar.b();
        return hVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.se;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i4q);
        this.f60801e = (ListView) findViewById(R.id.jg1);
        w1 w1Var = new w1(this);
        this.f60802f = w1Var;
        LinkedList<String> linkedList = this.f60804h;
        if (linkedList != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DelChatroomMemberAdapter", "initData members.size %d", Integer.valueOf(linkedList.size()));
            LinkedList linkedList2 = (LinkedList) w1Var.f61592d;
            linkedList2.clear();
            for (String str : linkedList) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1()) && d3VarN.h1().equals(str)) {
                    linkedList2.add(d3VarN);
                }
            }
        }
        this.f60801e.setAdapter((ListAdapter) this.f60802f);
        setBackBtn(new j1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f60803g = getIntent().getStringExtra("RoomInfo_Id");
        this.f60807n = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f60808o = getIntent().getIntExtra("local_scene", 0);
        this.f60809p = getIntent().getIntExtra("select_record_report_opt", 0);
        this.f60810q = getIntent().getBooleanExtra("revoke_record", false);
        if (this.f60808o == 1) {
            this.f60813t = sn0.g0.ch(this.f60803g, getIntent().getLongExtra("msg_id", -1L));
        }
        String stringExtra = getIntent().getStringExtra("members");
        this.f60805i = com.tencent.mm.sdk.platformtools.x8.O1(getIntent().getStringExtra("origin_members"), ",");
        for (String str : stringExtra.split(",")) {
            this.f60804h.add(str);
        }
        this.f60806m = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60803g);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DelChatroomMemberUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
    }
}
