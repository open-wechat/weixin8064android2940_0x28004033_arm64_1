package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w4 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f382757d;

    public w4(i5 i5Var) {
        this.f382757d = i5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        i5 i5Var = this.f382757d;
        int i16 = i5Var.f382586w;
        if (i16 == 1) {
            i5Var.c().s(R.raw.icons_menu_ratio_1_1, R.color.f35611gt);
        } else if (i16 == 2) {
            i5Var.c().s(R.raw.icons_menu_ratio_4_3, R.color.f35611gt);
        } else {
            if (i16 != 3) {
                return;
            }
            i5Var.c().s(R.raw.icons_menu_ratio_16_9, R.color.f35611gt);
        }
    }
}
