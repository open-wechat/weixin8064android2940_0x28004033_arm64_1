package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import dl.au;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import nt0.kc;
import wq4.f04;
import wq4.iw;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lht4/o0;", "Lcom/tencent/mm/chatroom/ui/i6;", "<init>", "()V", "com/tencent/mm/chatroom/ui/s6", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class RoomSpecialFollowMemberManagerUI extends MMActivity implements ht4.o0, i6 {

    /* renamed from: v */
    public static final s6 f60918v = new s6(null);

    /* renamed from: e */
    public com.tencent.mm.storage.e2 f60919e;

    /* renamed from: f */
    public String f60920f;

    /* renamed from: g */
    public long f60921g;

    /* renamed from: p */
    public com.tencent.mm.ui.widget.dialog.r3 f60927p;

    /* renamed from: q */
    public h6 f60928q;

    /* renamed from: h */
    public final ArrayList f60922h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f60923i = new ArrayList();

    /* renamed from: m */
    public final ArrayList f60924m = new ArrayList();

    /* renamed from: n */
    public final LinkedList f60925n = new LinkedList();

    /* renamed from: o */
    public final LinkedList f60926o = new LinkedList();

    /* renamed from: r */
    public final oh5.g f60929r = oh5.h.a(new x6(this));

    /* renamed from: s */
    public final oh5.g f60930s = oh5.h.a(new y6(this));

    /* renamed from: t */
    public final oh5.g f60931t = oh5.h.a(new w6(this));

    /* renamed from: u */
    public final oh5.g f60932u = oh5.h.a(new t6(this));

    public static final void K6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI, LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[updateRoomFollowMember] roomName:%s size:%s", roomSpecialFollowMemberManagerUI.f60920f, Integer.valueOf(linkedList.size()));
        ArrayList arrayList = roomSpecialFollowMemberManagerUI.f60924m;
        arrayList.clear();
        LinkedList linkedList2 = roomSpecialFollowMemberManagerUI.f60925n;
        linkedList2.clear();
        androidx.recyclerview.widget.c2 adapter = roomSpecialFollowMemberManagerUI.L6().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true));
            kotlin.jvm.internal.o.d(str);
            linkedList2.add(str);
        }
        LinkedList linkedList3 = new LinkedList();
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            iw iwVar = new iw();
            iwVar.f401917d = str2;
            linkedList3.add(iwVar);
        }
        f04 f04Var = new f04();
        f04Var.f398685d = linkedList3.size();
        f04Var.f398686e = linkedList3;
        com.tencent.mm.storage.e2 e2Var = roomSpecialFollowMemberManagerUI.f60919e;
        kotlin.jvm.internal.o.d(e2Var);
        e2Var.field_localChatRoomWatchMembers = f04Var;
        boolean zReplace = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(roomSpecialFollowMemberManagerUI.f60919e);
        androidx.recyclerview.widget.c2 adapter2 = roomSpecialFollowMemberManagerUI.L6().getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        roomSpecialFollowMemberManagerUI.M6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[updateRoomFollowMember] ret:%s", Boolean.valueOf(zReplace));
    }

    public final RecyclerView L6() {
        Object value = ((oh5.n) this.f60930s).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.tencent.mm.chatroom.ui.i6
    public void M0(String userName, String nickName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        String string = getContext().getString(R.string.lnu, nickName);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, true);
        i1Var.q(string, 17, 0);
        i1Var.f198461i = new a7(this);
        i1Var.f198469q = new b7(this, userName);
        i1Var.u();
    }

    public final void M6() {
        ArrayList arrayList;
        if (this.f60919e == null || (arrayList = this.f60924m) == null) {
            return;
        }
        int size = arrayList.size();
        int iA = f60918v.a();
        oh5.g gVar = this.f60931t;
        oh5.g gVar2 = this.f60932u;
        if (size >= iA) {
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
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value5 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        View view3 = (View) value5;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI", "updateAddView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chb;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        f04 f04Var;
        LinkedList linkedList;
        f04 f04Var2;
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.c));
        setBackGroundColorResource(R.color.c);
        setBackBtn(new u6(this));
        com.tencent.mm.storage.e2 e2Var = this.f60919e;
        LinkedList linkedList2 = null;
        f04 f04Var3 = e2Var != null ? e2Var.field_localChatRoomWatchMembers : null;
        ArrayList arrayList = this.f60924m;
        if (f04Var3 != null) {
            if (e2Var != null && (f04Var2 = e2Var.field_localChatRoomWatchMembers) != null) {
                linkedList2 = f04Var2.f398686e;
            }
            if (linkedList2 != null && e2Var != null && (f04Var = e2Var.field_localChatRoomWatchMembers) != null && (linkedList = f04Var.f398686e) != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    iw iwVar = (iw) it.next();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(iwVar.f401917d)) {
                        ArrayList arrayList2 = this.f60922h;
                        if (!ph5.n0.M(arrayList2, iwVar.f401917d) && e2Var.J0().contains(iwVar.f401917d)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[resetData] Room Manager:%s", iwVar.f401917d);
                            arrayList.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(iwVar.f401917d, true));
                            LinkedList linkedList3 = this.f60925n;
                            String str = iwVar.f401917d;
                            if (str == null) {
                                str = "";
                            }
                            linkedList3.add(str);
                            String str2 = iwVar.f401917d;
                            if (str2 == null) {
                                str2 = "";
                            }
                            arrayList2.add(str2);
                        }
                    }
                }
            }
        }
        M6();
        Object value = ((oh5.n) this.f60931t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((LinearLayout) value).setOnClickListener(new v6(this));
        Object value2 = ((oh5.n) this.f60929r).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setText(getString(R.string.lnw, Integer.valueOf(f60918v.a())));
        this.f60928q = new h6(arrayList, this.f60919e, this);
        L6().setAdapter(this.f60928q);
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext());
        wxLinearLayoutManager.Q(1);
        L6().setLayoutManager(wxLinearLayoutManager);
        RecyclerView recyclerViewL6 = L6();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c75.t0 t0Var = new c75.t0(context);
        t0Var.f20439c = c75.q.f20423d;
        t0Var.c(R.color.FG_3);
        t0Var.b(R.color.a9e);
        Resources resources = t0Var.f20438b;
        t0Var.f20440d = resources.getDimensionPixelSize(R.dimen.pc);
        t0Var.f20442f = resources.getDimensionPixelSize(R.dimen.bo);
        recyclerViewL6.N(t0Var.a());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i17 != -1) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(intent == null);
            objArr[1] = Integer.valueOf(i17);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RoomSpecialFollowMemberManagerUI", "[onActivityResult] data is null? %s resultCode:%s", objArr);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[onActivityResult] roomName:%s requestCode:%s userListString:%s", this.f60920f, Integer.valueOf(i16), stringExtra);
        kotlin.jvm.internal.o.d(stringExtra);
        String[] strArr = (String[]) wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        LinkedList linkedList = new LinkedList();
        for (String str : strArr) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                linkedList.add(str);
            }
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = this.f60925n.iterator();
        while (it.hasNext()) {
            linkedList2.add((String) it.next());
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            linkedList2.add((String) it5.next());
        }
        this.f60927p = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.gga), true, false, null);
        ma5.g gVarJ = new km.c(this.f60920f, linkedList2).j();
        gVarJ.m(this);
        gVarJ.s(new z6(this, linkedList2));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f60921g = kc.a();
        getWindow().setSoftInputMode(32);
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().add(this);
        String stringExtra = getIntent().getStringExtra("RoomInfo_Id");
        this.f60920f = stringExtra;
        Object[] objArr = new Object[1];
        if (stringExtra == null) {
            stringExtra = "";
        }
        objArr[0] = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "roomName:%s", objArr);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(this.f60920f);
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f60920f;
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str != null ? str : "");
        this.f60919e = e2VarG0;
        if (e2VarG0 != null) {
            initView();
        } else {
            finish();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoomSpecialFollowMemberManagerUI", "member is null", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0074  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.RoomSpecialFollowMemberManagerUI.onDestroy():void");
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (u0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "[onNotifyChange] event:%s [%s:%s]", str, u0Var.f264842a, Integer.valueOf(u0Var.f264843b));
        }
    }

    @Override // com.tencent.mm.chatroom.ui.i6
    public void x3(String userName, String remarkName, String nickName, boolean z16) {
        com.tencent.mm.storage.v9 v9VarG0;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(remarkName, "remarkName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        if (com.tencent.mm.sdk.platformtools.x8.K0(remarkName) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(userName)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            remarkName = v9VarG0.field_conRemark;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(userName)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", userName);
        intent.putExtra("Contact_RemarkName", remarkName);
        com.tencent.mm.storage.e2 e2Var = this.f60919e;
        if (e2Var != null) {
            kotlin.jvm.internal.o.d(e2Var);
            intent.putExtra("Contact_RoomNickname", e2Var.I0(userName));
        }
        intent.putExtra("Contact_Nick", nickName);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", this.f60920f);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(userName, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = userName;
            setLocalQQMobileEvent.e();
        }
        if (d3VarN != null && d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
        }
        if (z16) {
            intent.putExtra("Contact_Scene", 96);
        } else {
            intent.putExtra("Contact_Scene", 14);
        }
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", this.f60920f);
        oq4.l.j(getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
