package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class TransferRoomOwnerUI extends SelectMemberUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f61066w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f61067x;

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void N6() {
        super.N6();
        this.f61067x = getIntent().getBooleanExtra("quit_room", false);
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        com.tencent.mm.storage.d3 d3Var;
        ra item = this.f61037n.getItem(i16);
        String strI0 = null;
        if (item == null || (d3Var = item.f61503a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TransferRoomOwnerUI", "null == item || null == item.contact", null);
            return;
        }
        String strH1 = d3Var.h1();
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0())) {
            com.tencent.mm.storage.e2 e2Var = this.f61038o;
            String strH12 = d3Var.h1();
            if (e2Var != null) {
                strI0 = e2Var.I0(strH12);
            }
        } else {
            strI0 = d3Var.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3Var.k2();
        }
        if (!d3Var.u2()) {
            com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
            if (v9VarG0 != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_conRemark)) {
                strI0 = v9VarG0.field_conRemark;
            }
        }
        String strA = vx0.g.a(d3Var);
        if (!TextUtils.isEmpty(strA)) {
            strI0 = strI0 + ((Object) strA);
        }
        tw4.e1.t(this, !this.f61067x ? getString(R.string.i6q, strI0) : getString(R.string.f48685i60, strI0), "", new cc(this, strH1), new dc(this));
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean T6() {
        return false;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tencent.mm.storage.d3.h4(this.f61039p)) {
            rg0.j1.n().f345592b.a(811, this);
        } else {
            rg0.j1.n().f345592b.a(ic.CTRL_INDEX, this);
        }
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f61066w;
        if (r3Var != null && r3Var.isShowing()) {
            this.f61066w.dismiss();
        }
        if (com.tencent.mm.storage.d3.h4(this.f61039p)) {
            rg0.j1.n().f345592b.s(811, this);
        } else {
            rg0.j1.n().f345592b.s(ic.CTRL_INDEX, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f61066w;
        if (r3Var != null && r3Var.isShowing()) {
            this.f61066w.dismiss();
        }
        if (n1Var.getType() == 990 || n1Var.getType() == 811) {
            if (i16 != 0 || i17 != 0) {
                tw4.u7.makeText(this, R.string.i6n, 1).show();
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TransferRoomOwnerUI", "dz[onSceneEnd transfer failed: %d %d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                return;
            }
            if (com.tencent.mm.storage.d3.h4(this.f61039p)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransferRoomOwnerUI", "dz[onSceneEnd transfer successfully],owner_username:%s", ((ox0.g0) ((o60.w) n1Var)).f322878f);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransferRoomOwnerUI", "dz[onSceneEnd transfer successfully],owner_username:%s", ((km.c0) n1Var).f291355f);
            }
            tw4.u7.makeText(this, R.string.i6o, 1).show();
            Intent intent = new Intent(getContext(), (Class<?>) ChatroomInfoUI.class);
            intent.putExtra("RoomInfo_Id", this.f61039p);
            intent.putExtra("Chat_User", this.f61039p);
            intent.putExtra("Is_Chatroom", true);
            intent.setFlags(67108864);
            AppCompatActivity context = getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/chatroom/ui/TransferRoomOwnerUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/chatroom/ui/TransferRoomOwnerUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
        }
    }
}
