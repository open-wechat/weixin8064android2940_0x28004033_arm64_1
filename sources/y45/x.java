package y45;

import com.tencent.mm.ui.widget.InsectFrameLayout;

/* loaded from: classes2.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InsectFrameLayout f429958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f429959e;

    public x(InsectFrameLayout insectFrameLayout, int i16) {
        this.f429958d = insectFrameLayout;
        this.f429959e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsectFrameLayout insectFrameLayout = this.f429958d;
        String str = insectFrameLayout.f197879d;
        StringBuilder sb6 = new StringBuilder("InsectFrameLayout onLayout. bottomInsect=");
        int i16 = this.f429959e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        insectFrameLayout.setPadding(insectFrameLayout.getPaddingLeft(), insectFrameLayout.getPaddingTop(), insectFrameLayout.getPaddingRight(), i16);
        insectFrameLayout.requestLayout();
    }
}
