package oe2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes15.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f319127d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(p3 p3Var) {
        super(0);
        this.f319127d = p3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270475i = new BitmapDrawable((Bitmap) ((oh5.n) this.f319127d.f319076y).getValue());
        a20 a20Var = a20.f118939a;
        fVar.f270472f = a20Var.f();
        fVar.f270471e = a20Var.f();
        return fVar.a();
    }
}
