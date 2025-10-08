package rd1;

import android.graphics.drawable.ColorDrawable;

/* loaded from: classes8.dex */
public final class k extends ColorDrawable {

    /* renamed from: a */
    public final /* synthetic */ l f344417a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, int i16) {
        super(i16);
        this.f344417a = lVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        super.setAlpha(i16);
        this.f344417a.setStatusBarColor(getColor());
    }

    @Override // android.graphics.drawable.ColorDrawable
    public void setColor(int i16) {
        super.setColor(i16);
        this.f344417a.setStatusBarColor(getColor());
    }
}
