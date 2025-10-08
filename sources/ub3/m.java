package ub3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.autogen.events.LbsVerifyMessageCreateFromVoiceEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import dl.pi;
import nt0.o9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pi piVar = ((LbsVerifyMessageCreateFromVoiceEvent) iEvent).f51812g;
        o9 o9Var = piVar.f213842b;
        i8 i8Var = piVar.f213841a;
        if (o9Var.f314372i != null && o9Var.f314373j == 1) {
            j1.u().d().w(73729, 1);
            w7 w7Var = new w7();
            w7Var.field_content = i8Var.j();
            w7Var.field_createtime = x8.i1();
            w7Var.field_imgpath = "";
            w7Var.field_sayhicontent = a3.f181960a.getString(R.string.h7c);
            w7Var.field_sayhiuser = i8Var.V0();
            w7Var.field_scene = 18;
            w7Var.field_status = i8Var.S0() > 3 ? i8Var.S0() : 3;
            w7Var.field_svrid = i8Var.P0();
            w7Var.field_talker = i8Var.V0();
            w7Var.field_type = 34;
            w7Var.field_isSend = 0;
            w7Var.field_sayhiencryptuser = i8Var.V0();
            w7Var.field_ticket = o9Var.f314372i;
            j1.b().c();
            ((x7) ((u1) ((i3) j1.s(i3.class))).Ca()).insert(w7Var);
            LbsSayHiEvent lbsSayHiEvent = new LbsSayHiEvent();
            lbsSayHiEvent.f51811g.f213767a = i8Var.V0();
            lbsSayHiEvent.e();
        }
        return false;
    }
}
