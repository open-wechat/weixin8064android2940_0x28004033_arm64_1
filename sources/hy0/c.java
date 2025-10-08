package hy0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final View f265611a;

    public c(View view) {
        o.g(view, "view");
        this.f265611a = view;
    }

    @Override // hy0.a
    public int getHeight() {
        return this.f265611a.getHeight();
    }

    @Override // hy0.a
    public int getWidth() {
        return this.f265611a.getWidth();
    }
}
