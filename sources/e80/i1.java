package e80;

/* loaded from: classes5.dex */
public final class i1 {

    /* renamed from: a */
    public final di5.l f219672a;

    /* renamed from: b */
    public final di5.p f219673b;

    /* renamed from: c */
    public final di5.q f219674c;

    /* renamed from: d */
    public final di5.l f219675d;

    public i1(di5.l lVar, di5.p pVar, di5.q qVar, di5.l handleBehaviorStatusCallback) {
        kotlin.jvm.internal.o.g(handleBehaviorStatusCallback, "handleBehaviorStatusCallback");
        this.f219672a = lVar;
        this.f219673b = pVar;
        this.f219674c = qVar;
        this.f219675d = handleBehaviorStatusCallback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f219672a, i1Var.f219672a) && kotlin.jvm.internal.o.b(this.f219673b, i1Var.f219673b) && kotlin.jvm.internal.o.b(this.f219674c, i1Var.f219674c) && kotlin.jvm.internal.o.b(this.f219675d, i1Var.f219675d);
    }

    public int hashCode() {
        di5.l lVar = this.f219672a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        di5.p pVar = this.f219673b;
        int iHashCode2 = (iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31;
        di5.q qVar = this.f219674c;
        return ((iHashCode2 + (qVar != null ? qVar.hashCode() : 0)) * 31) + this.f219675d.hashCode();
    }

    public String toString() {
        return "StickerEditorBehaviorCallback(cancelCallback=" + this.f219672a + ", finishErrorCallback=" + this.f219673b + ", finishSuccessCallback=" + this.f219674c + ", handleBehaviorStatusCallback=" + this.f219675d + ')';
    }
}
