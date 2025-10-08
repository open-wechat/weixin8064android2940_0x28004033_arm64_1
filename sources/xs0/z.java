package xs0;

/* loaded from: classes6.dex */
public final /* synthetic */ class z extends kotlin.jvm.internal.m implements di5.l {
    public z(Object obj) {
        super(1, obj, b2.class, "onBottomSheetStateUpdate", "onBottomSheetStateUpdate(Lcom/tencent/mm/mj_template/sns/compose/BottomSheetState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vs0.a aVar = (vs0.a) obj;
        b2 b2Var = (b2) this.receiver;
        if (b2Var.f427302n != aVar) {
            b2Var.f427302n = aVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onBottomSheetStateUpdate: " + aVar, null);
        }
        return oh5.f0.f319900a;
    }
}
