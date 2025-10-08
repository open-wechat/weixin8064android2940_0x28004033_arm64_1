package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;

/* loaded from: classes7.dex */
public class u0 extends a {
    public e1 B;
    public Context C;
    public String D;
    public Integer E;
    public String F;
    public boolean G;
    public boolean H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f194012J;
    public int K;
    public final oh5.g L;
    public final oh5.g M;

    public u0(int i16) {
        super(0, i16);
        ((bc) ((d90.k1) bv4.n0.c(d90.k1.class))).getClass();
        this.I = dc.k();
        ((bc) ((d90.k1) bv4.n0.c(d90.k1.class))).getClass();
        this.f194012J = dc.j();
        this.L = oh5.h.a(new t0(this));
        this.M = oh5.h.a(new s0(this));
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        this.C = context;
        if (bVar instanceof o0) {
            this.D = context != null ? context.getString(R.string.iex) : null;
            g(context);
        }
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return (r0) ((oh5.n) this.L).getValue();
    }

    public void g(Context context) {
        boolean z16 = this.H;
        int i16 = 0;
        if (z16) {
            boolean z17 = this.f194012J;
            boolean z18 = this.I;
            if (z18 && z17) {
                i16 = 3;
            } else if (z18) {
                i16 = 1;
            } else if (z17) {
                i16 = 2;
            }
        }
        this.K = i16;
        if (!z16) {
            if (this.f193914e) {
                this.F = context != null ? context.getString(R.string.ifk) : null;
                this.E = Integer.valueOf(R.raw.icons_filled_contacts);
                return;
            } else {
                this.F = context != null ? context.getString(R.string.iev) : null;
                this.E = Integer.valueOf(R.raw.icons_filled_add);
                return;
            }
        }
        this.E = null;
        if (this.f193914e) {
            if (context != null) {
                string = context.getString(R.string.ifk);
            }
        } else if (context != null) {
            string = context.getString(R.string.iew);
        }
        this.F = string;
    }

    public void h(int i16) {
        Context context = this.C;
        if (context != null) {
            o0 o0Var = (o0) ((oh5.n) this.M).getValue();
            RelativeLayout relativeLayout = o0Var.f193987a;
            if (relativeLayout != null) {
                relativeLayout.setBackground(context.getResources().getDrawable(i16));
            }
            LinearLayout linearLayout = o0Var.f193989c;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setBackground(context.getResources().getDrawable(i16));
        }
    }
}
