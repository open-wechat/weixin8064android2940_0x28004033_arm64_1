package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMChatRoomLogStruct;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import ox0.i2;

/* loaded from: classes9.dex */
public class r1 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ s1 f349148b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var) {
        super(s1Var);
        this.f349148b = s1Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        q1 q1Var = (q1) eVar;
        s1 s1Var = (s1) gVar;
        e3.h(q1Var.f349138a, this.f349148b.f283906d);
        String str = s1Var.f349154s;
        if (str == null || str.length() <= 0) {
            q1Var.f349139b.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(q1Var.f349139b, s1Var.f349154s);
        }
        if (nt0.b2.P(s1Var.f349154s)) {
            e3.a(((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Fa(context, s1Var.f349155t), q1Var.f349140c);
        } else {
            e3.a(s1Var.f349155t, q1Var.f349140c);
        }
        e3.a(s1Var.f349157v, q1Var.f349141d);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbw, viewGroup, false);
        q1 q1Var = this.f349148b.f349159x;
        q1Var.f349139b = (ImageView) viewInflate.findViewById(R.id.a_4);
        q1Var.f349140c = (TextView) viewInflate.findViewById(R.id.odf);
        q1Var.f349141d = (TextView) viewInflate.findViewById(R.id.cut);
        q1Var.f349138a = viewInflate.findViewById(R.id.d0v);
        viewInflate.setTag(q1Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        s1 s1Var = (s1) gVar;
        a(this.f349148b.g(), s1Var.f349152q);
        Intent intentPutExtra = new Intent().putExtra("Chat_User", s1Var.f349154s).putExtra("finish_direct", true);
        intentPutExtra.putExtra("chat_from_scene", 5);
        if ((d3.d4(s1Var.f349154s) || d3.e4(s1Var.f349154s)) && !i9.ContactWeCom.k(view.getContext(), null)) {
            return true;
        }
        if (d3.h4(s1Var.f349154s)) {
            OpenIMChatRoomLogStruct openIMChatRoomLogStruct = new OpenIMChatRoomLogStruct();
            openIMChatRoomLogStruct.p(s1Var.f349154s);
            openIMChatRoomLogStruct.f56867e = 3L;
            openIMChatRoomLogStruct.k();
        }
        oq4.l.u(context, ".ui.chatting.ChattingUI", intentPutExtra, null);
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(s1Var.f349154s, 2);
        return true;
    }
}
