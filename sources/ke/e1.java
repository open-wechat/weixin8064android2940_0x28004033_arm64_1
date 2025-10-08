package ke;

import com.tencent.skyline.IRouteBackCallback;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class e1 implements IRouteBackCallback {

    /* renamed from: a */
    public final /* synthetic */ f1 f288594a;

    public e1(f1 f1Var) {
        this.f288594a = f1Var;
    }

    @Override // com.tencent.skyline.IRouteBackCallback
    public void onBack(int i16, int i17) {
        Iterator it = new LinkedList(this.f288594a.f288602d).iterator();
        while (it.hasNext()) {
            ((IRouteBackCallback) it.next()).onBack(i16, i17);
        }
    }

    @Override // com.tencent.skyline.IRouteBackCallback
    public void onBackDone(int i16, int i17) {
        Iterator it = new LinkedList(this.f288594a.f288602d).iterator();
        while (it.hasNext()) {
            ((IRouteBackCallback) it.next()).onBackDone(i16, i17);
        }
    }
}
