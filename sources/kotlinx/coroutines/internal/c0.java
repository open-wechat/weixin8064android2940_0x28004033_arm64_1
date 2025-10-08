package kotlinx.coroutines.internal;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f293136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f293137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th5.l f293138f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.l lVar, Object obj, th5.l lVar2) {
        super(1);
        this.f293136d = lVar;
        this.f293137e = obj;
        this.f293138f = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        v0 v0VarA = d0.a(this.f293136d, this.f293137e, null);
        if (v0VarA != null) {
            kotlinx.coroutines.t0.a(this.f293138f, v0VarA);
        }
        return oh5.f0.f319900a;
    }
}
