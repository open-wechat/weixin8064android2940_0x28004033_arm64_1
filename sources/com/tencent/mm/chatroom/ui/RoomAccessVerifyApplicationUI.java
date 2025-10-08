package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/chatroom/ui/d5", "com/tencent/mm/chatroom/ui/q5", "com/tencent/mm/chatroom/ui/r5", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RoomAccessVerifyApplicationUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: i, reason: collision with root package name */
    public static final r5 f60897i = new r5(null);

    /* renamed from: e, reason: collision with root package name */
    public String f60898e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f60899f = oh5.h.a(new s5(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f60900g = oh5.h.a(new u5(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f60901h = oh5.h.a(new t5(this));

    public final void K6() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cge);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        String stringExtra = getIntent().getStringExtra("intent_chatroom_username");
        d5 d5Var = null;
        if (stringExtra != null) {
            this.f60898e = stringExtra;
            lt4.i0 i0Var = gl.o9.f251533o;
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            lt4.h0 h0VarJ = gl.o9.f251535q.j(stringExtra);
            linkedList2.add(gl.o9.f251539u.u());
            lt4.d0 d0VarG = gl.o9.f251533o.g(linkedList);
            d0VarG.f300465d = h0VarJ;
            d0VarG.d(linkedList2);
            d0VarG.b(linkedList3);
            List listK = d0VarG.a().k(rg0.j1.u().f345459f, gl.o9.class);
            StringBuilder sb6 = new StringBuilder("application count:");
            ArrayList arrayList = (ArrayList) listK;
            sb6.append(arrayList.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomAccessVerifyApplicationUI", sb6.toString(), null);
            if (arrayList.size() > 0) {
                d5Var = new d5(recyclerView, listK);
            }
        }
        recyclerView.setAdapter(d5Var);
        if (recyclerView.getAdapter() == null) {
            recyclerView.setVisibility(8);
            ((LinearLayout) findViewById(R.id.dez)).setVisibility(0);
            return;
        }
        recyclerView.setVisibility(0);
        ((LinearLayout) findViewById(R.id.dez)).setVisibility(8);
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44499s7;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.i3l);
        setBackBtn(new v5(this));
        gl.o9.G.observe(this, new x5(this));
        K6();
        rg0.j1.n().f345592b.s(453, this);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(this);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SeeAccessVerifyInfoUI);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("base_chatroom_invite_manage_source", Integer.valueOf(getIntent().getBooleanExtra("intent_from_chattingui", false) ? 2 : 1));
        lVarArr[1] = new oh5.l("base_chatroom_user_role", Integer.valueOf(((Boolean) ((oh5.n) this.f60900g).getValue()).booleanValue() ? 1 : ((Boolean) ((oh5.n) this.f60901h).getValue()).booleanValue() ? 2 : 3));
        lVarArr[2] = new oh5.l("room_username", this.f60898e);
        lVarArr[3] = new oh5.l("room_unread_count", Integer.valueOf(((nm.j) ((nm.i) bv4.n0.c(nm.i.class))).ya(this.f60898e, 0L)));
        ((kq1.a) vVar).Xd(this, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 25772);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f60897i.a(this.f60898e);
        rg0.j1.n().f345592b.s(453, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            ah0.v.V(new y5(this));
        }
    }
}
