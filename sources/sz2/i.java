package sz2;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f359884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, m mVar) {
        super(0);
        this.f359883d = i16;
        this.f359884e = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = 1;
        int i17 = this.f359883d;
        if (1 <= i17) {
            while (true) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                if (vVar != null) {
                    m mVar = this.f359884e;
                    ((kq1.a) vVar).hc("view_exp", mVar.f359908e, ph5.c1.j(new oh5.l("view_id", "tag_recommend_main"), new oh5.l("note_sid", mVar.C3()), new oh5.l("add_username", mVar.f359907d), new oh5.l("tag_index", Integer.valueOf(i16 - 1))), 33926);
                }
                if (i16 == i17) {
                    break;
                }
                i16++;
            }
        }
        return oh5.f0.f319900a;
    }
}
