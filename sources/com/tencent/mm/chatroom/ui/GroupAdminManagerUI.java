package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/chatroom/ui/GroupAdminManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lht4/o0;", "Lcom/tencent/mm/chatroom/ui/k2;", "<init>", "()V", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class GroupAdminManagerUI extends MMActivity implements ht4.o0, k2 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f60814r = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f60815e;

    /* renamed from: f, reason: collision with root package name */
    public String f60816f;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f60820m;

    /* renamed from: n, reason: collision with root package name */
    public j2 f60821n;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f60817g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f60818h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f60819i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f60822o = oh5.h.a(new c2(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f60823p = oh5.h.a(new b2(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f60824q = oh5.h.a(new y1(this));

    public static final void K6(GroupAdminManagerUI groupAdminManagerUI, List list) {
        ArrayList arrayList;
        mn.b bVarE0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "[updateManagerMember] roomName:%s size:%s", groupAdminManagerUI.f60816f, Integer.valueOf(list.size()));
        j2 j2Var = groupAdminManagerUI.f60821n;
        if (j2Var != null) {
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = j2Var.f61309d;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                if (arrayList != null) {
                    arrayList.add(d3VarN);
                }
                LinkedList linkedList = groupAdminManagerUI.f60818h;
                kotlin.jvm.internal.o.d(str);
                linkedList.add(str);
                com.tencent.mm.storage.e2 e2Var = groupAdminManagerUI.f60815e;
                if (e2Var != null && (bVarE0 = e2Var.E0(d3VarN.h1())) != null) {
                    bVarE0.f305931f |= 2048;
                }
            }
            Object[] objArr = new Object[1];
            objArr[0] = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "memberList size:%s", objArr);
            j2Var.notifyDataSetChanged();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "[addRoomManagerSuccessful] ret:%s", Boolean.valueOf(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(groupAdminManagerUI.f60815e)));
            groupAdminManagerUI.N6();
        }
    }

    public static final void L6(GroupAdminManagerUI groupAdminManagerUI, String str) {
        mn.b bVarE0;
        j2 j2Var = groupAdminManagerUI.f60821n;
        if (j2Var != null) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            ArrayList arrayList = j2Var.f61309d;
            if (arrayList != null) {
                arrayList.remove(d3VarN);
            }
            LinkedList linkedList = groupAdminManagerUI.f60818h;
            linkedList.remove(str);
            if (!(arrayList != null && arrayList.size() == linkedList.size())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "removeRoomManager update list", null);
                if (arrayList != null) {
                    arrayList.clear();
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (arrayList != null) {
                        arrayList.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true));
                    }
                }
            }
            com.tencent.mm.storage.e2 e2Var = groupAdminManagerUI.f60815e;
            if (e2Var != null && (bVarE0 = e2Var.E0(str)) != null) {
                bVarE0.f305931f &= -2049;
            }
            j2Var.notifyDataSetChanged();
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(groupAdminManagerUI.f60815e));
            objArr[1] = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
            objArr[2] = Integer.valueOf(linkedList.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "[removeRoomManagerSuccessful] ret:%s,adaptersize:%s, managerUserList:%s", objArr);
            groupAdminManagerUI.N6();
        }
    }

    public final LinkedList M6(String str, String str2) {
        List listB0 = wk5.n0.b0(str, new String[]{str2}, false, 0, 6, null);
        String[] strArr = (String[]) listB0.toArray(new String[0]);
        LinkedList linkedList = new LinkedList();
        for (String str3 : strArr) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                linkedList.add(str3);
            }
        }
        return linkedList;
    }

    public final void N6() {
        ArrayList arrayList;
        com.tencent.mm.storage.e2 e2Var = this.f60815e;
        if (e2Var == null || !nt0.w1.s().equals(e2Var.field_roomowner) || (arrayList = this.f60817g) == null) {
            return;
        }
        int size = arrayList.size();
        oh5.g gVar = this.f60823p;
        oh5.g gVar2 = this.f60824q;
        if (size >= 3) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((LinearLayout) value).setVisibility(8);
            Object value2 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            View view = (View) value2;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((LinearLayout) value3).setVisibility(0);
        if (arrayList.size() > 0) {
            Object value4 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            View view2 = (View) value4;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value5 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        View view3 = (View) value5;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/chatroom/ui/GroupAdminManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dfe;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        List<String> listJ0;
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.f35332c);
        setBackBtn(new z1(this));
        com.tencent.mm.storage.e2 e2Var = this.f60815e;
        ArrayList arrayList = this.f60817g;
        if (e2Var != null && (listJ0 = e2Var.J0()) != null) {
            for (String str : listJ0) {
                if (e2Var.O0(str)) {
                    arrayList.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true));
                    this.f60818h.add(str);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "memberList size:%s", Integer.valueOf(arrayList.size()));
        }
        N6();
        Object value = ((oh5.n) this.f60823p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((LinearLayout) value).setOnClickListener(new a2(this));
        this.f60821n = new j2(arrayList, this.f60815e, this);
        oh5.g gVar = this.f60822o;
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((RecyclerView) value2).setAdapter(this.f60821n);
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext());
        wxLinearLayoutManager.Q(1);
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((RecyclerView) value3).setLayoutManager(wxLinearLayoutManager);
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c75.t0 t0Var = new c75.t0(context);
        t0Var.f20439c = c75.q.f20423d;
        t0Var.c(R.color.FG_3);
        t0Var.b(R.color.a9e);
        Resources resources = t0Var.f20438b;
        t0Var.f20440d = resources.getDimensionPixelSize(R.dimen.f36949pc);
        t0Var.f20442f = resources.getDimensionPixelSize(R.dimen.f36466bo);
        ((RecyclerView) value4).N(t0Var.a());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i17 != -1) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(intent == null);
            objArr[1] = Integer.valueOf(i17);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GroupAdminManagerUI", "[onActivityResult] data is null? %s resultCode:%s", objArr);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[onActivityResult] roomName:%s requestCode:%s userListString:%s", this.f60816f, Integer.valueOf(i16), stringExtra);
        kotlin.jvm.internal.o.d(stringExtra);
        LinkedList linkedListM6 = M6(stringExtra, ",");
        this.f60820m = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.i3n), true, false, null);
        if (com.tencent.mm.storage.d3.A4(this.f60816f)) {
            ma5.g gVarJ = new km.b(this.f60816f, linkedListM6).j();
            gVarJ.m(this);
            gVarJ.s(new d2(this, linkedListM6));
        } else {
            ma5.g gVarJ2 = new km.f(this.f60816f, linkedListM6).j();
            gVarJ2.m(this);
            gVarJ2.s(new e2(this, linkedListM6));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().add(this);
        this.f60816f = getIntent().getStringExtra("RoomInfo_Id");
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(this.f60816f);
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f60816f;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str);
        this.f60815e = e2VarG0;
        if (e2VarG0 != null) {
            initView();
        } else {
            finish();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoomSpecialFollowMemberManagerUI", "member is null", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f60817g.clear();
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (u0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "[onNotifyChange] event:%s [%s:%s]", str, u0Var.f264842a, Integer.valueOf(u0Var.f264843b));
        }
    }
}
