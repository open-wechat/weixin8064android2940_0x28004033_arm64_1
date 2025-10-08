package com.tencent.unit_rc;

import com.tencent.unit_rc.cleaner.Cleaner;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/unit_rc/BaseObjectFinalizer;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "Loh5/f0;", "registerObject", "", "nativePointer", "destroy", "Lcom/tencent/unit_rc/cleaner/Cleaner;", "cleaner$delegate", "Loh5/g;", "getCleaner", "()Lcom/tencent/unit_rc/cleaner/Cleaner;", "cleaner", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes15.dex */
public final class BaseObjectFinalizer {
    public static final BaseObjectFinalizer INSTANCE = new BaseObjectFinalizer();

    /* renamed from: cleaner$delegate, reason: from kotlin metadata */
    private static final g cleaner = h.a(BaseObjectFinalizer$cleaner$2.INSTANCE);

    private BaseObjectFinalizer() {
    }

    public static final native void destroy(long j16);

    private final Cleaner getCleaner() {
        Object value = cleaner.getValue();
        o.f(value, "<get-cleaner>(...)");
        return (Cleaner) value;
    }

    public static final void registerObject(BaseObjectDef obj) {
        o.g(obj, "obj");
        final long strongPointer = obj.getStrongPointer();
        INSTANCE.getCleaner().register(obj, new Runnable() { // from class: com.tencent.unit_rc.BaseObjectFinalizer$$a
            @Override // java.lang.Runnable
            public final void run() {
                BaseObjectFinalizer.destroy(strongPointer);
            }
        });
    }
}
