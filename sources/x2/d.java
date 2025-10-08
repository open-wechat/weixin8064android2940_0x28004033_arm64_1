package x2;

import android.text.BoringLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f419476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f419477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextPaint f419478f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i16, CharSequence charSequence, TextPaint textPaint) {
        super(0);
        this.f419476d = i16;
        this.f419477e = charSequence;
        this.f419478f = textPaint;
    }

    @Override // di5.a
    public Object invoke() {
        TextDirectionHeuristic textDirectionHeuristicA = u.a(this.f419476d);
        CharSequence text = this.f419477e;
        kotlin.jvm.internal.o.g(text, "text");
        if (textDirectionHeuristicA.isRtl(text, 0, text.length())) {
            return null;
        }
        return BoringLayout.isBoring(text, this.f419478f, null);
    }
}
