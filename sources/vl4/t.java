package vl4;

import android.text.style.ParagraphStyle;

/* loaded from: classes13.dex */
public class t implements ParagraphStyle {

    /* renamed from: d, reason: collision with root package name */
    public final s f384402d;

    /* renamed from: e, reason: collision with root package name */
    public final ParagraphStyle f384403e;

    public t(s sVar, ParagraphStyle paragraphStyle) {
        this.f384402d = sVar;
        this.f384403e = paragraphStyle;
    }

    public String toString() {
        return this.f384402d.name() + " - " + this.f384403e.getClass().getSimpleName();
    }
}
