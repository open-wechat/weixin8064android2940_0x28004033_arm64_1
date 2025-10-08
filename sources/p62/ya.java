package p62;

import com.tencent.mm.R;
import wq4.cz1;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class ya extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f325246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ym2 f325247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f325248f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gb f325249g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(String str, ym2 ym2Var, rv1 rv1Var, gb gbVar) {
        super(3);
        this.f325246d = str;
        this.f325247e = ym2Var;
        this.f325248f = rv1Var;
        this.f325249g = gbVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errString = (String) obj2;
        cz1 cz1Var = (cz1) obj3;
        kotlin.jvm.internal.o.g(errString, "errString");
        if (zBooleanValue) {
            ym2 ym2Var = this.f325247e;
            if (kotlin.jvm.internal.o.b(this.f325246d, ym2Var.getString(1))) {
                ym2Var.set(3, Integer.valueOf(cz1Var != null ? cz1Var.getInteger(3) : ym2Var.getInteger(3)));
                ym2Var.set(23, Integer.valueOf(cz1Var != null ? cz1Var.getInteger(5) : ym2Var.getInteger(23)));
                ym2Var.set(21, Integer.valueOf(cz1Var != null ? cz1Var.getInteger(4) : ym2Var.getInteger(21)));
                wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
                if (l1Var != null) {
                    com.tencent.mm.plugin.finder.assist.a.b(l1Var);
                }
                rv1 rv1Var = this.f325248f;
                md2.o.d(rv1Var, ym2Var);
                gb gbVar = this.f325249g;
                tw4.u7.h(gbVar.getContext(), gbVar.getActivity().getResources().getString(R.string.ljl));
                gbVar.F3(rv1Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
