package e80;

import android.graphics.Bitmap;
import wq4.qe0;

/* loaded from: classes13.dex */
public abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f219639a;

    /* renamed from: b, reason: collision with root package name */
    public qe0 f219640b;

    public c2(int i16, Bitmap bitmap, qe0 qe0Var, int i17, kotlin.jvm.internal.i iVar) {
        bitmap = (i17 & 2) != 0 ? null : bitmap;
        qe0Var = (i17 & 4) != 0 ? null : qe0Var;
        this.f219639a = bitmap;
        this.f219640b = qe0Var;
    }
}
