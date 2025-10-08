package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class w0 implements h5.c {
    public void a(h5.f fVar) throws NoSuchMethodException, SecurityException {
        boolean z16;
        if (!(fVar instanceof m1)) {
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
        l1 viewModel = ((m1) fVar).getViewModel();
        h5.b savedStateRegistry = fVar.getSavedStateRegistry();
        viewModel.getClass();
        Iterator it = new HashSet(viewModel.f7311a.keySet()).iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) viewModel.f7311a.get((String) it.next());
            o lifecycle = fVar.getLifecycle();
            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) c1Var.getTag("androidx.lifecycle.savedstate.vm.tag");
            if (savedStateHandleController != null && !(z16 = savedStateHandleController.f7265e)) {
                if (z16) {
                    throw new IllegalStateException("Already attached to lifecycleOwner");
                }
                savedStateHandleController.f7265e = true;
                lifecycle.a(savedStateHandleController);
                savedStateRegistry.b(savedStateHandleController.f7264d, savedStateHandleController.f7266f.f7334d);
                SavedStateHandleController.a(savedStateRegistry, lifecycle);
            }
        }
        if (new HashSet(viewModel.f7311a.keySet()).isEmpty()) {
            return;
        }
        savedStateRegistry.c(w0.class);
    }
}
