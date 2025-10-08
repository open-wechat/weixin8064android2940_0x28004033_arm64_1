package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class h implements c4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f6998a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6999b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f7000c;

    public h(p pVar, View view, ViewGroup viewGroup, m mVar) {
        this.f6998a = view;
        this.f6999b = viewGroup;
        this.f7000c = mVar;
    }

    @Override // c4.g
    public void onCancel() {
        View view = this.f6998a;
        view.clearAnimation();
        this.f6999b.endViewTransition(view);
        this.f7000c.a();
    }
}
