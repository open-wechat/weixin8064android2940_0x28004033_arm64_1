package f54;

import android.content.Context;
import android.content.Intent;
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
import com.tencent.mm.plugin.textstatus.ui.TextStatusShowStatusCardUI;
import com.tencent.mm.plugin.textstatus.ui.df;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.q;
import e64.o0;
import h64.z0;
import ia0.f1;
import ja0.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.x1;
import p53.u0;
import qp4.m1;
import rt.z;
import s54.u;
import x90.x;

/* loaded from: classes10.dex */
public final class c extends n {

    /* renamed from: g, reason: collision with root package name */
    public final q f226014g;

    public c(q qVar) {
        this.f226014g = qVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cyu;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String field_Description;
        int i18;
        int i19;
        b64.d dVar;
        z54.a item = (z54.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        holder.itemView.setOnLongClickListener(new a(this, holder, i16));
        Context context = holder.f20431e;
        this.f226032f = context;
        TextView textView = (TextView) holder.n(R.id.ols);
        b64.d dVar2 = item.f442002d;
        String str = dVar2.field_FromUserName;
        TextView textView2 = (TextView) holder.n(R.id.oog);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) x1.c(str));
        k0 k0Var = (k0) n0.c(k0.class);
        s44.c cVar2 = s44.c.CONVERSATION_LIST;
        Context context2 = holder.f20431e;
        ImageSpan imageSpanYa = ((f1) k0Var).ya(textView2, str, cVar2, is4.a.h(context2, R.dimen.f36708ia));
        if (imageSpanYa != null) {
            spannableStringBuilderAppend.append((CharSequence) " ");
            spannableStringBuilderAppend.setSpan(imageSpanYa, spannableStringBuilderAppend.length() - 1, spannableStringBuilderAppend.length(), 17);
        }
        textView2.setText(spannableStringBuilderAppend);
        ((w) ((z) n0.c(z.class))).aa((ImageView) holder.n(R.id.hke), str);
        if (textView != null) {
            textView.setText(dVar2.field_CommentContent);
        }
        h0 h0Var = new h0();
        h0Var.f292782d = dVar2.field_CommentId;
        String str2 = dVar2.field_TextStatusId;
        ((kq1.a) ((v) n0.c(v.class))).pe(holder.itemView, "textstatus_single_notif_cell");
        ((kq1.a) ((v) n0.c(v.class))).ae(holder.itemView, 8, 28809);
        HashMap map = new HashMap();
        map.put("textstatusid", str2);
        map.put("status_rootcommentid", dVar2.field_RootCommentId);
        map.put("status_commentid", h0Var.f292782d);
        map.put("status_interaction_type", 2);
        ((kq1.a) ((v) n0.c(v.class))).Xd(holder.itemView, map);
        holder.itemView.setOnClickListener(new b(item, h0Var, str2, this, context));
        ((TextView) holder.n(R.id.oqb)).setText(m1.f(context2, dVar2.field_CreateTime * 1000, true));
        TextView textView3 = (TextView) holder.n(R.id.jue);
        String str3 = dVar2.field_Description;
        if (str3 == null || str3.length() == 0) {
            p64.f fVarA = p64.i.a();
            o0 o0Var = new o0();
            byte[] bArr = dVar2.field_TopicInfo;
            if (bArr != null) {
                o0Var.parseFrom(bArr);
            }
            field_Description = fVarA.m(o0Var);
        } else {
            field_Description = dVar2.field_Description;
            o.f(field_Description, "field_Description");
        }
        x xVar = (x) n0.c(x.class);
        float textSize = textView3.getTextSize();
        ((w90.e) xVar).getClass();
        textView3.setText(a0.j(context2, field_Description, textSize));
        ImageView imageView = (ImageView) holder.n(R.id.f41870ho3);
        String str4 = dVar2.field_thumbUrl;
        imageView.setImageDrawable(null);
        if (str4 == null || wk5.n0.K(str4)) {
            i18 = 8;
            i19 = 1;
            dVar = dVar2;
        } else {
            u uVar = u.f352096a;
            o.d(context);
            o.d(str4);
            i18 = 8;
            i19 = 1;
            dVar = dVar2;
            uVar.e(context, imageView, str4, String.valueOf(dVar2.hashCode()), (dVar2.field_Option & 1) != 0, 1.0f);
        }
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.hyd);
        frameLayout.removeAllViews();
        o0 o0Var2 = new o0();
        byte[] bArr2 = dVar.field_TopicInfo;
        if (bArr2 != null) {
            o0Var2.parseFrom(bArr2);
        }
        String strD = n54.a.d(o0Var2);
        if (((strD == null || wk5.n0.K(strD)) ? i19 : 0) == 0) {
            s44.o0 o0VarB = z0.f259495a.b(k.b(o0Var2));
            if (o0VarB != null) {
                o0VarB.m(dVar.field_TextStatusId, k.a(o0Var2));
            }
            if (o0VarB != null) {
                o0VarB.q(frameLayout);
            }
            n54.a.d(o0Var2);
            Objects.toString(o0VarB);
        }
        TextView textView4 = (TextView) holder.n(R.id.olt);
        if (dVar.field_HasBeenDeleted == i19) {
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(i18);
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(i18);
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
            df dfVar = TextStatusShowStatusCardUI.f163754g;
            TextStatusShowStatusCardUI.f163755h = textStatusItem;
            TextStatusShowStatusCardUI.f163757m = str;
            TextStatusShowStatusCardUI.f163756i = userName;
            Intent intent = new Intent(context, (Class<?>) TextStatusShowStatusCardUI.class);
            intent.putExtra("KEY_ACTION", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusShowStatusCardUI$Companion", "startForShowComment", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusShowStatusCardUI$Companion", "startForShowComment", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
