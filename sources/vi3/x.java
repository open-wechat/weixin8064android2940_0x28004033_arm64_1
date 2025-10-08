package vi3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class x extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f382759d;

    public x(i0 i0Var) {
        this.f382759d = i0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f382759d.f382559d.f298285g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        li3.c cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        i0 i0Var = this.f382759d;
        Integer num = (Integer) i0Var.f382559d.f298284f.get(Integer.valueOf(i16));
        if (num != null) {
            int iIntValue = num.intValue();
            androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) i0Var.f382559d.f298285g.get(Integer.valueOf(iIntValue));
            if (j0Var == null || (cVar = (li3.c) j0Var.getValue()) == null) {
                cVar = new li3.c(iIntValue, false, null, false, false, 30, null);
            }
            li3.c cVar2 = cVar;
            v(cVar2, frameLayout);
            frameLayout.setOnClickListener(new v(this.f382759d, i16, iIntValue, cVar2, this, frameLayout));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return new w(ad.b(this.f382759d.f382563h).inflate(R.layout.f44362of, parent, false));
    }

    public final void v(li3.c cVar, FrameLayout frameLayout) {
        int i16;
        switch (cVar.f298293a) {
            case 1:
                i16 = R.raw.icons_menu_light;
                break;
            case 2:
                i16 = R.raw.icons_menu_night;
                break;
            case 3:
                i16 = R.raw.icons_menu_portrait;
                break;
            case 4:
                i16 = R.raw.icons_menu_hdr;
                break;
            case 5:
                i16 = R.raw.icons_menu_filter;
                break;
            case 6:
                i16 = R.raw.icons_menu_beauty;
                break;
            case 7:
                Bundle bundle = cVar.f298295c;
                int i17 = bundle != null ? bundle.getInt("PARAM_1_INT") : 3;
                if (i17 == 2) {
                    i16 = R.raw.icons_menu_ratio_4_3;
                    break;
                } else if (i17 == 3) {
                    i16 = R.raw.icons_menu_ratio_16_9;
                    break;
                } else {
                    i16 = R.raw.icons_menu_ratio_1_1;
                    break;
                }
            case 8:
                i16 = R.raw.icons_menu_guides;
                break;
            case 9:
                i16 = R.raw.icons_menu_countdown;
                break;
            default:
                i16 = -1;
                break;
        }
        WeImageView weImageView = (WeImageView) frameLayout.findViewById(R.id.jgr);
        boolean z16 = cVar.f298294b;
        int i18 = z16 ? R.drawable.f37889kd : R.drawable.f37890ke;
        int i19 = cVar.f298296d ? z16 ? R.color.f35610gs : R.color.f35611gt : R.color.f35609gr;
        frameLayout.setBackground(is4.a.i(this.f382759d.f382563h, i18));
        weImageView.s(i16, i19);
    }
}
