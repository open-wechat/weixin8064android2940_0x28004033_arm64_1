package ek1;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.fts.ui.i3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import mh4.n2;
import nt0.b2;
import nt0.x1;
import ox0.i2;
import p53.u0;
import sb0.s2;
import tb0.x0;
import yt.u2;

/* loaded from: classes9.dex */
public class r extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ s f221871b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(sVar);
        this.f221871b = sVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) throws Resources.NotFoundException {
        s sVar = (s) gVar;
        q qVar = (q) eVar;
        q10.t tVar = (q10.t) n0.c(q10.t.class);
        View view = qVar.f221866a;
        boolean z16 = this.f221871b.f283906d;
        ((o10.d0) tVar).getClass();
        e3.h(view, z16);
        int iH = is4.a.h(context, R.dimen.eo);
        pe0.k kVar = new pe0.k(iH, iH);
        kVar.f326715e = R.drawable.bgo;
        kVar.f326714d = 0.5f;
        pe0.n0 n0Var = (pe0.n0) n0.c(pe0.n0.class);
        ImageView imageView = qVar.f221867b;
        String str = sVar.f221875t;
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        ((qy2.g) n0Var).aa(imageView, str, kVar);
        if (b2.P(sVar.f221874s)) {
            CharSequence charSequenceFa = ((i2) ((mx0.b0) n0.c(mx0.b0.class))).Fa(context, sVar.f221876u);
            q10.t tVar2 = (q10.t) n0.c(q10.t.class);
            TextView textView = qVar.f221868c;
            ((o10.d0) tVar2).getClass();
            e3.a(charSequenceFa, textView);
        } else {
            q10.t tVar3 = (q10.t) n0.c(q10.t.class);
            CharSequence charSequence = sVar.f221876u;
            TextView textView2 = qVar.f221868c;
            ((o10.d0) tVar3).getClass();
            e3.a(charSequence, textView2);
        }
        q10.t tVar4 = (q10.t) n0.c(q10.t.class);
        CharSequence charSequence2 = sVar.f221877v;
        TextView textView3 = qVar.f221869d;
        ((o10.d0) tVar4).getClass();
        e3.a(charSequence2, textView3);
        if ((sVar.f221873r.l1() & 512) > 0) {
            qVar.f221870e.setImageDrawable(gk.e(context, R.raw.icons_filled_star_identify, is4.a.d(context, R.color.aes)));
            qVar.f221870e.setVisibility(0);
            return;
        }
        if (!((sVar.f221873r.l1() & 16) > 0)) {
            qVar.f221870e.setVisibility(8);
            return;
        }
        qVar.f221870e.setIconColor(is4.a.d(context, R.color.a3));
        qVar.f221870e.setImageResource(R.raw.icons_filled_star_identify);
        qVar.f221870e.setVisibility(0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbt, viewGroup, false);
        q qVar = this.f221871b.f221879x;
        qVar.f221867b = (ImageView) viewInflate.findViewById(R.id.a_4);
        qVar.f221868c = (TextView) viewInflate.findViewById(R.id.odf);
        qVar.f221869d = (TextView) viewInflate.findViewById(R.id.cut);
        qVar.f221866a = viewInflate.findViewById(R.id.d0v);
        qVar.f221870e = (WeImageView) viewInflate.findViewById(R.id.h6y);
        viewInflate.setTag(qVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        s sVar = (s) gVar;
        if (!i9.SessionOa.k(view.getContext(), null) && !d3.z4(String.valueOf(sVar.f221874s))) {
            return true;
        }
        s sVar2 = this.f221871b;
        a(sVar2.g(), sVar.f221872q);
        u2 u2Var = (u2) n0.c(u2.class);
        String str = sVar.f221874s;
        ((xt.o) u2Var).getClass();
        if (bu0.z.i(str)) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", sVar.f221874s);
            u0 u0Var = (u0) n0.c(u0.class);
            String str2 = sVar.f221874s;
            ((o53.a) u0Var).getClass();
            intent.putExtra("enterprise_biz_display_name", x1.c(str2));
            StringBuilder sb6 = new StringBuilder("");
            sVar2.getClass();
            sb6.append(es2.p.f223688d);
            intent.putExtra("uinserve_search_id", sb6.toString());
            StringBuilder sb7 = new StringBuilder("");
            sVar2.getClass();
            sb7.append(es2.p.f223687c);
            intent.putExtra("uinserve_search_session_id", sb7.toString());
            intent.putExtra("enterprise_from_scene", 3);
            intent.putExtra("uinserve_search_session_id", "" + es2.p.b());
            oq4.l.u(context, ".ui.conversation.EnterpriseConversationUI", intent, null);
        } else {
            u2 u2Var2 = (u2) n0.c(u2.class);
            String str3 = sVar.f221874s;
            ((xt.o) u2Var2).getClass();
            if (bu0.z.f(str3)) {
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", sVar.f221874s);
                intent2.addFlags(67108864);
                StringBuilder sb8 = new StringBuilder("");
                sVar2.getClass();
                sb8.append(es2.p.f223688d);
                intent2.putExtra("uinserve_search_id", sb8.toString());
                StringBuilder sb9 = new StringBuilder("");
                sVar2.getClass();
                sb9.append(es2.p.f223687c);
                intent2.putExtra("uinserve_search_session_id", sb9.toString());
                intent2.putExtra("biz_chat_from_scene", 5);
                intent2.putExtra("uinserve_search_time_token", "" + es2.p.b());
                oq4.l.u(context, ".ui.bizchat.BizChatConversationUI", intent2, null);
            } else {
                u2 u2Var3 = (u2) n0.c(u2.class);
                String str4 = sVar.f221874s;
                ((xt.o) u2Var3).getClass();
                if (bu0.z.k(str4)) {
                    u2 u2Var4 = (u2) n0.c(u2.class);
                    String str5 = sVar.f221874s;
                    ((xt.o) u2Var4).getClass();
                    vj.o oVarB = bu0.z.b(str5);
                    String strI0 = oVarB == null ? null : oVarB.I0();
                    if (strI0 == null) {
                        strI0 = "";
                    }
                    Intent intent3 = new Intent();
                    intent3.putExtra("rawUrl", strI0);
                    intent3.putExtra("useJs", true);
                    StringBuilder sb10 = new StringBuilder("");
                    sVar2.getClass();
                    sb10.append(es2.p.f223688d);
                    intent3.putExtra("uinserve_search_id", sb10.toString());
                    StringBuilder sb11 = new StringBuilder("");
                    sVar2.getClass();
                    sb11.append(es2.p.f223687c);
                    intent3.putExtra("uinserve_search_session_id", sb11.toString());
                    intent3.putExtra("uinserve_search_time_token", "" + es2.p.b());
                    intent3.putExtra("srcUsername", sVar.f221874s);
                    intent3.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
                    intent3.addFlags(67108864);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
                } else {
                    Intent intent4 = new Intent();
                    intent4.putExtra("Chat_User", sVar.f221874s);
                    intent4.putExtra("finish_direct", true);
                    intent4.putExtra("specific_chat_from_scene", 3);
                    intent4.putExtra("preChatTYPE", 9);
                    intent4.putExtra("chat_from_scene", 5);
                    StringBuilder sb12 = new StringBuilder("");
                    sVar2.getClass();
                    sb12.append(es2.p.f223688d);
                    intent4.putExtra("uinserve_search_id", sb12.toString());
                    StringBuilder sb13 = new StringBuilder("");
                    sVar2.getClass();
                    sb13.append(es2.p.f223687c);
                    intent4.putExtra("uinserve_search_session_id", sb13.toString());
                    intent4.putExtra("uinserve_search_time_token", "" + es2.p.b());
                    intent4.putExtra("KOpenArticleSceneFromScene", 7);
                    oq4.l.u(context, ".ui.chatting.ChattingUI", intent4, null);
                }
            }
        }
        int i16 = sVar.f221872q.f233142b == 2097171 ? 34 : 5;
        x0 x0Var = (x0) n0.c(x0.class);
        String str6 = sVar.f221874s;
        ((s2) x0Var).getClass();
        n2.a(str6);
        es2.a0 a0Var = (es2.a0) n0.c(es2.a0.class);
        String str7 = sVar.f221874s;
        String string = sVar.f221876u.toString();
        String str8 = sVar.f221875t;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((i3) a0Var).aa(str7, string, str8, i16, ((ns2.g) c1VarA).Q3());
        ((i3) ((es2.a0) n0.c(es2.a0.class))).da(sVar);
        return true;
    }
}
