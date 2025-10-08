package kb2;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements k0 {

    /* renamed from: d */
    public final /* synthetic */ b0 f288152d;

    public x(b0 b0Var) {
        this.f288152d = b0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        m2.j("MicIntercomPlugin", "micInterListLiveData: " + arrayList, null);
        int size = arrayList.size();
        b0 b0Var = this.f288152d;
        if (size > 0) {
            b0Var.K0(0);
        } else {
            b0Var.K0(8);
        }
        b0Var.f288102r.a().postValue(arrayList);
    }
}
