package kk1;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final View f290838a;

    /* renamed from: b, reason: collision with root package name */
    public final View f290839b;

    /* renamed from: c, reason: collision with root package name */
    public final View f290840c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f290841d;

    public k(View rootView, View headerLine, View headerArrow) {
        o.g(rootView, "rootView");
        o.g(headerLine, "headerLine");
        o.g(headerArrow, "headerArrow");
        this.f290838a = rootView;
        this.f290839b = headerLine;
        this.f290840c = headerArrow;
        this.f290841d = rootView.getContext();
    }
}
