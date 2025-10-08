package b1;

/* loaded from: classes6.dex */
public final class z0 implements t0 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f10868b;

    /* renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.b0 f10867a = new androidx.compose.foundation.lazy.layout.b0();

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f10869c = u0.f10818d;

    public void a(int i16, di5.l lVar, di5.p pVar, di5.l contentType, di5.r itemContent) {
        kotlin.jvm.internal.o.g(contentType, "contentType");
        kotlin.jvm.internal.o.g(itemContent, "itemContent");
        this.f10867a.a(i16, new j(lVar, pVar == null ? this.f10869c : pVar, contentType, itemContent));
        if (pVar != null) {
            this.f10868b = true;
        }
    }
}
