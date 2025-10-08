package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.preference.StillNotifyMessageManagerFollowMemberPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.f04;
import wq4.iw;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/chatroom/ui/RoomStillNotifyMessageManagerUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RoomStillNotifyMessageManagerUI extends MMPreference {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f60933q = 0;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f60941o;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f60934e = oh5.h.a(new h7(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f60935f = oh5.h.a(new g7(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f60936g = oh5.h.a(new f7(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f60937h = oh5.h.a(new j7(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f60938i = oh5.h.a(new o7(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f60939m = oh5.h.a(new i7(this));

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f60940n = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f60942p = oh5.h.a(new p7(this));

    public final StillNotifyMessageManagerFollowMemberPreference M6() {
        return (StillNotifyMessageManagerFollowMemberPreference) ((oh5.n) this.f60937h).getValue();
    }

    public final String N6() {
        return (String) ((oh5.n) this.f60938i).getValue();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50434dh;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i17 != -1) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(intent == null);
            objArr[1] = Integer.valueOf(i17);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RoomStillNotifyMessageManagerUI", "[onActivityResult] data is null? %s resultCode:%s", objArr);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "[onActivityResult] roomName:%s requestCode:%s userListString:%s", N6(), Integer.valueOf(i16), str);
        String[] strArr = (String[]) wk5.n0.b0(str, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        LinkedList linkedList = new LinkedList();
        for (String str2 : strArr) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                linkedList.add(str2);
            }
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = this.f60940n.iterator();
        while (it.hasNext()) {
            linkedList2.add((com.tencent.mm.storage.d3) it.next());
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String str3 = (String) it5.next();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, true);
            if (d3VarN != null) {
                linkedList2.add(d3VarN);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoomStillNotifyMessageManagerUI", "addRoomFollowMember: user not found " + str3, null);
            }
        }
        LinkedList linkedList3 = new LinkedList();
        Iterator it6 = linkedList2.iterator();
        while (it6.hasNext()) {
            linkedList3.add(((com.tencent.mm.storage.d3) it6.next()).h1());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "[onActivityResult] newUsernameList:" + linkedList3, null);
        this.f60941o = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.gga), true, false, null);
        ma5.g gVarJ = new km.c(N6(), linkedList3).j();
        gVarJ.m(this);
        gVarJ.s(new k7(this, linkedList2));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        f04 f04Var;
        LinkedList<iw> linkedList;
        List listJ0;
        super.onCreate(bundle);
        com.tencent.mm.ui.y9 y9Var = this.mController;
        y9Var.D0(y9Var.f199261t.getString(R.string.f48694o63));
        super.initView();
        oh5.g gVar = this.f60939m;
        com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) ((oh5.n) gVar).getValue();
        ArrayList followedList = this.f60940n;
        if (e2Var != null && (f04Var = e2Var.field_localChatRoomWatchMembers) != null && (linkedList = f04Var.f398686e) != null) {
            for (iw iwVar : linkedList) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(iwVar.f401917d)) {
                    com.tencent.mm.storage.e2 e2Var2 = (com.tencent.mm.storage.e2) ((oh5.n) gVar).getValue();
                    if ((e2Var2 == null || (listJ0 = e2Var2.J0()) == null || !listJ0.contains(iwVar.f401917d)) ? false : true) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "[updateRoomFollowMember] watchMember: " + iwVar.f401917d, null);
                        followedList.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(iwVar.f401917d, true));
                    }
                }
            }
        }
        e7 e7Var = new e7(this);
        StillNotifyMessageManagerFollowMemberPreference stillNotifyMessageManagerFollowMemberPreferenceM6 = M6();
        if (stillNotifyMessageManagerFollowMemberPreferenceM6 != null) {
            com.tencent.mm.storage.e2 e2Var3 = (com.tencent.mm.storage.e2) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.g(followedList, "followedList");
            ArrayList arrayList = stillNotifyMessageManagerFollowMemberPreferenceM6.N;
            arrayList.clear();
            arrayList.addAll(followedList);
            stillNotifyMessageManagerFollowMemberPreferenceM6.P = e2Var3;
            stillNotifyMessageManagerFollowMemberPreferenceM6.Q = e7Var;
            StringBuilder sb6 = new StringBuilder("[initData] roomId:");
            com.tencent.mm.storage.e2 e2Var4 = stillNotifyMessageManagerFollowMemberPreferenceM6.P;
            sb6.append(e2Var4 != null ? e2Var4.field_chatroomname : null);
            sb6.append(", followedList: ");
            sb6.append(followedList);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StillNotifyMessageManagerFollowMemberPreference", sb6.toString(), null);
        }
        StillNotifyMessageManagerFollowMemberPreference stillNotifyMessageManagerFollowMemberPreferenceM62 = M6();
        if (stillNotifyMessageManagerFollowMemberPreferenceM62 != null) {
            stillNotifyMessageManagerFollowMemberPreferenceM62.R = new d7(this);
        }
        boolean zJ = nt0.s1.J(N6());
        boolean zI = nt0.s1.I(N6());
        boolean zH = nt0.s1.H(N6());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "ChatroomMuteRefine initNotifyRefine: " + zJ + ", " + zI + ", " + zH, null);
        oh5.g gVar2 = this.f60942p;
        ((SharedPreferences) ((oh5.n) gVar2).getValue()).edit().putBoolean("still_notify_message_at_me_pref", zJ).commit();
        ((SharedPreferences) ((oh5.n) gVar2).getValue()).edit().putBoolean("still_notify_message_at_all_pref", zI).commit();
        ((SharedPreferences) ((oh5.n) gVar2).getValue()).edit().putBoolean("still_notify_message_announcement_pref", zH).commit();
        setBackBtn(new l7(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str;
        if (preference != null && (str = preference.f186190q) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "onPreferenceTreeClick: ".concat(str), null);
            if (str.equals("still_notify_message_at_me_pref") || str.equals("still_notify_message_at_all_pref") || str.equals("still_notify_message_announcement_pref")) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((oh5.n) this.f60934e).getValue();
                int i16 = (checkBoxPreference == null || checkBoxPreference.V()) ? 0 : 1;
                CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((oh5.n) this.f60935f).getValue();
                if ((checkBoxPreference2 == null || checkBoxPreference2.V()) ? false : true) {
                    i16 |= 2;
                }
                CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) ((oh5.n) this.f60936g).getValue();
                if ((checkBoxPreference3 == null || checkBoxPreference3.V()) ? false : true) {
                    i16 |= 4;
                }
                wk5.a.a(16);
                String string = Integer.toString(i16, 16);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "notifyFlag: 0x".concat(string), null);
                ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(N6()).h(N6(), 0, i16).b();
            }
        }
        return false;
    }
}
