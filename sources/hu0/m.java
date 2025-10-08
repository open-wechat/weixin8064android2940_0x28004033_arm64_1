package hu0;

/* loaded from: classes7.dex */
public final class m implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f265023d;

    public m(v vVar) {
        this.f265023d = vVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        j1 event = (j1) obj;
        kotlin.jvm.internal.o.g(event, "event");
        String log = "event:" + event.f264993a + " mediaId:" + event.f264994b + " ret:" + event.f264995c;
        v vVar = this.f265023d;
        vVar.getClass();
        kotlin.jvm.internal.o.g(log, "log");
        us4.i.d(vVar.P3(), null, new l(event, vVar, null), 1, null);
    }
}
