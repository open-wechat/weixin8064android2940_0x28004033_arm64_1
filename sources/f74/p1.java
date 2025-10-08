package f74;

import com.tencent.pigeon.ting.TingUserContactInfo;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f226895d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingUserContactInfo tingUserContactInfo;
        gf5.h0[] arr = (gf5.h0[]) obj;
        kotlin.jvm.internal.o.g(arr, "arr");
        ArrayList arrayList = new ArrayList();
        for (gf5.h0 h0Var : arr) {
            if (h0Var != null) {
                boolean[] zArr = h0Var.f240488h;
                tingUserContactInfo = new TingUserContactInfo(zArr[1] ? h0Var.f240484d : "", zArr[2] ? h0Var.f240485e : "", zArr[3] ? h0Var.f240486f : "", null, 8, null);
            } else {
                tingUserContactInfo = null;
            }
            if (tingUserContactInfo != null) {
                arrayList.add(tingUserContactInfo);
            }
        }
        this.f226895d.f292782d = arrayList;
        return oh5.f0.f319900a;
    }
}
