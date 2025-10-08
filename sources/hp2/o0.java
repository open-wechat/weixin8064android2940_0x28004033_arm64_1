package hp2;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import f12.o2;
import fk2.k2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p0 f264226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var) {
        super(0);
        this.f264226d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        ArrayList arrayList = this.f264226d.f264238y;
        if (arrayList != null && (str = (String) ph5.n0.X(arrayList)) != null) {
            k2 k2Var = k2.f230402a;
            String strFa = ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).Fa(str);
            m2.j("Finder.FinderPostReportLogic", "setColorSpace ".concat(strFa), null);
            FinderFeedReportObject finderFeedReportObject = k2.f230403b;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setOriginColorSpace(strFa);
            }
        }
        return oh5.f0.f319900a;
    }
}
