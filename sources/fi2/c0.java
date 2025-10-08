package fi2;

import android.view.View;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f229514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(View view) {
        super(1);
        this.f229514d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f229514d.setBackgroundColor(((Number) obj).intValue());
        return oh5.f0.f319900a;
    }
}
