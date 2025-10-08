package wd1;

/* loaded from: classes10.dex */
public final class t implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final u f390749a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f390750b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f390751c;

    public t(u accessibilityFixer, c0 dialogContainer) {
        kotlin.jvm.internal.o.g(accessibilityFixer, "accessibilityFixer");
        kotlin.jvm.internal.o.g(dialogContainer, "dialogContainer");
        this.f390749a = accessibilityFixer;
        this.f390750b = dialogContainer;
        dialogContainer.setListener(this);
    }
}
