package sz2;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f359869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359870e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, int i16) {
        super(0);
        this.f359869d = mVar;
        this.f359870e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        if (vVar != null) {
            m mVar = this.f359869d;
            ((kq1.a) vVar).hc("view_clk", mVar.f359908e, ph5.c1.j(new oh5.l("view_id", "tag_recommend_main"), new oh5.l("note_sid", mVar.C3()), new oh5.l("add_username", mVar.f359907d), new oh5.l("tag_index", Integer.valueOf(this.f359870e))), 33926);
        }
        return oh5.f0.f319900a;
    }
}
