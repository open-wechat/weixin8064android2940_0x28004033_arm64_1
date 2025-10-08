package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g3 extends al5.b implements i2, j, al5.h0 {
    private volatile /* synthetic */ Object _state;

    /* renamed from: h */
    public int f292922h;

    public g3(Object obj) {
        this._state = obj;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:100:0x009c A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:84:0x0042, B:98:0x0098, B:100:0x009c, B:102:0x00a1, B:112:0x00c2, B:117:0x00da, B:118:0x00f2, B:123:0x0102, B:125:0x0106, B:126:0x010d, B:121:0x00fc, B:104:0x00a7, B:108:0x00ae, B:89:0x0061, B:92:0x0073, B:97:0x0087), top: B:133:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00a1 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:84:0x0042, B:98:0x0098, B:100:0x009c, B:102:0x00a1, B:112:0x00c2, B:117:0x00da, B:118:0x00f2, B:123:0x0102, B:125:0x0106, B:126:0x010d, B:121:0x00fc, B:104:0x00a7, B:108:0x00ae, B:89:0x0061, B:92:0x0073, B:97:0x0087), top: B:133:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00da A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:84:0x0042, B:98:0x0098, B:100:0x009c, B:102:0x00a1, B:112:0x00c2, B:117:0x00da, B:118:0x00f2, B:123:0x0102, B:125:0x0106, B:126:0x010d, B:121:0x00fc, B:104:0x00a7, B:108:0x00ae, B:89:0x0061, B:92:0x0073, B:97:0x0087), top: B:133:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0017  */
    @Override // kotlinx.coroutines.flow.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlinx.coroutines.flow.k r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.g3.a(kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // al5.h0
    public j b(th5.l lVar, int i16, zk5.u uVar) {
        return ((((i16 >= 0 && i16 < 2) || i16 == -2) && uVar == zk5.u.DROP_OLDEST) || ((i16 == 0 || i16 == -3) && uVar == zk5.u.SUSPEND)) ? this : new al5.o(this, lVar, i16, uVar);
    }

    @Override // kotlinx.coroutines.flow.h2
    public void d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.h2
    public boolean e(Object obj) {
        i(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.h2, kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        i(obj);
        return oh5.f0.f319900a;
    }

    @Override // al5.b
    public al5.d f() {
        return new i3();
    }

    @Override // al5.b
    public al5.d[] g(int i16) {
        return new i3[i16];
    }

    @Override // kotlinx.coroutines.flow.e3
    public Object getValue() {
        kotlinx.coroutines.internal.l0 l0Var = al5.k0.f4218a;
        Object obj = this._state;
        if (obj == l0Var) {
            return null;
        }
        return obj;
    }

    public void i(Object obj) {
        if (obj == null) {
            obj = al5.k0.f4218a;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i16;
        al5.d[] dVarArr;
        kotlinx.coroutines.internal.l0 l0Var;
        boolean z16;
        boolean z17;
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !kotlin.jvm.internal.o.b(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.o.b(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i17 = this.f292922h;
            if ((i17 & 1) != 0) {
                this.f292922h = i17 + 2;
                return true;
            }
            int i18 = i17 + 1;
            this.f292922h = i18;
            al5.d[] dVarArr2 = this.f4181d;
            while (true) {
                i3[] i3VarArr = (i3[]) dVarArr2;
                if (i3VarArr != null) {
                    for (i3 i3Var : i3VarArr) {
                        if (i3Var != null) {
                            while (true) {
                                Object obj4 = i3Var._state;
                                if (obj4 != null && obj4 != (l0Var = h3.f292930b)) {
                                    kotlinx.coroutines.internal.l0 l0Var2 = h3.f292929a;
                                    if (obj4 != l0Var2) {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i3.f292944a;
                                        while (true) {
                                            if (atomicReferenceFieldUpdater.compareAndSet(i3Var, obj4, l0Var2)) {
                                                z17 = true;
                                                break;
                                            }
                                            if (atomicReferenceFieldUpdater.get(i3Var) != obj4) {
                                                z17 = false;
                                                break;
                                            }
                                        }
                                        if (z17) {
                                            Result.Companion companion = Result.INSTANCE;
                                            ((kotlinx.coroutines.r) obj4).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
                                            break;
                                        }
                                    } else {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i3.f292944a;
                                        while (true) {
                                            if (atomicReferenceFieldUpdater2.compareAndSet(i3Var, obj4, l0Var)) {
                                                z16 = true;
                                                break;
                                            }
                                            if (atomicReferenceFieldUpdater2.get(i3Var) != obj4) {
                                                z16 = false;
                                                break;
                                            }
                                        }
                                        if (z16) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i16 = this.f292922h;
                    if (i16 == i18) {
                        this.f292922h = i18 + 1;
                        return true;
                    }
                    dVarArr = this.f4181d;
                }
                dVarArr2 = dVarArr;
                i18 = i16;
            }
        }
    }
}
