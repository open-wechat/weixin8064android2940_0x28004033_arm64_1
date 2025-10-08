package vx0;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NetSceneGetChatroomMemberDetailEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import dl.uk;
import mx0.b0;
import nt0.s1;
import nt0.t1;
import nt0.w1;
import ox0.i2;
import r53.i3;
import wq4.ao4;
import wq4.bo4;
import wq4.co4;
import wq4.ew;
import yy0.j1;

/* loaded from: classes7.dex */
public abstract class c {
    public static CharSequence a(d3 d3Var, CharSequence charSequence) {
        String strA = g.a(d3Var);
        if (strA == null) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) strA);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.a0j)), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence b(String str, CharSequence charSequence) {
        if (str == null) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.a0j)), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static void c(ao4 ao4Var, int i16, int i17) throws Resources.NotFoundException {
        if (!ao4Var.f394940d.toLowerCase().endsWith("@im.chatroom")) {
            m2.e("OpenIMChatRoomContactLogic", "updateChatroom: bad room:[" + ao4Var.f394940d + "]", null);
            return;
        }
        String str = ao4Var.f394940d;
        mn.a aVar = new mn.a();
        aVar.f305925h = ao4Var.f394942f.f395790q;
        int i18 = ao4Var.f394943g;
        aVar.f305928n = i18;
        if (i18 != 0) {
            aVar.f305927m = i18;
        }
        uk ukVar = new NetSceneGetChatroomMemberDetailEvent().f51869g;
        ukVar.f214257a = str;
        ukVar.f214258b = aVar.f305927m;
        ew ewVar = new ew();
        co4 co4Var = ao4Var.f394944h;
        ewVar.f398549d = co4Var == null ? 0 : co4Var.f396611d.size();
        ewVar.f398552g = j1.i(ao4Var.f394940d);
        co4 co4Var2 = ao4Var.f394944h;
        ewVar.f398551f = co4Var2.f396612e;
        ewVar.f398550e = f.a(co4Var2.f396611d);
        ao1.e eVar = (ao1.e) n0.c(ao1.e.class);
        String str2 = ao4Var.f394942f.f395780d;
        String strS = w1.s();
        ((t1) eVar).getClass();
        s1.M(str, str2, ewVar, 0, -1, -1, strS, aVar, false, true);
        e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(ao4Var.f394940d);
        if (e2VarG0 == null) {
            e2VarG0 = new e2();
            e2VarG0.field_chatroomname = ao4Var.f394940d;
        }
        if (i16 != -1) {
            e2VarG0.field_oldChatroomVersion = i16;
        }
        if (i17 != -1) {
            e2VarG0.field_chatroomVersion = i17;
        }
        e2VarG0.L0().f305923f = ao4Var.f394942f.f395791r;
        try {
            e2VarG0.field_roomdata = e2VarG0.L0().toByteArray();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.ChatRoomMember", "exception:%s", c4.c(e16));
        }
        String str3 = ao4Var.f394940d;
        bo4 bo4Var = ao4Var.f394942f;
        r0 r0VarMa = b1.ma();
        if (!x8.K0(str3) && !x8.K0(bo4Var.f395782f)) {
            q0 q0VarQ0 = r0VarMa.q0(str3);
            if (q0VarQ0 == null) {
                q0VarQ0 = new q0();
                q0VarQ0.f66410a = str3;
            }
            String str4 = bo4Var.f395781e;
            q0VarQ0.f66414e = str4;
            q0VarQ0.f66413d = bo4Var.f395782f;
            q0VarQ0.f66411b = 3;
            q0VarQ0.f66415f = !x8.K0(str4) ? 1 : 0;
            r0VarMa.x0(q0VarQ0);
            if (bo4Var.f395783g == 2 && !w1.s().equals(str3)) {
                b1.da().m(str3, false);
                b1.da().m(str3, true);
                b1.aa().j(str3);
            }
        }
        e2VarG0.field_roomowner = bo4Var.f395780d;
        if (e2VarG0.field_chatroomnoticePublishTime <= bo4Var.f395789p) {
            if (x8.K0(bo4Var.f395787n)) {
                e2VarG0.field_chatroomNoticeNew = 0;
            }
            e2VarG0.field_chatroomnotice = bo4Var.f395787n;
            e2VarG0.field_chatroomnoticeEditor = bo4Var.f395788o;
            e2VarG0.field_chatroomnoticePublishTime = bo4Var.f395789p;
        }
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(e2VarG0);
        rg0.j1.i();
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(ao4Var.f394940d, true);
        int type = d3VarN.getType();
        d3VarN.V1(ao4Var.f394948o);
        if ((!x8.K0(r2.f395784h)) & (ao4Var.f394942f != null)) {
            d3VarN.U1(ao4Var.f394942f.f395784h);
        }
        d3VarN.c2(ao4Var.f394940d);
        d3VarN.P2(ao4Var.f394949p);
        d3VarN.setType(ao4Var.f394947n & ao4Var.f394946m);
        d3VarN.P2(ao4Var.f394949p);
        d3VarN.M2(ao4Var.f394945i);
        d3VarN.I2(ao4Var.f394942f.f395792s);
        m2.j("OpenIMChatRoomContactLogic", "updateChatroom done %s, chatroom_business_type:%s ", d3VarN.h1(), Long.valueOf(ao4Var.f394942f.f395792s));
        rg0.j1.i();
        ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3VarN);
        if ((d3VarN.getType() & 2048) != 0) {
            if ((type & 2048) != (d3VarN.getType() & 2048)) {
                ((u1) ((i3) rg0.j1.s(i3.class))).ga().U(d3VarN.h1());
            }
        } else if ((type & 2048) != (d3VarN.getType() & 2048)) {
            ((u1) ((i3) rg0.j1.s(i3.class))).ga().X(d3VarN.h1());
        }
        if (x8.K0(ao4Var.f394948o)) {
            return;
        }
        ((i2) ((b0) n0.c(b0.class))).aa(ao4Var.f394948o, k2.f(a3.f181960a), "", 0);
    }
}
