package x92;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import di5.p;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.n;
import qb2.dd;
import qb2.e4;
import wq4.na4;
import y92.h0;
import zd2.d4;
import zd2.x0;

/* loaded from: classes3.dex */
public final class l extends h {
    public boolean A;
    public final h0 B;

    /* renamed from: w, reason: collision with root package name */
    public int f421604w;

    /* renamed from: x, reason: collision with root package name */
    public int f421605x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f421606y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f421607z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, n92.c pluginAbility, p dismiss) {
        super(context, pluginAbility, dismiss);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(dismiss, "dismiss");
        View view = this.f421592n;
        if (view == null) {
            o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.qrj);
        o.f(viewFindViewById, "findViewById(...)");
        this.B = new h0(viewFindViewById, pluginAbility, new i(this));
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            View view2 = this.f421592n;
            if (view2 != null) {
                layoutParams.height = (nk.b(view2.getContext()).y * 2) / 3;
            } else {
                o.o("rootView");
                throw null;
            }
        }
    }

    @Override // x92.h
    public void A() {
        ((y92.h) ((n) this.f421599u).getValue()).x(this.f421605x);
    }

    @Override // x92.h
    public void B() throws Resources.NotFoundException {
        ((p92.e) ((n) this.f421600v).getValue()).w(((d4) this.f421589h.m().a(d4.class)).T.f405536e, this.f421605x);
    }

    @Override // x92.h
    public void C() {
        int i16 = (int) ((d4) this.f421589h.m().a(d4.class)).T.f405535d;
        this.f421604w = i16;
        this.f421605x = i16;
        super.C();
        this.f421606y = false;
        this.f421607z = false;
        this.A = false;
        D();
    }

    public final void D() {
        TextView textView;
        boolean z16 = this.f421606y;
        View view = this.f111734f;
        if (z16 || this.f421607z || this.A) {
            textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35335f));
                textView.setEnabled(true);
                return;
            }
            return;
        }
        textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
            textView.setEnabled(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        return e();
    }

    @Override // x92.h, com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dko;
    }

    @Override // x92.h, com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        this.B.h();
        super.r();
        View view = this.f421592n;
        if (view == null) {
            o.o("rootView");
            throw null;
        }
        NestedScrollView nestedScrollView = view instanceof NestedScrollView ? (NestedScrollView) view : null;
        if (nestedScrollView != null) {
            nestedScrollView.scrollTo(0, 0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        n92.c cVar;
        this.f421598t = false;
        h0 h0Var = this.B;
        if (h0Var.i()) {
            a();
            StringBuilder sb6 = new StringBuilder("onMicSettingSet openMicSettingFlag: ");
            sb6.append(this.f421604w);
            sb6.append(" newMicSettingFlag: ");
            sb6.append(this.f421605x);
            sb6.append(" isMicWayChange: ");
            sb6.append(this.f421607z);
            sb6.append(" isMicConditionChange: ");
            sb6.append(this.A);
            sb6.append(" isMicModeChange: ");
            sb6.append(this.f421606y);
            sb6.append(" focusUserId: ");
            sb6.append(h0Var.f433045u);
            sb6.append(" clickMicMode: ");
            sb6.append(h0Var.f433047w);
            sb6.append(" isOpenFocus: ");
            MMSwitchBtn mMSwitchBtn = h0Var.f433042r;
            sb6.append(mMSwitchBtn.f197967x);
            sb6.append(" anchorSeatPos: ");
            ma2.b bVar = h0Var.B;
            sb6.append(bVar.f303690f);
            sb6.append(' ');
            m2.j(this.f421591m, sb6.toString(), null);
            int i16 = this.f421604w;
            int i17 = this.f421605x;
            n92.c cVar2 = this.f421589h;
            if (i16 != i17) {
                this.f421604w = i17;
                ((d4) cVar2.m().a(d4.class)).T.f405535d = this.f421605x;
            }
            if (this.A) {
                v.V(new j(this));
            }
            cVar2.k(this.f421604w);
            ((d4) cVar2.m().a(d4.class)).T.f405539h = mMSwitchBtn.f197967x;
            dd ddVarP = cVar2.p();
            if (ddVarP != null) {
                cVar = cVar2;
                ((e4) ddVarP).l0(((x0) cVar2.m().a(x0.class)).f444317q.getLong(0), ((x0) cVar2.m().a(x0.class)).f444313m, this.f421604w, h0Var.f433045u, ((d4) cVar2.m().a(d4.class)).T.f405538g, ((d4) cVar2.m().a(d4.class)).T.f405539h, ((d4) cVar2.m().a(d4.class)).T.f405540i, new k(this));
            } else {
                cVar = cVar2;
            }
            if (this.f421606y) {
                aj0.c cVarL = cVar.l();
                aj0.b bVar2 = aj0.b.B4;
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_FINDER_LIVE_FORCE_USER_ID", h0Var.f433045u);
                bundle.putInt("PARAM_FINDER_LIVE_MIC_MODE", h0Var.f433047w);
                bundle.putInt("PARAM_FINDER_LIVE_MIC_ANCHOR_POSITION", bVar.f303690f);
                cVarL.statusChange(bVar2, bundle);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws Resources.NotFoundException {
        super.u();
        n92.c cVar = this.f421589h;
        na4 na4Var = ((d4) cVar.m().a(d4.class)).T;
        Object value = ((d4) cVar.m().a(d4.class)).B.getValue();
        if (na4Var == null || value == null) {
            return;
        }
        l92.c cVar2 = (l92.c) value;
        l92.c cVarA = cVar2.a();
        if (na4Var.f405539h) {
            if (cVar2.f296819c == 0) {
                cVarA.f296819c = 1;
            }
            if (cVar2.f296819c == 2) {
                cVarA.f296819c = 3;
            }
        }
        this.B.j(na4Var, cVarA, this.f421605x);
    }

    @Override // x92.h
    public String w() {
        return "NormalMoreActionWidget";
    }

    @Override // x92.h
    public void x(int i16) {
        this.f421605x = i16;
        k4 k4Var = k4.f304092a;
        long j16 = i16;
        this.A = (k4Var.x2((long) this.f421604w) == k4Var.x2(j16) && k4Var.y2((long) this.f421604w) == k4Var.y2(j16) && k4Var.w2((long) this.f421604w) == k4Var.w2(j16) && k4Var.z2((long) this.f421604w) == k4Var.z2(j16)) ? false : true;
        D();
    }

    @Override // x92.h
    public void y(int i16) {
        this.f421605x = i16;
        this.f421607z = v.y(this.f421604w, 16) != v.y(i16, 16);
        D();
    }
}
