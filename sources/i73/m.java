package i73;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final o f268052a;

    /* renamed from: b, reason: collision with root package name */
    public final k f268053b;

    /* renamed from: c, reason: collision with root package name */
    public n f268054c;

    /* renamed from: d, reason: collision with root package name */
    public q f268055d;

    /* renamed from: e, reason: collision with root package name */
    public l f268056e;

    /* renamed from: f, reason: collision with root package name */
    public g73.a f268057f;

    /* renamed from: g, reason: collision with root package name */
    public float f268058g;

    public m(o status, k sendTask) {
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(sendTask, "sendTask");
        this.f268052a = status;
        this.f268053b = sendTask;
    }

    public String toString() {
        int i16;
        StringBuilder sb6 = new StringBuilder("SendMsgEvent:[status:");
        sb6.append(this.f268052a);
        sb6.append(",id:");
        sb6.append(((c) this.f268053b).j());
        sb6.append(", retCode:");
        l lVar = this.f268056e;
        if (lVar != null) {
            i16 = lVar.f268045a;
        } else {
            q qVar = this.f268055d;
            if (qVar != null) {
                i16 = qVar.f268071a;
            } else {
                n nVar = this.f268054c;
                i16 = nVar != null ? nVar.f268059a : 0;
            }
        }
        sb6.append(i16);
        sb6.append(", idTalker:");
        sb6.append(this.f268057f);
        sb6.append(" percent:");
        sb6.append(this.f268058g);
        sb6.append(']');
        return sb6.toString();
    }
}
