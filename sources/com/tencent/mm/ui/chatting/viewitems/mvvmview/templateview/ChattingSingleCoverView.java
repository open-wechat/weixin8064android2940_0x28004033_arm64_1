package com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bv4.m;
import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.ChattingSourceLineView;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.StretchFrameLayout;
import ct4.z;
import di5.l;
import hl.r;
import hn.b;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lu0.d;
import pe0.h;
import pe0.j;
import pe0.k;
import pe0.n0;
import qy2.g;
import s65.s5;
import yw0.p;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/templateview/ChattingSingleCoverView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Llu0/d;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingSingleCoverView extends MvvmView<d> {

    /* renamed from: f, reason: collision with root package name */
    public r f191840f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingSingleCoverView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e0b, (ViewGroup) this, false);
        this.f191840f = new r(viewInflate);
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        d dVar = (d) pVar2;
        if (dVar == null) {
            return;
        }
        r rVar = this.f191840f;
        if (rVar == null) {
            o.o("holder");
            throw null;
        }
        if (rVar.f262892d == null) {
            rVar.f262892d = (MMTextView) rVar.f262889a.findViewById(R.id.odf);
        }
        rVar.f262892d.setText(dVar.f300569d);
        r rVar2 = this.f191840f;
        if (rVar2 == null) {
            o.o("holder");
            throw null;
        }
        if (rVar2.f262890b == null) {
            rVar2.f262890b = (MMTextView) rVar2.f262889a.findViewById(R.id.cut);
        }
        rVar2.f262890b.setText(dVar.f300570e);
        r rVar3 = this.f191840f;
        if (rVar3 == null) {
            o.o("holder");
            throw null;
        }
        if (rVar3.f262892d == null) {
            rVar3.f262892d = (MMTextView) rVar3.f262889a.findViewById(R.id.odf);
        }
        rVar3.f262892d.setTextColor(getContext().getResources().getColor(R.color.FG_0));
        r rVar4 = this.f191840f;
        if (rVar4 == null) {
            o.o("holder");
            throw null;
        }
        if (rVar4.f262890b == null) {
            rVar4.f262890b = (MMTextView) rVar4.f262889a.findViewById(R.id.cut);
        }
        rVar4.f262890b.setTextColor(getContext().getResources().getColor(R.color.t_));
        r rVar5 = this.f191840f;
        if (rVar5 == null) {
            o.o("holder");
            throw null;
        }
        if (rVar5.f262893e == null) {
            rVar5.f262893e = (ChattingSourceLineView) rVar5.f262889a.findViewById(R.id.txz);
        }
        rVar5.f262893e.setViewModel(dVar.f300577o);
        int iH = a.h(getContext(), R.dimen.f36535df);
        k kVar = new k(iH, iH);
        kVar.f326715e = 0;
        kVar.f326716f = null;
        kVar.f326717g = dVar.f300572g;
        Integer numValueOf = Integer.valueOf(dVar.f300571f);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setBackgroundResource(numValueOf.intValue());
        }
        l lVar = dVar.f300576n;
        if (lVar != null) {
            r rVar6 = this.f191840f;
            if (rVar6 == null) {
                o.o("holder");
                throw null;
            }
            MMImageView mMImageViewA = rVar6.a();
            o.f(mMImageViewA, "getThumbIv(...)");
            lVar.invoke(mMImageViewA);
        } else {
            if (w6.k(dVar.f300573h)) {
                n0 n0Var = (n0) bv4.n0.c(n0.class);
                r rVar7 = this.f191840f;
                if (rVar7 == null) {
                    o.o("holder");
                    throw null;
                }
                MMImageView mMImageViewA2 = rVar7.a();
                o.f(mMImageViewA2, "getThumbIv(...)");
                String str = dVar.f300573h;
                ((g) n0Var).da(mMImageViewA2, str != null ? str : "", kVar);
            } else {
                String str2 = dVar.f300574i;
                if (str2 == null || wk5.n0.K(str2)) {
                    bn4.a aVar = dVar.f300575m;
                    if (aVar != null) {
                        StringBuilder sb6 = new StringBuilder("tempcover_");
                        String strR = aVar.r();
                        if (!Boolean.valueOf(strR.length() > 0).booleanValue()) {
                            strR = null;
                        }
                        if (strR == null) {
                            strR = aVar.A();
                        }
                        sb6.append(strR);
                        iu0.a aVar2 = new iu0.a(sb6.toString());
                        if (x8.K0(aVar.A())) {
                            aVar2.a(aVar.k());
                            aVar2.c(aVar.r());
                            aVar2.b(aVar.p());
                            aVar2.f272436d = 3;
                        } else {
                            aVar2.a(aVar.x());
                            aVar2.c(aVar.A());
                            aVar2.b(aVar.z());
                            String strW = aVar.w();
                            o.g(strW, "<set-?>");
                            aVar2.f272443k = strW;
                            aVar2.f272436d = 19;
                        }
                        r rVar8 = this.f191840f;
                        if (rVar8 == null) {
                            o.o("holder");
                            throw null;
                        }
                        b.a(aVar2, rVar8.a(), kVar);
                    }
                } else {
                    String str3 = dVar.f300574i;
                    h hVar = new h(str3 != null ? str3 : "");
                    String strGa = ((g) ((n0) bv4.n0.c(n0.class))).ga(hVar, kVar);
                    m mVarC = bv4.n0.c(n0.class);
                    o.f(mVarC, "getService(...)");
                    n0 n0Var2 = (n0) mVarC;
                    r rVar9 = this.f191840f;
                    if (rVar9 == null) {
                        o.o("holder");
                        throw null;
                    }
                    z zVarBb = n0.bb(n0Var2, strGa, kVar, rVar9.a(), null, 8, null);
                    zVarBb.l("Common_HttpParams", hVar);
                    j.b(((g) ((n0) bv4.n0.c(n0.class))).sa(), zVarBb, null, 2, null);
                }
            }
        }
        r rVar10 = this.f191840f;
        if (rVar10 == null) {
            o.o("holder");
            throw null;
        }
        if (rVar10.f262891c == null) {
            rVar10.f262891c = (StretchFrameLayout) rVar10.f262889a.findViewById(R.id.root_view);
        }
        rVar10.f262891c.setLayoutConfig(new s5(5.0d, 0.0d, 0, 6, null));
        View.OnClickListener onClickListener = dVar.f300578p;
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
    }

    public /* synthetic */ ChattingSingleCoverView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingSingleCoverView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
