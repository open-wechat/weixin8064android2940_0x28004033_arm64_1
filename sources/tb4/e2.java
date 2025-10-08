package tb4;

import vj.q9;

/* loaded from: classes3.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final q9 f363088a;

    /* renamed from: b, reason: collision with root package name */
    public final s65.v2 f363089b;

    public e2(q9 editor, s65.v2 drawingView) {
        kotlin.jvm.internal.o.g(editor, "editor");
        kotlin.jvm.internal.o.g(drawingView, "drawingView");
        this.f363088a = editor;
        this.f363089b = drawingView;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return kotlin.jvm.internal.o.b(this.f363088a, e2Var.f363088a) && kotlin.jvm.internal.o.b(this.f363089b, e2Var.f363089b);
    }

    public int hashCode() {
        return (this.f363088a.hashCode() * 31) + this.f363089b.hashCode();
    }

    public String toString() {
        return "PhotoEditorViewData(editor=" + this.f363088a + ", drawingView=" + this.f363089b + ')';
    }
}
