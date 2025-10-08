package ps2;

/* loaded from: classes9.dex */
public final class p implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f330552d;

    public p(q qVar) {
        this.f330552d = qVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        os2.a state = (os2.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        os2.f fVar = (os2.f) state.a(os2.f.class);
        if (fVar != null) {
            new com.tencent.mm.plugin.fts.ui.widget.e0(this.f330552d.getActivity(), fVar.f322123b).show();
        }
    }
}
