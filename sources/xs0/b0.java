package xs0;

import java.util.Map;

/* loaded from: classes6.dex */
public final /* synthetic */ class b0 extends kotlin.jvm.internal.m implements di5.l {
    public b0(Object obj) {
        super(1, obj, b2.class, "bottomSheetTotalExpandHeightGetter", "bottomSheetTotalExpandHeightGetter(Lcom/tencent/mm/mj_template/sns/compose/BottomSheetState;)I", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vs0.a p06 = (vs0.a) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        Integer num = (Integer) ((Map) ((b2) this.receiver).H.getValue()).get(p06);
        return Integer.valueOf(num != null ? num.intValue() : 0);
    }
}
