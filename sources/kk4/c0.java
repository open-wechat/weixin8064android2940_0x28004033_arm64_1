package kk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class c0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("type");
        String string = bundle.getString("url");
        long j16 = bundle.getLong("time", System.currentTimeMillis());
        switch (i16) {
            case 1:
                d0.i(string, j16);
                break;
            case 2:
                HashMap map = d0.f291023t;
                if (!x8.K0(string)) {
                    if (!d0.d()) {
                        d0.k(2, string, j16);
                        break;
                    } else if (d0.c(string) != null) {
                        d0.c(string).f291026c = j16;
                        break;
                    }
                }
                break;
            case 3:
                HashMap map2 = d0.f291023t;
                if (!x8.K0(string)) {
                    if (!d0.d()) {
                        d0.k(3, string, j16);
                        break;
                    } else if (d0.c(string) != null) {
                        d0.c(string).f291027d = j16;
                        break;
                    }
                }
                break;
            case 4:
                HashMap map3 = d0.f291023t;
                if (!x8.K0(string)) {
                    if (!d0.d()) {
                        d0.k(4, string, j16);
                        break;
                    } else if (d0.c(string) != null) {
                        d0.c(string).f291028e = j16;
                        break;
                    }
                }
                break;
            case 5:
                d0.h(string, j16);
                break;
            case 6:
                d0.g(string, j16);
                break;
            case 7:
                d0.m(string, j16);
                break;
            case 8:
                d0.l(string, j16);
                break;
            case 9:
                d0.j(string, j16);
                break;
            case 10:
                d0.e(string, j16);
                break;
            case 11:
                d0.f(string, j16);
                break;
        }
    }
}
