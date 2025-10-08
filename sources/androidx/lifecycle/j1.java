package androidx.lifecycle;

/* loaded from: classes11.dex */
public class j1 {

    /* renamed from: a */
    public final f1 f7307a;

    /* renamed from: b */
    public final l1 f7308b;

    /* JADX WARN: Illegal instructions before constructor call */
    public j1(m1 m1Var) {
        f1 defaultViewModelProviderFactory;
        l1 viewModel = m1Var.getViewModel();
        if (m1Var instanceof k) {
            defaultViewModelProviderFactory = ((k) m1Var).getDefaultViewModelProviderFactory();
        } else {
            if (h1.f7305a == null) {
                h1.f7305a = new h1();
            }
            defaultViewModelProviderFactory = h1.f7305a;
        }
        this(viewModel, defaultViewModelProviderFactory);
    }

    public c1 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c1 b(String str, Class cls) {
        boolean z16;
        l1 l1Var = this.f7308b;
        c1 c1Var = (c1) l1Var.f7311a.get(str);
        boolean zIsInstance = cls.isInstance(c1Var);
        f1 f1Var = this.f7307a;
        if (!zIsInstance) {
            c1 c1VarB = f1Var instanceof g1 ? ((g1) f1Var).b(str, cls) : f1Var.a(cls);
            c1 c1Var2 = (c1) l1Var.f7311a.put(str, c1VarB);
            if (c1Var2 != null) {
                c1Var2.onCleared();
            }
            return c1VarB;
        }
        if (f1Var instanceof i1) {
            x0 x0Var = (x0) ((i1) f1Var);
            h5.b bVar = x0Var.f7341e;
            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) c1Var.getTag("androidx.lifecycle.savedstate.vm.tag");
            if (savedStateHandleController != null && !(z16 = savedStateHandleController.f7265e)) {
                if (z16) {
                    throw new IllegalStateException("Already attached to lifecycleOwner");
                }
                savedStateHandleController.f7265e = true;
                o oVar = x0Var.f7340d;
                oVar.a(savedStateHandleController);
                bVar.b(savedStateHandleController.f7264d, savedStateHandleController.f7266f.f7334d);
                SavedStateHandleController.a(bVar, oVar);
            }
        }
        return c1Var;
    }

    public j1(m1 m1Var, f1 f1Var) {
        this(m1Var.getViewModel(), f1Var);
    }

    public j1(l1 l1Var, f1 f1Var) {
        this.f7307a = f1Var;
        this.f7308b = l1Var;
    }
}
