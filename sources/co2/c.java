package co2;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends i {

    /* renamed from: b, reason: collision with root package name */
    public final View f25567b;

    public c(View contentView) {
        o.g(contentView, "contentView");
        this.f25567b = contentView;
    }

    @Override // co2.i
    public View a() {
        return this.f25567b;
    }
}
