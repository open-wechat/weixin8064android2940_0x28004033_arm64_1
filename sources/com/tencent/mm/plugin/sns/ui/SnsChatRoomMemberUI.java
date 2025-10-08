package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.WindowManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class SnsChatRoomMemberUI extends MMActivity {

    /* renamed from: t */
    public static final /* synthetic */ int f157094t = 0;

    /* renamed from: g */
    public com.tencent.mm.storage.e2 f157097g;

    /* renamed from: h */
    public String f157098h;

    /* renamed from: i */
    public String f157099i;

    /* renamed from: m */
    public String f157100m;

    /* renamed from: n */
    public String f157101n;

    /* renamed from: o */
    public boolean f157102o;

    /* renamed from: q */
    public r53.i3 f157104q;

    /* renamed from: s */
    public int f157106s;

    /* renamed from: e */
    public GridView f157095e = null;

    /* renamed from: f */
    public ff f157096f = null;

    /* renamed from: p */
    public final List f157103p = new ArrayList();

    /* renamed from: r */
    public boolean f157105r = false;

    public static String K6(SnsChatRoomMemberUI snsChatRoomMemberUI, com.tencent.mm.storage.e2 e2Var, String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        snsChatRoomMemberUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getDisplayNameInRoom", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        if (e2Var == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayNameInRoom", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            str2 = "";
        } else {
            String strI0 = e2Var.I0(str);
            SnsMethodCalculate.markEndTimeMs("getDisplayNameInRoom", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            str2 = strI0;
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        return str2;
    }

    public final int L6(Context context) {
        SnsMethodCalculate.markStartTimeMs("getWrapColNum", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getWrapColNum", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            return 0;
        }
        int width = (int) ((((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() - (context.getResources().getDimension(R.dimen.hp) * 1.0f)) / ((int) ((context.getResources().getDimension(R.dimen.hx) * 2.0f) + context.getResources().getDimension(R.dimen.i3))));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsChatRoomMemberUI", "[getWrapColNum] :%s", Integer.valueOf(width));
        SnsMethodCalculate.markEndTimeMs("getWrapColNum", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        return width;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        return R.layout.cqx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        super.onConfigurationChanged(configuration);
        this.f157095e.setNumColumns(L6(this));
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        super.onCreate(bundle);
        this.f157104q = (r53.i3) rg0.j1.s(r53.i3.class);
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        this.f157098h = getIntent().getStringExtra("RoomInfo_Id");
        this.f157101n = getIntent().getStringExtra("room_name");
        this.f157099i = getIntent().getStringExtra("Add_address_titile");
        int i16 = 0;
        getIntent().getIntExtra("room_member_count", 0);
        this.f157106s = getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
        this.f157105r = getIntent().getBooleanExtra("filter_open_im", false);
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f157098h);
        this.f157097g = e2VarG0;
        if (e2VarG0 != null) {
            this.f157100m = e2VarG0.field_roomowner;
            this.f157102o = nt0.w1.s().equals(this.f157100m);
        }
        GridView gridView = (GridView) findViewById(R.id.n72);
        this.f157095e = gridView;
        gridView.setNumColumns(L6(this));
        this.f157095e.setColumnWidth(getResources().getDimensionPixelSize(R.dimen.hp));
        ff ffVar = new ff(this, this, this.f157097g, this.f157098h, null, this.f157100m);
        this.f157096f = ffVar;
        this.f157095e.setAdapter((ListAdapter) ffVar);
        ff ffVar2 = this.f157096f;
        af afVar = new af(this);
        ffVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("setMemberItemClickListener", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        ffVar2.f158569f = afVar;
        SnsMethodCalculate.markEndTimeMs("setMemberItemClickListener", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = this.f157098h;
        ((hw.a) iVar).getClass();
        List listM = nt0.s1.m(str);
        SnsMethodCalculate.markStartTimeMs("setMemberOrderList", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        List list = this.f157103p;
        if (listM == null) {
            SnsMethodCalculate.markEndTimeMs("setMemberOrderList", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        } else {
            ArrayList arrayList = (ArrayList) list;
            arrayList.clear();
            while (true) {
                LinkedList linkedList = (LinkedList) listM;
                if (i16 >= linkedList.size()) {
                    break;
                }
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) this.f157104q).fa().n((String) linkedList.get(i16), true);
                String strH1 = d3VarN.h1();
                if ((!this.f157105r || TextUtils.isEmpty(strH1) || !strH1.contains("@openim")) && d3VarN.u2() && !nt0.w1.K(d3VarN.h1())) {
                    if (this.f157097g.R0(d3VarN.h1())) {
                        arrayList.add(new df(1, d3VarN, 3));
                    } else if (this.f157097g.O0(d3VarN.h1())) {
                        arrayList.add(new df(1, d3VarN, 2));
                    } else {
                        arrayList.add(new df(1, d3VarN, 1));
                    }
                }
                i16++;
            }
            Collections.sort(list, new bf(this));
            this.f157096f.notifyDataSetChanged();
            SnsMethodCalculate.markEndTimeMs("setMemberOrderList", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        }
        setMMTitle(this.f157099i + "(" + ((ArrayList) list).size() + ")");
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        setBackBtn(new cf(this));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
    }
}
