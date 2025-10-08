package o30;

import com.tencent.mm.storage.i8;
import oh5.f0;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f316254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i8 i8Var, r rVar) {
        super(0);
        this.f316254d = i8Var;
        this.f316255e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        i8 i8Var = this.f316254d;
        if (i8Var != null) {
            r.Ca(this.f316255e, i8Var);
        }
        return f0.f319900a;
    }
}
