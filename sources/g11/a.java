package g11;

import android.view.View;

/* loaded from: classes8.dex */
public final class a implements rd1.g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f234979d;

    public a(b bVar) {
        this.f234979d = bVar;
    }

    @Override // rd1.g
    public void d(View.OnClickListener onClickListener) {
        this.f234979d.f234987f.setHomeButtonOnClickListener(onClickListener);
    }

    @Override // rd1.i0
    public boolean e(boolean z16, rd1.h0 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return z16;
    }

    @Override // rd1.g
    public void f(View.OnClickListener onClickListener) {
        this.f234979d.f234987f.setOptionButtonOnClickListener(onClickListener);
    }

    @Override // rd1.g
    public void k(int i16) {
        this.f234979d.f234987f.setStyleColor(i16);
    }

    @Override // rd1.g
    public void n(int i16) {
        this.f234979d.f234987f.setVisibility(i16);
    }
}
