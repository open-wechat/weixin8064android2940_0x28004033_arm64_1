package v9;

import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public class c extends Drawable.ConstantState {

    /* renamed from: a */
    public final /* synthetic */ d f380263a;

    public c(d dVar, b bVar) {
        this.f380263a = dVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return this.f380263a;
    }
}
