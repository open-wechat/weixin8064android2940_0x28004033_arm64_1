package qb2;

/* loaded from: classes3.dex */
public final class pc {

    /* renamed from: a, reason: collision with root package name */
    public final qc f334801a;

    /* renamed from: b, reason: collision with root package name */
    public final String f334802b;

    public pc(qc triggerScene, String sessionId) {
        kotlin.jvm.internal.o.g(triggerScene, "triggerScene");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f334801a = triggerScene;
        this.f334802b = sessionId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc)) {
            return false;
        }
        pc pcVar = (pc) obj;
        return this.f334801a == pcVar.f334801a && kotlin.jvm.internal.o.b(this.f334802b, pcVar.f334802b);
    }

    public int hashCode() {
        return (this.f334801a.hashCode() * 31) + this.f334802b.hashCode();
    }

    public String toString() {
        return "ShowBtnContext(triggerScene=" + this.f334801a + ", sessionId=" + this.f334802b + ')';
    }
}
