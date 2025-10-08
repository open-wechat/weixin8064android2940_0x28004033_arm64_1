package qr2;

import android.app.Activity;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f339333d;

    /* renamed from: e */
    public final /* synthetic */ t f339334e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f339335f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, t tVar, di5.l lVar) {
        super(1);
        this.f339333d = z16;
        this.f339334e = tVar;
        this.f339335f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.f339333d && (activity = this.f339334e.f339359f) != null) {
            activity.finish();
        }
        this.f339335f.invoke(Boolean.valueOf(zBooleanValue));
        return f0.f319900a;
    }
}
