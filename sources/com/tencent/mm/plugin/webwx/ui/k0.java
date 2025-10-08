package com.tencent.mm.plugin.webwx.ui;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.progress.MMProgressWheel;
import nt0.n8;
import nt0.w1;
import rg0.j1;

/* loaded from: classes7.dex */
public final class k0 extends h3 {
    public final RelativeLayout A;
    public final TextView B;
    public final RelativeLayout C;
    public final CheckBox D;
    public final RelativeLayout E;
    public final CheckBox F;
    public final View G;
    public final View H;
    public Animator I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f177828J;
    public boolean K;

    /* renamed from: d, reason: collision with root package name */
    public final Context f177829d;

    /* renamed from: e, reason: collision with root package name */
    public final r f177830e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f177831f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f177832g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f177833h;

    /* renamed from: i, reason: collision with root package name */
    public final RelativeLayout f177834i;

    /* renamed from: m, reason: collision with root package name */
    public final WeImageView f177835m;

    /* renamed from: n, reason: collision with root package name */
    public final RelativeLayout f177836n;

    /* renamed from: o, reason: collision with root package name */
    public final RelativeLayout f177837o;

    /* renamed from: p, reason: collision with root package name */
    public final View f177838p;

    /* renamed from: q, reason: collision with root package name */
    public final View f177839q;

    /* renamed from: r, reason: collision with root package name */
    public final RelativeLayout f177840r;

    /* renamed from: s, reason: collision with root package name */
    public final WeImageView f177841s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f177842t;

    /* renamed from: u, reason: collision with root package name */
    public final RelativeLayout f177843u;

    /* renamed from: v, reason: collision with root package name */
    public final WeImageView f177844v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f177845w;

    /* renamed from: x, reason: collision with root package name */
    public final MMProgressWheel f177846x;

    /* renamed from: y, reason: collision with root package name */
    public final LinearLayout f177847y;

    /* renamed from: z, reason: collision with root package name */
    public final RelativeLayout f177848z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, View itemView, r rVar) {
        super(itemView);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f177829d = context;
        this.f177830e = rVar;
        this.f177831f = (RelativeLayout) itemView.findViewById(R.id.f40688cx0);
        this.f177832g = (WeImageView) itemView.findViewById(R.id.nhu);
        this.f177833h = (TextView) itemView.findViewById(R.id.nhq);
        this.f177834i = (RelativeLayout) itemView.findViewById(R.id.gzt);
        this.f177835m = (WeImageView) itemView.findViewById(R.id.msc);
        this.f177836n = (RelativeLayout) itemView.findViewById(R.id.cwy);
        this.f177837o = (RelativeLayout) itemView.findViewById(R.id.cwz);
        this.f177838p = itemView.findViewById(R.id.f40692cx3);
        this.f177839q = itemView.findViewById(R.id.byw);
        this.f177840r = (RelativeLayout) itemView.findViewById(R.id.cwv);
        this.f177841s = (WeImageView) itemView.findViewById(R.id.h7d);
        this.f177842t = (LinearLayout) itemView.findViewById(R.id.f42104io2);
        this.f177843u = (RelativeLayout) itemView.findViewById(R.id.f40693cx4);
        this.f177844v = (WeImageView) itemView.findViewById(R.id.h76);
        this.f177845w = (TextView) itemView.findViewById(R.id.cx5);
        this.f177846x = (MMProgressWheel) itemView.findViewById(R.id.cx6);
        this.f177847y = (LinearLayout) itemView.findViewById(R.id.cwx);
        this.f177848z = (RelativeLayout) itemView.findViewById(R.id.cww);
        this.A = (RelativeLayout) itemView.findViewById(R.id.cx8);
        this.B = (TextView) itemView.findViewById(R.id.cx7);
        this.C = (RelativeLayout) itemView.findViewById(R.id.a9j);
        this.D = (CheckBox) itemView.findViewById(R.id.a9h);
        this.E = (RelativeLayout) itemView.findViewById(R.id.rsg);
        this.F = (CheckBox) itemView.findViewById(R.id.rsf);
        this.G = itemView.findViewById(R.id.f41707h05);
        this.H = itemView.findViewById(R.id.h06);
    }

    public static final boolean h(k0 k0Var, q53.k kVar) {
        k0Var.getClass();
        if (!j1.a()) {
            return false;
        }
        boolean z16 = !k0Var.f177828J;
        k0Var.f177828J = z16;
        k0Var.i(z16);
        int iP = w1.p();
        int i16 = k0Var.f177828J ? iP | 8192 : iP & (-8193);
        ho.l.p(i16);
        n8.b().q().w(40, Integer.valueOf(i16));
        r rVar = k0Var.f177830e;
        if (rVar != null) {
            ((LoginDeviceListUI) rVar).f177790e = true;
        }
        k0Var.k(kVar);
        if (rVar != null) {
            ((LoginDeviceListUI) rVar).notifyDataSetChanged();
        }
        return true;
    }

    public final void i(boolean z16) {
        RelativeLayout relativeLayout = this.f177840r;
        if (relativeLayout != null) {
            relativeLayout.setTag(Boolean.valueOf(z16));
            Context context = this.f177829d;
            WeImageView weImageView = this.f177841s;
            if (z16) {
                relativeLayout.setBackgroundResource(R.drawable.f38070oy);
                weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
            } else {
                relativeLayout.setBackgroundResource(R.drawable.f38071oz);
                weImageView.setIconColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
        }
    }

    public final void j(boolean z16) {
        TextView textView = this.f177845w;
        Context context = this.f177829d;
        WeImageView weImageView = this.f177844v;
        RelativeLayout relativeLayout = this.f177843u;
        if (z16) {
            relativeLayout.setBackgroundResource(R.drawable.f38071oz);
            weImageView.setIconColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
            textView.setText(R.string.f49407l80);
        } else {
            relativeLayout.setBackgroundResource(R.drawable.f38070oy);
            weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
            textView.setText(R.string.f49408l81);
        }
    }

    public final void k(q53.k kVar) {
        if (x8.K0(kVar.f333347s)) {
            return;
        }
        this.f177833h.setText(kVar.f333347s);
        int i16 = kVar.f400920n;
        WeImageView weImageView = this.f177832g;
        if (i16 == 1) {
            if (this.K) {
                weImageView.setImageResource(R.raw.icons_outlined_display_lock);
                return;
            } else {
                weImageView.setImageResource(R.raw.icons_outlined_display);
                return;
            }
        }
        if (i16 == 2) {
            if (this.K) {
                weImageView.setImageResource(R.raw.icons_outlined_imac_lock);
                return;
            } else {
                weImageView.setImageResource(R.raw.icons_outlined_imac);
                return;
            }
        }
        if (i16 == 3) {
            weImageView.setImageResource(R.raw.icons_outlined_pad);
            return;
        }
        if (i16 == 7) {
            weImageView.setImageResource(R.raw.connect_kidwatch);
            return;
        }
        if (i16 == 6) {
            weImageView.setImageResource(R.raw.icons_outlined_car);
            return;
        }
        if (i16 == 8) {
            if (this.f177839q.getVisibility() == 8 || this.f177828J) {
                weImageView.setImageResource(R.raw.icons_outlined_android_pad);
                return;
            } else {
                weImageView.setImageResource(R.raw.icons_outlined_android_pad);
                return;
            }
        }
        if (i16 == 10) {
            weImageView.setImageResource(R.raw.icons_outlined_folder);
            return;
        }
        if (i16 == 13) {
            weImageView.setImageResource(R.raw.connect_rtoswatch);
        } else if (i16 == 14) {
            weImageView.setImageResource(R.raw.connect_rtoswatch);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_display);
        }
    }
}
