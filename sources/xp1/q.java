package xp1;

import android.text.style.ParagraphStyle;

/* loaded from: classes13.dex */
public class q implements ParagraphStyle {

    /* renamed from: d, reason: collision with root package name */
    public final p f425821d;

    /* renamed from: e, reason: collision with root package name */
    public final ParagraphStyle f425822e;

    public q(p pVar, ParagraphStyle paragraphStyle) {
        this.f425821d = pVar;
        this.f425822e = paragraphStyle;
    }

    public String toString() {
        return this.f425821d.name() + " - " + this.f425822e.getClass().getSimpleName();
    }
}
