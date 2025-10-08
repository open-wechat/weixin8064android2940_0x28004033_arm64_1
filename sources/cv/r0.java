package cv;

/* loaded from: classes4.dex */
public final class r0 implements gr.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f206311d;

    public r0(di5.l lVar) {
        this.f206311d = lVar;
    }

    @Override // gr.e
    public final void a(boolean z16, boolean z17, String respUsername, String googleItemID) {
        kotlin.jvm.internal.o.g(respUsername, "respUsername");
        kotlin.jvm.internal.o.g(googleItemID, "googleItemID");
        di5.l lVar = this.f206311d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
    }
}
