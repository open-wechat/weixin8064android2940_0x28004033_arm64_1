package com.tencent.mm.plugin.ting.uic;

import android.app.Activity;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import b94.b1;
import b94.c1;
import b94.v0;
import com.tencent.mm.R;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.pigeon.ting.TingWecoinSubscribeResult;
import com.tencent.pigeon.ting.TingWecoinSubscribeStatus;
import gf5.d00;
import gf5.dz;
import java.util.HashMap;
import urgen.ur_0025.UR_B0D8;
import vj.fa;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class j0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164800d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f164801e;

    /* renamed from: f, reason: collision with root package name */
    public TingMemberShipSubscribeRequest f164802f;

    /* renamed from: g, reason: collision with root package name */
    public ga f164803g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f164804h;

    /* renamed from: i, reason: collision with root package name */
    public TingWecoinSubscribeResult f164805i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f164806m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f164807n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164800d = oh5.h.a(i0.f164799d);
    }

    public static final void B3(j0 j0Var, TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, ga gaVar, di5.l lVar) throws Resources.NotFoundException {
        j0Var.f164802f = tingMemberShipSubscribeRequest;
        j0Var.f164803g = gaVar;
        int iOrdinal = gaVar.f383073a.ordinal();
        TingWecoinSubscribeStatus tingWecoinSubscribeStatus = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? TingWecoinSubscribeStatus.NONE : TingWecoinSubscribeStatus.CANCEL : TingWecoinSubscribeStatus.FAIL : TingWecoinSubscribeStatus.SUCCEED;
        long jOrdinal = tingWecoinSubscribeStatus.ordinal();
        d00 d00Var = gaVar.f383076d;
        byte[] byteArray = d00Var != null ? d00Var.toByteArray() : null;
        dz dzVar = gaVar.f383075c;
        TingWecoinSubscribeResult tingWecoinSubscribeResult = new TingWecoinSubscribeResult(jOrdinal, byteArray, dzVar != null ? dzVar.toByteArray() : null);
        StringBuilder sb6 = new StringBuilder("onMembershipSubscribeResult isSubscribe: ");
        d00 d00Var2 = gaVar.f383076d;
        sb6.append(d00Var2 != null ? Boolean.valueOf(d00Var2.f239140g) : null);
        sb6.append(", status: ");
        sb6.append(tingWecoinSubscribeStatus);
        m2.j("MicroMsg.TingMembershipUIC", sb6.toString(), null);
        boolean z16 = gaVar.f383077e;
        ia iaVar = gaVar.f383073a;
        if (z16) {
            if (iaVar == ia.f383105e) {
                j0Var.f164806m = true;
                j0Var.f164805i = tingWecoinSubscribeResult;
                j0Var.f164804h = lVar;
                return;
            } else {
                if (lVar != null) {
                    lVar.invoke(tingWecoinSubscribeResult);
                }
                j0Var.D3();
                return;
            }
        }
        if (iaVar == ia.f383105e) {
            if (tingMemberShipSubscribeRequest != null && tingMemberShipSubscribeRequest.f50565f) {
                v74.z zVar = (v74.z) ((oh5.n) j0Var.f164800d).getValue();
                Activity context = j0Var.getContext();
                dz dzVar2 = gaVar.f383075c;
                zVar.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                if (dzVar2 != null) {
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(R.raw.checkbox_selected);
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36535df);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(dimensionPixelSize, dimensionPixelSize);
                    marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36520d1);
                    marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36506cn);
                    imageView.setLayoutParams(marginLayoutParams);
                    v74.z.c(zVar, context, dzVar2, null, imageView, null, 0, v74.l.f380058d, v74.m.f380059d, v74.n.f380060d, null, 560, null);
                }
            }
        }
        j0Var.C3(tingMemberShipSubscribeRequest, gaVar);
        if (lVar != null) {
            lVar.invoke(tingWecoinSubscribeResult);
        }
        j0Var.D3();
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void C3(TingMemberShipSubscribeRequest request, ga gaVar) {
        fa faVar;
        if (request != null && request.f50567h == 2100) {
            gaVar.getClass();
            if (!(gaVar.f383073a == ia.f383105e) || (faVar = gaVar.f383074b) == null) {
                return;
            }
            kotlin.jvm.internal.o.g(request, "request");
            HashMap map = new HashMap();
            map.put("buy_vip_session", request.f50566g);
            map.put("open_type", Integer.valueOf(faVar.f383059d));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("tyt_open_vip_succ", null, map, 5, false);
        }
    }

    public final void D3() {
        this.f164802f = null;
        this.f164803g = null;
        this.f164806m = false;
        this.f164801e = false;
        this.f164804h = null;
        this.f164805i = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.TingMembershipUIC", "handleOnDestroy", null);
        D3();
        this.f164807n = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j("MicroMsg.TingMembershipUIC", "handleOnResume needCheckMembershipStatus: " + this.f164806m + ", hasCheckMembershipStatus: " + this.f164801e, null);
        if (this.f164806m && !this.f164801e) {
            this.f164801e = true;
            v74.z zVar = (v74.z) ((oh5.n) this.f164800d).getValue();
            Activity context = getContext();
            f0 f0Var = new f0(this);
            zVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            b1 b1Var = (b1) ((oh5.n) zVar.f380090a).getValue();
            if (b1Var != null) {
                v74.c cVar = new v74.c(true, false, zVar, context, f0Var);
                v0 v0Var = new v0();
                v0Var.f13522i = cVar;
                UR_B0D8.UR_2A8C(((c1) b1Var).getCppPointer(), true, v0Var);
            }
        }
    }
}
