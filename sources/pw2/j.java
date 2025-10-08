package pw2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.tools.tb;
import java.util.LinkedList;
import org.json.JSONException;
import qp4.m1;
import r53.i3;

/* loaded from: classes9.dex */
public final class j extends c2 implements p0 {

    /* renamed from: d */
    public final s f331293d = new s(this);

    /* renamed from: e */
    public final a f331294e = new a(this);

    /* renamed from: f */
    public final s0 f331295f = new s0(this);

    /* renamed from: g */
    public final LinkedList f331296g = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f331296g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        CharSequence charSequenceI;
        b holder = (b) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        s sVar = this.f331293d;
        sVar.getClass();
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        Object obj = ((j) sVar.f331330a).f331296g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        iw2.i iVar = (iw2.i) obj;
        q5.a aVar = holder.f20433g;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.databinding.GamelifeConversationNormalItemBinding");
        jw2.b bVar = (jw2.b) aVar;
        holder.f20435i = iVar;
        itemView.setBackgroundResource(R.drawable.q2);
        bVar.f284435d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        i8 i8VarB6 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().b6(iVar.field_sessionId);
        TextView textView = bVar.f284435d;
        if (i8VarB6 != null && i8VarB6.S0() == 5) {
            Drawable drawable = itemView.getContext().getResources().getDrawable(R.raw.msg_state_failed);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            } else {
                drawable = null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        Context context = a3.f181960a;
        if ((iVar.field_digestFlag & 1) > 0) {
            iVar.field_digestPrefix = is4.a.r(context, R.string.fqa);
            iVar.field_digestFlag = 0L;
        }
        String str = iVar.field_digestPrefix;
        if (str == null || str.length() == 0) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = iVar.field_digest;
            ((w90.e) xVar).getClass();
            charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(iVar.field_digestPrefix);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(is4.a.d(context, R.color.ac)), 0, spannableStringBuilder.length(), 33);
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ");
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str3 = iVar.field_digest;
            ((w90.e) xVar2).getClass();
            spannableStringBuilderAppend.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
            charSequenceI = spannableStringBuilder;
        }
        textView.setText(charSequenceI);
        bVar.f284439h.setText(String.valueOf(m1.f(itemView.getContext(), iVar.field_updateTime, true)));
        TextView textView2 = bVar.f284441j;
        textView2.setVisibility(8);
        int i17 = iVar.field_unReadCount > 0 ? 0 : 8;
        TextView textView3 = bVar.f284440i;
        textView3.setVisibility(i17);
        int i18 = iVar.field_unReadCount;
        textView3.setText(i18 > 99 ? "..." : String.valueOf(i18));
        textView3.setBackgroundResource(tb.b(itemView.getContext(), iVar.field_unReadCount));
        boolean zD0 = iVar.D0();
        ImageView imageView = bVar.f284433b;
        TextView textView4 = bVar.f284434c;
        if (!zD0) {
            itemView.setOnClickListener(new q(sVar, iVar, i16, holder, itemView));
            itemView.setOnLongClickListener(new r(sVar, iVar, i16, holder, itemView));
            textView4.setText(iVar.G);
            x05.a.a(imageView, iVar.field_sessionId);
            return;
        }
        View view = holder.itemView;
        textView3.setVisibility(8);
        int i19 = iVar.field_unReadCount;
        textView2.setVisibility((i19 == Integer.MAX_VALUE || i19 == 0) ? 8 : 0);
        imageView.setImageResource(R.drawable.af_);
        textView4.setText(is4.a.r(view.getContext(), R.string.fqe));
        view.setOnClickListener(new o(iVar, sVar, i16, view));
        view.setOnLongClickListener(new p(sVar, iVar, i16, holder, view));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f331293d.getClass();
        jw2.b bVarA = jw2.b.a(ad.b(parent.getContext()), parent, false);
        LinearLayout linearLayout = bVarA.f284432a;
        kotlin.jvm.internal.o.f(linearLayout, "getRoot(...)");
        return new b(linearLayout, bVarA);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) throws JSONException {
        b holder = (b) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        iw2.i iVar = (iw2.i) holder.f20435i;
        if (iVar != null) {
            int adapterPosition = holder.getAdapterPosition();
            boolean zD0 = iVar.D0();
            com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
            if (zD0) {
                int i16 = adapterPosition + 1;
                int iV = v();
                String field_sessionId = iVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                dVar.e(i16, 1L, iV, field_sessionId, 0L, "", 0L, "", iVar.y0(), nw2.a.f314870a, (1024 & 1024) != 0 ? null : null);
                return;
            }
            hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(iVar.field_selfUserName);
            if (mVarGa != null) {
                int i17 = adapterPosition + 1;
                int iV2 = v();
                String field_sessionId2 = iVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
                long j16 = mVarGa.field_accountType;
                String field_selfUserName = iVar.field_selfUserName;
                kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
                hw2.m mVar = iVar.F;
                kotlin.jvm.internal.o.d(mVar);
                long j17 = mVar.field_accountType;
                String field_talker = iVar.field_talker;
                kotlin.jvm.internal.o.f(field_talker, "field_talker");
                dVar.e(i17, 1L, iV2, field_sessionId2, j16, field_selfUserName, j17, field_talker, iVar.y0(), nw2.a.f314870a, (1024 & 1024) != 0 ? null : null);
            }
        }
    }

    public int v() {
        return this.f331296g.size();
    }
}
