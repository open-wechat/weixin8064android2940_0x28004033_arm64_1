package ia4;

import android.support.design.widget.MMBottomSheetBehavior;
import android.view.View;

/* loaded from: classes7.dex */
public final class c extends z.c {

    /* renamed from: a */
    public final /* synthetic */ e f268936a;

    public c(e eVar) {
        this.f268936a = eVar;
    }

    @Override // z.c
    public void a(View bottomSheet, float f16) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        this.f268936a.f268948p = 0.7f >= f16;
    }

    @Override // z.c
    public void b(View bottomSheet, int i16) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        if (2 == i16) {
            e eVar = this.f268936a;
            if (eVar.f268948p) {
                eVar.dismiss();
                return;
            }
            MMBottomSheetBehavior mMBottomSheetBehavior = eVar.f268947o;
            if (mMBottomSheetBehavior == null) {
                return;
            }
            mMBottomSheetBehavior.A(3);
        }
    }
}
