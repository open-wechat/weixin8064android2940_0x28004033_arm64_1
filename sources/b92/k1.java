package b92;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import md2.k4;
import wq4.th1;

/* loaded from: classes14.dex */
public final class k1 extends a {

    /* renamed from: c, reason: collision with root package name */
    public final y f13313c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13314d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13315e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f13316f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f13317g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f13318h;

    /* renamed from: i, reason: collision with root package name */
    public final RipperAnimateView f13319i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f13320j;

    /* renamed from: k, reason: collision with root package name */
    public ae2.a0 f13321k;

    /* renamed from: l, reason: collision with root package name */
    public String f13322l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Context context, y service, boolean z16) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(service, "service");
        this.f13313c = service;
        this.f13314d = z16;
        this.f13315e = "KtvOutPreviewWidget_" + hashCode();
        this.f13316f = (ImageView) this.f13216b.findViewById(R.id.qrn);
        this.f13317g = (TextView) this.f13216b.findViewById(R.id.s7a);
        this.f13318h = (WeImageView) this.f13216b.findViewById(R.id.nh8);
        this.f13319i = (RipperAnimateView) this.f13216b.findViewById(R.id.qxy);
    }

    @Override // b92.a
    public int a() {
        return R.layout.dri;
    }

    @Override // b92.a
    public void c(ae2.a0 singState) {
        kotlin.jvm.internal.o.g(singState, "singState");
        this.f13321k = singState;
        y yVar = this.f13313c;
        this.f13319i.b(yVar.b());
        yVar.a(new i1(this));
        if (this.f13314d) {
            k4 k4Var = k4.f304092a;
            View view = this.f13216b;
            kotlin.jvm.internal.o.f(view, "<get-view>(...)");
            k4Var.l(view, yVar.c());
        }
        boolean z16 = singState instanceof ae2.t;
        Context context = this.f13215a;
        TextView textView = this.f13317g;
        if (z16) {
            h(false);
            textView.setText(context.getResources().getString(R.string.mjj));
            i(null);
            return;
        }
        if (singState instanceof ae2.v) {
            h(true);
            textView.setText(context.getResources().getString(R.string.mjl));
            ae2.m mVar = ((ae2.v) singState).f2687a;
            g(mVar.f2661b);
            i(mVar.f2660a);
            return;
        }
        if (singState instanceof ae2.b0) {
            h(true);
            textView.setText(context.getResources().getString(R.string.mjl));
            ae2.m mVar2 = ((ae2.b0) singState).f2585a;
            g(mVar2.f2661b);
            i(mVar2.f2660a);
            return;
        }
        if (singState instanceof ae2.z) {
            h(true);
            textView.setText(context.getResources().getString(R.string.mjk));
            ae2.m mVar3 = ((ae2.z) singState).f2696a;
            g(mVar3.f2661b);
            i(mVar3.f2660a);
        }
    }

    public final void f(boolean z16) {
        if (this.f13321k instanceof ae2.t) {
            return;
        }
        if (kotlin.jvm.internal.o.b(this.f13320j, Boolean.valueOf(z16)) && this.f13319i.c() == z16) {
            return;
        }
        ah0.v.V(new j1(this, z16));
    }

    public final void g(th1 th1Var) {
        FinderContact finderContact;
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return;
        }
        ImageView avatar = this.f13316f;
        kotlin.jvm.internal.o.f(avatar, "avatar");
        b(avatar, finderContact);
        boolean zL3 = d3.L3(finderContact.getUsername());
        RipperAnimateView ripperAnimateView = this.f13319i;
        if (zL3) {
            if (ripperAnimateView != null) {
                ripperAnimateView.setAnimateMode(ua2.e.f371652d);
            }
        } else if (ripperAnimateView != null) {
            ripperAnimateView.setAnimateMode(ua2.e.f371653e);
        }
    }

    public final void h(boolean z16) {
        ImageView imageView = this.f13316f;
        WeImageView weImageView = this.f13318h;
        if (z16) {
            imageView.setVisibility(0);
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(0);
            imageView.setVisibility(8);
            this.f13319i.setVisibility(8);
        }
    }

    public final void i(String str) {
        if (kotlin.jvm.internal.o.b(this.f13322l, str)) {
            return;
        }
        this.f13322l = str;
        m2.j(this.f13315e, "currSingerUserId: " + str, null);
    }
}
