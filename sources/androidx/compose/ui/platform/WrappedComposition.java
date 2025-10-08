package androidx.compose.ui.platform;

import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Lj1/f1;", "Landroidx/lifecycle/v;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lj1/f1;)V", "ui_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes12.dex */
final class WrappedComposition implements j1.f1, androidx.lifecycle.v {

    /* renamed from: d, reason: collision with root package name */
    public final AndroidComposeView f6180d;

    /* renamed from: e, reason: collision with root package name */
    public final j1.f1 f6181e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6182f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.lifecycle.o f6183g;

    /* renamed from: h, reason: collision with root package name */
    public di5.p f6184h;

    public WrappedComposition(AndroidComposeView owner, j1.f1 original) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(original, "original");
        this.f6180d = owner;
        this.f6181e = original;
        di5.p pVar = s1.f6412a;
        this.f6184h = s1.f6412a;
    }

    @Override // j1.f1
    public boolean a() {
        return this.f6181e.a();
    }

    @Override // j1.f1
    public void b(di5.p content) {
        kotlin.jvm.internal.o.g(content, "content");
        this.f6180d.setOnViewTreeOwnersAvailable(new u5(this, content));
    }

    @Override // j1.f1
    public boolean c() {
        return this.f6181e.c();
    }

    @Override // j1.f1
    public void dispose() {
        if (!this.f6182f) {
            this.f6182f = true;
            this.f6180d.getView().setTag(R.id.pqt, null);
            androidx.lifecycle.o oVar = this.f6183g;
            if (oVar != null) {
                oVar.c(this);
            }
        }
        this.f6181e.dispose();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        if (event == androidx.lifecycle.m.ON_DESTROY) {
            dispose();
        } else {
            if (event != androidx.lifecycle.m.ON_CREATE || this.f6182f) {
                return;
            }
            b(this.f6184h);
        }
    }
}
