package f54;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.textstatus.ui.TextStatusShowStatusCardUI;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import di5.q;
import e64.o0;
import h64.z0;
import ia0.f1;
import ja0.k0;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import qp4.m1;
import r53.i3;
import rg0.j1;
import rt.z;
import s54.u;
import x90.x;

/* loaded from: classes10.dex */
public final class j extends n {

    /* renamed from: g, reason: collision with root package name */
    public final q f226028g;

    public j(long j16, q qVar) {
        this.f226028g = qVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.czo;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String field_Description;
        z54.c item = (z54.c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        Context context = holder.f20431e;
        this.f226032f = context;
        b64.g gVar = item.f442005d;
        d3 d3VarN = gVar.V.length() > 0 ? ((u1) ((i3) j1.s(i3.class))).fa().n(gVar.V, true) : ((vx2.q) ((wx2.e) n0.c(wx2.e.class))).aa(gVar.field_HashUserName, 1);
        if (d3VarN == null || !d3VarN.u2()) {
            ((TextView) holder.n(R.id.oog)).setText(gVar.field_DisplayName);
            vu0.a.b().g(gVar.field_HeadImgUrl, (ImageView) holder.n(R.id.hke));
            holder.itemView.setOnClickListener(null);
        } else {
            TextView textView = (TextView) holder.n(R.id.oog);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(((w90.e) ((x) n0.c(x.class))).Ia(context, d3VarN.l2(), is4.a.h(context, R.dimen.f36708ia)));
            ImageSpan imageSpanYa = ((f1) ((k0) n0.c(k0.class))).ya(textView, d3VarN.h1(), s44.c.CONVERSATION_LIST, is4.a.h(context, R.dimen.f36708ia));
            if (imageSpanYa != null) {
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(imageSpanYa, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
            }
            textView.setText(spannableStringBuilder);
            ((w) ((z) n0.c(z.class))).aa((ImageView) holder.n(R.id.hke), d3VarN.h1());
            String str = gVar.field_TextStatusId;
            ((kq1.a) ((v) n0.c(v.class))).pe(holder.itemView, "textstatus_single_notif_cell");
            ((kq1.a) ((v) n0.c(v.class))).ae(holder.itemView, 8, 28809);
            HashMap map = new HashMap();
            map.put("textstatusid", str);
            map.put("status_interaction_type", 1);
            ((kq1.a) ((v) n0.c(v.class))).Xd(holder.itemView, map);
            holder.itemView.setOnClickListener(new h(str, item, this, holder));
        }
        holder.itemView.setOnLongClickListener(new i(this, holder, i16));
        ImageView imageView = (ImageView) holder.n(R.id.haq);
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.icons_outlined_like);
        gk.f(drawable, a3.f181960a.getResources().getColor(R.color.f35552f5));
        imageView.setImageDrawable(drawable);
        ((TextView) holder.n(R.id.oqb)).setText(m1.f(context, gVar.field_CreateTime * 1000, true));
        TextView textView2 = (TextView) holder.n(R.id.jue);
        String str2 = gVar.field_Description;
        if (str2 == null || str2.length() == 0) {
            p64.f fVarA = p64.i.a();
            o0 o0Var = new o0();
            byte[] bArr = gVar.field_TopicInfo;
            if (bArr != null) {
                o0Var.parseFrom(bArr);
            }
            field_Description = fVarA.m(o0Var);
        } else {
            field_Description = gVar.field_Description;
            o.f(field_Description, "field_Description");
        }
        x xVar = (x) n0.c(x.class);
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        textView2.setText(a0.j(context, field_Description, textSize));
        ImageView imageView2 = (ImageView) holder.n(R.id.f41870ho3);
        String str3 = gVar.field_thumbUrl;
        imageView2.setImageDrawable(null);
        if (!(str3 == null || wk5.n0.K(str3))) {
            u uVar = u.f352096a;
            o.f(context, "getContext(...)");
            o.d(str3);
            uVar.e(context, imageView2, str3, String.valueOf(gVar.hashCode()), (gVar.field_Option & 1) != 0, 1.0f);
        }
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.hyd);
        frameLayout.removeAllViews();
        o0 o0Var2 = new o0();
        byte[] bArr2 = gVar.field_TopicInfo;
        if (bArr2 != null) {
            o0Var2.parseFrom(bArr2);
        }
        String strD = n54.a.d(o0Var2);
        if (strD == null || wk5.n0.K(strD)) {
            return;
        }
        s44.o0 o0VarB = z0.f259495a.b(k.b(o0Var2));
        if (o0VarB != null) {
            o0VarB.m(gVar.field_TextStatusId, k.a(o0Var2));
        }
        if (o0VarB != null) {
            o0VarB.q(frameLayout);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }

    @Override // f54.n
    public void n(String userName, b64.f textStatusItem, String str) {
        o.g(userName, "userName");
        o.g(textStatusItem, "textStatusItem");
        m2.j("MicroMsg.TextStatus.CommentHistoryItemConvert", "goToShowTextStatusActivity: id:" + textStatusItem.field_StatusID + " userName:" + userName + " refCommentId:" + str, null);
        Context context = this.f226032f;
        if (context != null) {
            TextStatusShowStatusCardUI.f163754g.a(context, userName, textStatusItem);
        }
    }
}
