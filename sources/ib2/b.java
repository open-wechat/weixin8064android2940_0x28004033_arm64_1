package ib2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f269159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f269160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f269161f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Bitmap bitmap, e eVar, boolean z16) {
        super(0);
        this.f269159d = bitmap;
        this.f269160e = eVar;
        this.f269161f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f269159d != null) {
            this.f269160e.getViewBinding().f379661d.setImageDrawable(new BitmapDrawable(this.f269160e.getContext().getResources(), this.f269159d));
            e eVar = this.f269160e;
            eVar.b(this.f269161f && eVar.f269171m);
            f fVar = this.f269160e.f269168g;
            if (fVar != null) {
                fVar.f269177c++;
                m2.j("PreviewCountDownData", "cur: " + fVar.f269177c + " sum: " + fVar.f269175a + " code: " + fVar.hashCode(), null);
                if (fVar.f269177c == fVar.f269175a) {
                    fVar.f269176b.invoke();
                }
            }
        }
        return f0.f319900a;
    }
}
