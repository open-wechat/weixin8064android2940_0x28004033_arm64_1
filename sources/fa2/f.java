package fa2;

import android.widget.FrameLayout;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f extends c75.r {

    /* renamed from: e */
    public final da2.a f227614e;

    public f(tb2.e liveData, da2.a aVar) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f227614e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e4x;
    }

    /* JADX WARN: Removed duplicated region for block: B:295:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0427  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r25, c75.c r26, int r27, int r28, boolean r29, java.util.List r30) {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.f.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void l(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R.id.t0p);
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }
}
