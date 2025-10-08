package s74;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.w1;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f353557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f353558f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f353559g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qa0.r f353560h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str, w1 w1Var, View view, m0 m0Var, qa0.r rVar) {
        super(1);
        this.f353556d = str;
        this.f353557e = w1Var;
        this.f353558f = view;
        this.f353559g = m0Var;
        this.f353560h = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        rj.j jVar = k.f353616a;
        String key = this.f353556d;
        kotlin.jvm.internal.o.g(key, "key");
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.getRowBytes();
            bitmap.getWidth();
            bitmap.getHeight();
            bitmap.getAllocationByteCount();
            ((mn0.h) k.f353616a).put(key, bitmap);
        }
        final a0 a0Var = new a0(this.f353556d, this.f353558f, bitmap, this.f353559g, this.f353560h);
        w1 w1Var = this.f353557e;
        if (w1Var != null) {
            ((f4) w1Var).a(new Runnable(a0Var) { // from class: s74.x

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f353684d;

                {
                    kotlin.jvm.internal.o.g(a0Var, "function");
                    this.f353684d = a0Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f353684d.invoke();
                }
            });
        } else {
            ah0.v.V(a0Var);
        }
        return oh5.f0.f319900a;
    }
}
