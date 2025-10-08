package ah0;

import android.view.View;

/* loaded from: classes6.dex */
public final class j implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f3269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f3270e;

    public j(View view, di5.a aVar) {
        this.f3269d = view;
        this.f3270e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        i iVar = new i(this.f3270e);
        View view2 = this.f3269d;
        view2.post(iVar);
        view2.removeOnLayoutChangeListener(this);
    }
}
