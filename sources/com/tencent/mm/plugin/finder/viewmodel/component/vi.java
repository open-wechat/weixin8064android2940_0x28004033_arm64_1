package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class vi implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128115d;

    public vi(fl flVar) {
        this.f128115d = flVar;
    }

    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof pi) {
            pi piVar = (pi) obj;
            fl flVar = this.f128115d;
            piVar.b(flVar.f126374q, false);
            piVar.a(true);
            xo2 xo2Var = flVar.R3().f366277i;
            xo2Var.set(5, 0);
            xo2Var.set(4, Integer.valueOf(flVar.R3().f366279n));
            xo2Var.set(3, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLRecommendTab") != null));
            xo2Var.set(2, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLFollow") != null));
            xo2Var.set(1, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("finder_tl_hot_tab") != null));
            xo2Var.set(0, Boolean.valueOf(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("FinderEntrance") != null));
            AppCompatActivity activity = flVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class);
            int i16 = piVar.f127413b;
            finderHomeUIC.Q3(i16, null);
            WeImageView weImageView = piVar.f127416e;
            if (i16 != 1) {
                if (i16 == 2 && weImageView != null) {
                    weImageView.setImageResource(R.raw.icons_filled_location);
                }
            } else if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_little_like);
            }
            if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.L().p()).intValue() != 1 || flVar.S3() || flVar.T3()) {
                return;
            }
            AppCompatActivity activity2 = flVar.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((pg) zVar.a(activity2).a(pg.class)).K3(i16 != 3, true);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        WeImageView weImageView;
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof pi) {
            pi piVar = (pi) obj;
            piVar.b(this.f128115d.f126375r, true);
            piVar.a(false);
            int i16 = piVar.f127413b;
            if (i16 != 1) {
                if (i16 == 2 && (weImageView = piVar.f127416e) != null) {
                    weImageView.setImageResource(R.raw.icons_outlined_location);
                    return;
                }
                return;
            }
            WeImageView weImageView2 = piVar.f127416e;
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.icons_outlined_little_like);
            }
        }
    }
}
