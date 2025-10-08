package a62;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final View f1407a;

    /* renamed from: b, reason: collision with root package name */
    public g f1408b;

    /* renamed from: c, reason: collision with root package name */
    public View f1409c;

    /* renamed from: d, reason: collision with root package name */
    public e f1410d;

    public f(View anchorView) {
        o.g(anchorView, "anchorView");
        this.f1407a = anchorView;
        this.f1410d = e.f1403d;
    }

    public abstract void a();
}
