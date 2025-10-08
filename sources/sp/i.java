package sp;

import android.graphics.RectF;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMNeat7extView f357785d;

    /* renamed from: e */
    public final /* synthetic */ m f357786e;

    /* renamed from: f */
    public final /* synthetic */ int f357787f;

    /* renamed from: g */
    public final /* synthetic */ int f357788g;

    public i(MMNeat7extView mMNeat7extView, m mVar, int i16, int i17) {
        this.f357785d = mMNeat7extView;
        this.f357786e = mVar;
        this.f357787f = i16;
        this.f357788g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = b.f357775a;
        RectF rectFA = a.f357774a.a(this.f357785d);
        m mVar = this.f357786e;
        mVar.f357803j.set(rectFA);
        mVar.d(rectFA.centerX() + this.f357787f + r1.getPaddingLeft(), rectFA.centerY() + this.f357788g + r1.getPaddingTop(), (int) rectFA.width());
    }
}
