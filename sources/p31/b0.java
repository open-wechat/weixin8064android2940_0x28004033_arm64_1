package p31;

import com.hilive.mediasdk.LoadDelegate;

/* loaded from: classes6.dex */
public class b0 implements LoadDelegate.ILoadLibrary {
    public b0(q0 q0Var) {
    }

    @Override // com.hilive.mediasdk.LoadDelegate.ILoadLibrary
    public void loadLibrary(String str) {
        q0.class.getClassLoader();
        eo.d0.n(str);
    }

    @Override // com.hilive.mediasdk.LoadDelegate.ILoadLibrary
    public void loadLibrary(String str, ClassLoader classLoader) {
        eo.d0.n(str);
    }
}
