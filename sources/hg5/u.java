package hg5;

import android.util.Pair;
import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class u implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f261556a;

    public u(y yVar) {
        this.f261556a = yVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Integer) pair.first).intValue();
        y yVar = this.f261556a;
        if (iIntValue == 0) {
            String strM = yVar.m();
            w3.e(strM);
        } else {
            if (((Integer) pair.first).intValue() == 1) {
                w3.b(yVar.m(), (String) pair.second);
                return;
            }
            if (((Integer) pair.first).intValue() == 2) {
                w3.f(yVar.m(), (String) pair.second);
            } else if (((Integer) pair.first).intValue() == 3) {
                w3.g(yVar.m(), (String) pair.second);
            } else if (((Integer) pair.first).intValue() == 4) {
                w3.c(yVar.m(), (String) pair.second);
            }
        }
    }
}
