package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SeeRoomManagerUI extends MMActivity implements ht4.o0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f60989m = 0;

    /* renamed from: e, reason: collision with root package name */
    public GridView f60990e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f60991f;

    /* renamed from: g, reason: collision with root package name */
    public String f60992g;

    /* renamed from: h, reason: collision with root package name */
    public b9 f60993h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f60994i;

    public static void K6(SeeRoomManagerUI seeRoomManagerUI, List list) {
        mn.b bVarE0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[delRoomManagerSuccessful] roomName:%s size:%s", seeRoomManagerUI.f60992g, Integer.valueOf(list.size()));
        LinkedList linkedList = new LinkedList(seeRoomManagerUI.f60993h.f61119d);
        ((ArrayList) seeRoomManagerUI.f60993h.f61119d).clear();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            y8 y8Var = (y8) it.next();
            int i16 = y8Var.f61639a;
            com.tencent.mm.storage.d3 d3Var = y8Var.f61640b;
            if (i16 == 1 && !list.contains(d3Var.h1())) {
                ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(y8Var);
            } else if (y8Var.f61639a == 1 && list.contains(d3Var.h1()) && (bVarE0 = seeRoomManagerUI.f60991f.E0(d3Var.h1())) != null) {
                bVarE0.f305931f &= -2049;
            }
        }
        ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(new y8(seeRoomManagerUI, 2, null));
        if (((ArrayList) seeRoomManagerUI.f60993h.f61119d).size() > 1) {
            ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(new y8(seeRoomManagerUI, 3, null));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeRoomManagerUI", "[delRoomManagerSuccessful] roomName:%s size:%s mAdapter.dataList size:%s", seeRoomManagerUI.f60992g, Integer.valueOf(list.size()), seeRoomManagerUI.f60993h.f61119d);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[delRoomManagerSuccessful] ret:%s", Boolean.valueOf(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(seeRoomManagerUI.f60991f)));
    }

    public static void L6(SeeRoomManagerUI seeRoomManagerUI, List list) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[addRoomManagerSuccessful] roomName:%s size:%s", seeRoomManagerUI.f60992g, Integer.valueOf(list.size()));
        LinkedList linkedList = new LinkedList(seeRoomManagerUI.f60993h.f61119d);
        ((ArrayList) seeRoomManagerUI.f60993h.f61119d).clear();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            y8 y8Var = (y8) it.next();
            if (y8Var.f61639a == 1) {
                ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(y8Var);
            }
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) it5.next(), true);
            ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(new y8(seeRoomManagerUI, 1, d3VarN));
            mn.b bVarE0 = seeRoomManagerUI.f60991f.E0(d3VarN.h1());
            if (bVarE0 != null) {
                bVarE0.f305931f |= 2048;
            }
        }
        ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(new y8(seeRoomManagerUI, 2, null));
        if (((ArrayList) seeRoomManagerUI.f60993h.f61119d).size() > 1) {
            ((ArrayList) seeRoomManagerUI.f60993h.f61119d).add(new y8(seeRoomManagerUI, 3, null));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeRoomManagerUI", "[addRoomManagerSuccessful] roomName:%s size:%s mAdapter.dataList size:%s", seeRoomManagerUI.f60992g, Integer.valueOf(list.size()), seeRoomManagerUI.f60993h.f61119d);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[addRoomManagerSuccessful] ret:%s", Boolean.valueOf(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(seeRoomManagerUI.f60991f)));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cj_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(R.string.i58);
        this.f60990e = (GridView) findViewById(R.id.jbi);
        b9 b9Var = new b9(this, this);
        this.f60993h = b9Var;
        this.f60990e.setAdapter((ListAdapter) b9Var);
        this.f60990e.setOnTouchListener(new r8(this));
        this.f60990e.post(new s8(this));
        setBackBtn(new t8(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i17 != -1) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(intent == null);
            objArr[1] = Integer.valueOf(i17);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeRoomManagerUI", "[onActivityResult] data is null? %s resultCode:%s", objArr);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[onActivityResult] roomName:%s requestCode:%s userListString:%s", this.f60992g, Integer.valueOf(i16), stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SeeRoomManagerUI", "[onActivityResult] userListString is null!", null);
            return;
        }
        String[] strArrSplit = stringExtra.split(",");
        LinkedList linkedList = new LinkedList();
        for (String str : strArrSplit) {
            linkedList.add(str);
        }
        if (i16 == 0) {
            this.f60994i = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.i3n), true, false, null);
            if (com.tencent.mm.storage.d3.A4(this.f60992g)) {
                ma5.g gVarJ = new km.b(this.f60992g, linkedList).j();
                gVarJ.m(this);
                gVarJ.s(new u8(this, linkedList));
                return;
            } else {
                ma5.g gVarJ2 = new km.f(this.f60992g, linkedList).j();
                gVarJ2.m(this);
                gVarJ2.s(new v8(this, linkedList));
                return;
            }
        }
        if (i16 != 1) {
            return;
        }
        this.f60994i = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.i49), true, false, null);
        if (com.tencent.mm.storage.d3.A4(this.f60992g)) {
            ma5.g gVarJ3 = new km.e(this.f60992g, linkedList).j();
            gVarJ3.m(this);
            gVarJ3.s(new w8(this, linkedList));
        } else {
            ma5.g gVarJ4 = new km.g(this.f60992g, linkedList).j();
            gVarJ4.m(this);
            gVarJ4.s(new x8(this, linkedList));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().add(this);
        this.f60992g = getIntent().getStringExtra("RoomInfo_Id");
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (u0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[onNotifyChange] event:%s [%s:%s]", str, u0Var.f264842a, Integer.valueOf(u0Var.f264843b));
        }
    }
}
