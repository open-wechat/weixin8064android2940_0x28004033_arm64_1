package x2;

import android.text.TextPaint;
import oh5.h;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f419484a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f419485b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f419486c;

    public g(CharSequence charSequence, TextPaint textPaint, int i16) {
        kotlin.jvm.internal.o.g(charSequence, "charSequence");
        kotlin.jvm.internal.o.g(textPaint, "textPaint");
        oh5.i iVar = oh5.i.f319905f;
        this.f419484a = h.b(iVar, new d(i16, charSequence, textPaint));
        this.f419485b = h.b(iVar, new f(charSequence, textPaint));
        this.f419486c = h.b(iVar, new e(this, charSequence, textPaint));
    }
}
