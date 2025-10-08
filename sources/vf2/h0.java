package vf2;

import android.widget.ImageView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class h0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m0 f381327d;

    public h0(m0 m0Var) {
        this.f381327d = m0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object obj2;
        kr2 kr2Var;
        kr2 kr2Var2;
        j9 j9Var = (j9) obj;
        m0 m0Var = this.f381327d;
        TabLayout tabLayoutE3 = m0Var.E3();
        kotlin.jvm.internal.o.f(tabLayoutE3, "access$getTabLayout(...)");
        ea.i iVarB3 = m0.B3(m0Var, tabLayoutE3, 1003);
        if (iVarB3 == null || (obj2 = iVarB3.f219935a) == null) {
            return;
        }
        q qVar = (q) obj2;
        StringBuilder sb6 = new StringBuilder("[registerRedDot] TAB_NEARBY_TYPE_PERSON isShow=");
        sb6.append(j9Var != null ? Boolean.valueOf(j9Var.f99557a) : null);
        sb6.append(" show_type=");
        sb6.append((j9Var == null || (kr2Var2 = j9Var.f99558b) == null) ? null : Integer.valueOf(kr2Var2.f403372d));
        m2.j("NearbyActionBarUIC", sb6.toString(), null);
        boolean z16 = j9Var != null && j9Var.f99557a;
        ImageView imageView = qVar.f381370e;
        WeImageView weImageView = qVar.f381369d;
        if (!z16) {
            if ((j9Var == null || (kr2Var = j9Var.f99558b) == null || kr2Var.f403372d != 101) ? false : true) {
                if (weImageView == null) {
                    return;
                }
                weImageView.setVisibility(4);
                return;
            } else {
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                if (weImageView == null) {
                    return;
                }
                weImageView.setVisibility(((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).aa() ? 4 : 0);
                return;
            }
        }
        kr2 kr2Var3 = j9Var.f99558b;
        if (kr2Var3 != null && kr2Var3.f403372d == 101) {
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (weImageView == null) {
                return;
            }
            weImageView.setVisibility(0);
            return;
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (weImageView == null) {
            return;
        }
        weImageView.setVisibility(4);
    }
}
