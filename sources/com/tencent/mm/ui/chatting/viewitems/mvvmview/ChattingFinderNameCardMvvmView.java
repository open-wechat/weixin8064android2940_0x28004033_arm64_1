package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import dn4.d;
import hl.l;
import ju0.k;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import w90.e;
import x90.x;
import yw0.p;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderNameCardMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/k;", "Lhl/l;", "f", "Lhl/l;", "getHolder", "()Lhl/l;", "setHolder", "(Lhl/l;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingFinderNameCardMvvmView extends MvvmView<k> {

    /* renamed from: f, reason: from kotlin metadata */
    public l holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingFinderNameCardMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dz7, (ViewGroup) this, false);
        setHolder(new l(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        d dVar;
        k kVar = (k) pVar2;
        if (kVar == null || (dVar = kVar.f284226d) == null) {
            return;
        }
        p1 p1Var = p1.f319052a;
        fj0.d dVarA = p1Var.a();
        ((f5) n0.c(f5.class)).getClass();
        z3 z3Var = new z3(dVar.o(), f40.f119622f);
        l holder = getHolder();
        if (holder.f262759b == null) {
            holder.f262759b = (ImageView) holder.f262758a.findViewById(R.id.e_f);
        }
        ImageView imageView = holder.f262759b;
        o.f(imageView, "getFinderAvatarIv(...)");
        dVarA.c(z3Var, imageView, p1Var.h(o1.f319034p));
        l holder2 = getHolder();
        if (holder2.f262763f == null) {
            holder2.f262763f = (TextView) holder2.f262758a.findViewById(R.id.fux);
        }
        TextView textView = holder2.f262763f;
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        String nickname = dVar.getNickname();
        ((e) xVar).getClass();
        textView.setText(a0.i(context, nickname));
        int iK = dVar.k();
        if (iK > 0) {
            getHolder().a().setVisibility(0);
            if (iK == 1) {
                String authIconUrl = dVar.getAuthIconUrl();
                if (authIconUrl == null || authIconUrl.length() == 0) {
                    getHolder().a().setImageDrawable(gk.e(getContext(), R.raw.icons_filled_star_identify, getContext().getResources().getColor(R.color.a7)));
                } else {
                    fj0.d dVarE = p1Var.e();
                    ((f5) n0.c(f5.class)).getClass();
                    z3 z3Var2 = new z3(dVar.getAuthIconUrl(), f40.f119621e);
                    ImageView imageViewA = getHolder().a();
                    o.f(imageViewA, "getFinderJobIcon(...)");
                    dVarE.c(z3Var2, imageViewA, p1Var.h(o1.C));
                }
            } else if (iK == 2) {
                getHolder().a().setImageResource(R.raw.icons_filled_star_identify_enterprise);
            } else if (iK == 100) {
                getHolder().a().setVisibility(8);
            }
        } else {
            getHolder().a().setVisibility(8);
        }
        if (iK != 1 || x8.K0(dVar.m())) {
            getHolder().b().setVisibility(8);
        } else {
            getHolder().b().setVisibility(0);
            getHolder().b().setText(dVar.m());
        }
        Integer numValueOf = Integer.valueOf(kVar.f284227e);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            l holder3 = getHolder();
            if (holder3.f262760c == null) {
                holder3.f262760c = (LinearLayout) holder3.f262758a.findViewById(R.id.cgi);
            }
            holder3.f262760c.setBackgroundResource(iIntValue);
        }
        View.OnClickListener onClickListener = kVar.f284228f;
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
    }

    public final l getHolder() {
        l lVar = this.holder;
        if (lVar != null) {
            return lVar;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(l lVar) {
        o.g(lVar, "<set-?>");
        this.holder = lVar;
    }

    public /* synthetic */ ChattingFinderNameCardMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingFinderNameCardMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
