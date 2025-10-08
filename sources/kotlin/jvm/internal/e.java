package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class e implements ki5.c, Serializable {
    public static final Object NO_RECEIVER = d.f292772d;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ki5.c reflected;
    private final String signature;

    public e(Object obj, Class cls, String str, String str2, boolean z16) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z16;
    }

    @Override // ki5.c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ki5.c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ki5.c compute() {
        ki5.c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        ki5.c cVarComputeReflected = computeReflected();
        this.reflected = cVarComputeReflected;
        return cVarComputeReflected;
    }

    public abstract ki5.c computeReflected();

    @Override // ki5.b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // ki5.c
    public String getName() {
        return this.name;
    }

    public ki5.f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? i0.f292783a.c(cls, "") : i0.a(cls);
    }

    @Override // ki5.c
    public List<ki5.o> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ki5.c getReflected();

    @Override // ki5.c
    public ki5.w getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ki5.c
    public List<ki5.x> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ki5.c
    public ki5.b0 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ki5.c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ki5.c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ki5.c
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
