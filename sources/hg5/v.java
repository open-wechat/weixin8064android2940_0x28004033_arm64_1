package hg5;

import android.util.Pair;
import android.webkit.ValueCallback;
import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public class v implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f261557a;

    public v(y yVar) {
        this.f261557a = yVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Integer) pair.first).intValue();
        y yVar = this.f261557a;
        if (iIntValue == 0) {
            try {
                String[] strArrSplit = ((String) pair.second).split(":");
                if (strArrSplit.length == 3) {
                    t0.e(Long.parseLong(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
                    return;
                }
                return;
            } catch (Throwable th6) {
                w3.d(yVar.m(), "idkeyReport parse failed, value:" + ((String) pair.second) + ", error", th6);
                return;
            }
        }
        if (((Integer) pair.first).intValue() == 1) {
            try {
                String[] strArrSplit2 = ((String) pair.second).split(":");
                if (strArrSplit2.length == 2) {
                    int i16 = Integer.parseInt(strArrSplit2[0]);
                    String str = strArrSplit2[1];
                    if (i16 == 17565 || i16 == 17564) {
                        str = yVar.f261519a + "," + strArrSplit2[1];
                    }
                    t0.t(i16, str);
                }
            } catch (Throwable th7) {
                w3.d(yVar.m(), "setKVLog parse failed, value:" + ((String) pair.second) + ", error", th7);
            }
        }
    }
}
