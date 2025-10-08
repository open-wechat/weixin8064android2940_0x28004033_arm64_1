package com.tencent.unit_rc;

import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oa.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\b&\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0086 J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0000H\u0086 R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u000e\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/unit_rc/BaseObject;", "Lcom/tencent/unit_rc/BaseObjectDef;", "", "isProxy", "", b.INDEX, "Loh5/f0;", "notifyFieldUpdated", "strongBaseRC", "weakBaseRC", "", "strongPointer", "J", "getStrongPointer", "()J", "weakPointer", "getWeakPointer", "getCppPointer", "cppPointer", "<init>", "()V", "Companion", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes9.dex */
public abstract class BaseObject implements BaseObjectDef {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long strongPointer;
    private final long weakPointer;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\r"}, d2 = {"Lcom/tencent/unit_rc/BaseObject$Companion;", "", "", "nativePointer", "", b.INDEX, "Loh5/f0;", "nativeNotifyFieldUpdated", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "notifyFieldUpdated", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final native void nativeNotifyFieldUpdated(long j16, int i16);

        public final void notifyFieldUpdated(BaseObjectDef obj, int i16) {
            o.g(obj, "obj");
            long strongPointer = obj.getStrongPointer();
            if (strongPointer == 0) {
                strongPointer = obj.getWeakPointer();
            }
            nativeNotifyFieldUpdated(strongPointer, i16);
        }
    }

    public final long getCppPointer() {
        if (getStrongPointer() != 0) {
            return getStrongPointer();
        }
        if (getWeakPointer() != 0) {
            return getWeakPointer();
        }
        return 0L;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getStrongPointer() {
        return this.strongPointer;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getWeakPointer() {
        return this.weakPointer;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public boolean isProxy() {
        return false;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        INSTANCE.nativeNotifyFieldUpdated(getCppPointer(), i16);
    }

    public final native BaseObject strongBaseRC();

    public final native BaseObject weakBaseRC();
}
