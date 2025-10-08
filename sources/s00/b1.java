package s00;

import com.tencent.mm.feature.finder.live.j6;
import wq4.vi2;

/* loaded from: classes8.dex */
public interface b1 extends bv4.m {
    static /* synthetic */ String Pc(b1 b1Var, vi2 vi2Var, String str, String str2, Integer num, String str3, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gen23782Params");
        }
        String str4 = (i16 & 2) != 0 ? null : str;
        String str5 = (i16 & 4) != 0 ? null : str2;
        Integer num2 = (i16 & 8) != 0 ? null : num;
        if ((i16 & 16) != 0) {
            str3 = "";
        }
        return ((j6) b1Var).fa(vi2Var, str4, str5, num2, str3);
    }
}
