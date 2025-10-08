package qr2;

import android.app.Activity;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f339322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f339323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f339324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, t tVar, di5.l lVar) {
        super(1);
        this.f339322d = z16;
        this.f339323e = tVar;
        this.f339324f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.f339322d && (activity = this.f339323e.f339359f) != null) {
            activity.finish();
        }
        this.f339324f.invoke(Boolean.valueOf(zBooleanValue));
        return f0.f319900a;
    }
}
