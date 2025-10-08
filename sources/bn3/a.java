package bn3;

import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f17123d;

    public a(String[] strArr) {
        this.f17123d = strArr;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        String[] strArr = this.f17123d;
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            g4Var.f(i16, strArr[i16]);
        }
    }
}
