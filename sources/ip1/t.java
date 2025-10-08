package ip1;

import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f271833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f271834e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(View view, BitmapDrawable bitmapDrawable) {
        super(0);
        this.f271833d = view;
        this.f271834e = bitmapDrawable;
    }

    @Override // di5.a
    public Object invoke() {
        this.f271833d.setBackground(this.f271834e);
        return oh5.f0.f319900a;
    }
}
