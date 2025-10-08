package ld2;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f297583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f297584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlin.jvm.internal.h0 h0Var, di5.l lVar) {
        super(1);
        this.f297583d = h0Var;
        this.f297584e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        di5.l lVar = this.f297584e;
        if (bitmap != null) {
            f.f297607b.put(this.f297583d.f292782d, bitmap);
            new Canvas(bitmap).drawColor(1711276032);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
