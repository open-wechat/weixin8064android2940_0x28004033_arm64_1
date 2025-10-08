package ho4;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f263791a;

    /* renamed from: b, reason: collision with root package name */
    public volatile j0 f263792b;

    public e(boolean z16, j0 j0Var) {
        this.f263791a = z16;
        this.f263792b = j0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f263791a == eVar.f263791a && kotlin.jvm.internal.o.b(this.f263792b, eVar.f263792b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f263791a) * 31) + (this.f263792b == null ? 0 : this.f263792b.hashCode());
    }

    public String toString() {
        return "CurrentFocusState(hasFocus:" + this.f263791a + ",focusSession:" + this.f263792b + ')';
    }
}
