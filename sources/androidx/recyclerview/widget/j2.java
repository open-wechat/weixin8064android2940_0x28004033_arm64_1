package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes3.dex */
public class j2 {

    /* renamed from: a, reason: collision with root package name */
    public int f7793a;

    /* renamed from: b, reason: collision with root package name */
    public int f7794b;

    /* renamed from: c, reason: collision with root package name */
    public int f7795c;

    /* renamed from: d, reason: collision with root package name */
    public int f7796d;

    public j2 a(h3 h3Var, int i16) {
        View view = h3Var.itemView;
        this.f7793a = view.getLeft();
        this.f7794b = view.getTop();
        view.getRight();
        this.f7795c = view.getBottom();
        return this;
    }
}
