package r51;

import com.tencent.tencentmap.mapsdk.map.CancelableCallback;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class g implements CancelableCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342114a;

    public g(n1 n1Var) {
        this.f342114a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.CancelableCallback
    public void onCancel() {
        n1 n1Var = this.f342114a;
        ((LinkedList) n1Var.O).poll();
        if (n1Var.O.isEmpty()) {
            return;
        }
        ((Runnable) ((LinkedList) n1Var.O).peek()).run();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.CancelableCallback
    public void onFinish() {
        n1 n1Var = this.f342114a;
        ((LinkedList) n1Var.O).poll();
        if (n1Var.O.isEmpty()) {
            return;
        }
        ((Runnable) ((LinkedList) n1Var.O).peek()).run();
    }
}
