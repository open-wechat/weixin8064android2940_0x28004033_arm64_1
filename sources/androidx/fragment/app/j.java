package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes12.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f7037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f7038e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f7039f;

    public j(p pVar, b3 b3Var, View view, Rect rect) {
        this.f7037d = b3Var;
        this.f7038e = view;
        this.f7039f = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7037d.i(this.f7038e, this.f7039f);
    }
}
