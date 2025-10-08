package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.vfs.w6;
import di5.l;
import h21.b5;
import h21.m3;
import hl.f;
import is4.a;
import ju0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import pe0.k;
import qy2.g;
import wt0.d0;
import wz4.c;
import yw0.p;
import zm4.d;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingAppBrandMvvmView extends MvvmView<b> {

    /* renamed from: f, reason: collision with root package name */
    public f f191819f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingAppBrandMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dyz, (ViewGroup) this, false);
        this.f191819f = new f(viewInflate);
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        String str;
        String strT;
        String strY;
        String strZ;
        b bVar = (b) pVar2;
        f fVar = this.f191819f;
        if (bVar == null || fVar == null) {
            return;
        }
        View view = fVar.f262606a;
        Context context = view.getContext();
        d dVar = bVar.f284145g;
        str = "";
        if (dVar == null || (strT = dVar.t()) == null) {
            strT = "";
        }
        b5 b5VarDa = ((m3) ((z4) n0.c(z4.class))).da(strT);
        String str2 = b5VarDa != null ? b5VarDa.field_nickname : bVar.f284144f;
        f0 f0Var = null;
        if (b5VarDa != null) {
            strY = b5VarDa.field_smallHeadURL;
        } else {
            d dVar2 = bVar.f284145g;
            strY = dVar2 != null ? dVar2.y() : null;
        }
        String str3 = bVar.f284142d;
        int iH = a.h(context, R.dimen.f36511cs);
        k kVar = new k(iH, iH);
        kVar.f326714d = 0.5f;
        kVar.f326715e = R.drawable.bhm;
        pe0.n0 n0Var = (pe0.n0) n0.c(pe0.n0.class);
        if (fVar.f262608c == null) {
            fVar.f262608c = (ImageView) view.findViewById(R.id.f39874sd4);
        }
        ImageView imageView = fVar.f262608c;
        o.f(imageView, "getAppBrandIconIv(...)");
        if (strY == null) {
            strY = "";
        }
        ((g) n0Var).aa(imageView, strY, kVar);
        k kVar2 = new k(a.b(context, 220), a.b(context, 176));
        l lVar = bVar.f284147i;
        if (lVar != null) {
            ImageView imageViewA = fVar.a();
            o.f(imageViewA, "getAppBrandCoverIv(...)");
            lVar.invoke(imageViewA);
        } else if (w6.k(bVar.f284143e)) {
            pe0.n0 n0Var2 = (pe0.n0) n0.c(pe0.n0.class);
            ImageView imageViewA2 = fVar.a();
            o.f(imageViewA2, "getAppBrandCoverIv(...)");
            String str4 = bVar.f284143e;
            ((g) n0Var2).da(imageViewA2, str4 != null ? str4 : "", kVar2);
        } else {
            d dVar3 = bVar.f284145g;
            if (x8.K0(dVar3 != null ? dVar3.z() : null)) {
                bn4.a aVar = bVar.f284146h;
                if (aVar != null) {
                    StringBuilder sb6 = new StringBuilder("appcoverthumbdown_");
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
                    hn.b.a(aVar2, fVar.a(), kVar2);
                }
            } else {
                wt0.b bVar2 = d0.f417016a;
                if (bVar2 != null) {
                    ImageView imageViewA3 = fVar.a();
                    d dVar4 = bVar.f284145g;
                    if (dVar4 != null && (strZ = dVar4.z()) != null) {
                        str = strZ;
                    }
                    bVar2.b(imageViewA3, str, null, null);
                }
            }
        }
        if (fVar.f262607b == null) {
            fVar.f262607b = (MMTextView) view.findViewById(R.id.f39836sd3);
        }
        fVar.f262607b.setText(str3);
        if (fVar.f262609d == null) {
            fVar.f262609d = (MMTextView) view.findViewById(R.id.f39913sd5);
        }
        fVar.f262609d.setText(str2);
        Integer numValueOf = Integer.valueOf(bVar.f284148m);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (fVar.f262610e == null) {
                fVar.f262610e = (LinearLayout) view.findViewById(R.id.cgi);
            }
            fVar.f262610e.setBackgroundResource(iIntValue);
        }
        View.OnClickListener onClickListener = bVar.f284149n;
        if (onClickListener != null) {
            view.setOnClickListener(onClickListener);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            view.setOnClickListener(new c(bVar, strT, context));
        }
    }

    public /* synthetic */ ChattingAppBrandMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingAppBrandMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
