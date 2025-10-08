package ei0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi0.h f221450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f221451e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(fi0.h hVar, v0 v0Var) {
        super(0);
        this.f221450d = hVar;
        this.f221451e = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f221450d.f229446e;
        if (bitmap != null) {
            v0 v0Var = this.f221451e;
            v0Var.I0(bitmap, 1);
            v0Var.a0(true);
            m2.j("MicroMsg.LiveCore", "#startScreenCastPreview set cover when screen cast stop.", null);
        }
        return oh5.f0.f319900a;
    }
}
