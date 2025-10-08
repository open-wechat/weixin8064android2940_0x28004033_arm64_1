package ik4;

import android.os.Looper;

/* loaded from: classes6.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f270622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f270623e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(String str, int i16) {
        super(0);
        this.f270622d = str;
        this.f270623e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Looper.myQueue().addIdleHandler(new d0(this.f270622d, this.f270623e));
        return oh5.f0.f319900a;
    }
}
