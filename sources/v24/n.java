package v24;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Looper;
import android.view.View;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.r9;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.b2;
import nt0.n8;
import tw4.e1;
import yv0.w;

/* loaded from: classes7.dex */
public class n extends r9 {

    /* renamed from: o */
    public final Context f377961o;

    /* renamed from: p */
    public final HashMap f377962p;

    /* renamed from: q */
    public final HashMap f377963q;

    /* renamed from: r */
    public final View.OnClickListener f377964r;

    /* renamed from: s */
    public final View.OnClickListener f377965s;

    public n(Context context) {
        super(context, new q6());
        this.f377962p = new HashMap();
        this.f377963q = new HashMap();
        this.f377964r = new f(this);
        this.f377965s = new j(this);
        this.f377961o = context;
    }

    public static void t(n nVar, dq4.r rVar) {
        nVar.getClass();
        d3 d3VarE = dq4.r.e(w.da().d1(rVar.f215593a));
        xp4.a aVar = new xp4.a(nVar.f377961o, new i(nVar, rVar, d3VarE));
        LinkedList linkedList = new LinkedList();
        linkedList.add(Integer.valueOf(rVar.f215595c));
        aVar.m(d3VarE.f248426y1);
        aVar.b(rVar.f215593a, linkedList, true, "");
    }

    public static void u(n nVar, dq4.r rVar) {
        String str;
        nVar.getClass();
        t6 t6VarD1 = w.da().d1(rVar.f215593a);
        if (t6VarD1 == null || (str = t6VarD1.field_msgContent) == null) {
            m2.e("MicroMsg.FMessageConversationUI", "lastRecvFmsg is null, verify fail, talker = " + rVar.f215593a, null);
            return;
        }
        h8 h8VarF = h8.f(str);
        int i16 = h8VarF.C;
        Context context = nVar.f377961o;
        if (i16 == 1) {
            e1.B(context, h8VarF.D, null, context.getString(R.string.fbi), context.getString(R.string.sg), true, new h(nVar, t6VarD1), null);
            return;
        }
        v9 v9VarG0 = ((x9) n8.b().C()).G0(rVar.f215593a);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", rVar.f215593a);
        intent.putExtra("Contact_Nick", rVar.f215596d);
        if (v9VarG0 != null) {
            intent.putExtra("Contact_RemarkName", v9VarG0.field_conRemark);
        }
        if (!x8.K0(h8VarF.f183460z)) {
            e2 e2VarG0 = ((f2) n8.b().m()).G0(h8VarF.f183460z);
            if (e2VarG0 != null) {
                intent.putExtra("Contact_RoomNickname", e2VarG0.I0(h8VarF.f183435a));
                intent.putExtra("room_name", h8VarF.f183460z);
            }
        }
        intent.putExtra("Contact_Scene", h8VarF.f183442h);
        intent.putExtra("Verify_ticket", h8VarF.f183454t);
        intent.putExtra("sayhi_with_sns_perm_send_verify", false);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", true);
        intent.putExtra("sayhi_with_jump_to_profile", true);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 7);
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_set_default_chatonly, 2);
        String str2 = (d3.d4(rVar.f215593a) || iSa != 1) ? (d3.d4(rVar.f215593a) || iSa != 2 || b2.i() < ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? ".ui.SayHiWithSnsPermissionUI" : ".ui.SayHiWithSnsPermissionUI3" : ".ui.SayHiWithSnsPermissionUI2";
        if ((d3.d4(rVar.f215593a) || d3.e4(rVar.f215593a)) && !i9.ContactNewFriendWeWeCom.k(context, null)) {
            return;
        }
        oq4.l.j(context, Scopes.PROFILE, str2, intent, null);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        q6 q6Var = (q6) obj;
        if (q6Var == null) {
            q6Var = new q6();
        }
        q6Var.convertFrom(cursor);
        return q6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05d0  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r31, android.view.View r32, android.view.ViewGroup r33) {
        /*
            Method dump skipped, instructions count: 1511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v24.n.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            x3.h(new e(this));
        } else {
            s(w.aa().getAll());
            notifyDataSetChanged();
        }
    }
}
