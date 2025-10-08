package ke1;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes14.dex */
public class n implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f288806d;

    public n(v vVar) {
        this.f288806d = vVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) throws Resources.NotFoundException {
        v vVar = this.f288806d;
        vVar.b();
        vVar.a();
    }
}
