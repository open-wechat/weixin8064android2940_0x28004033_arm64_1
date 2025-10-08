package j1;

import java.util.List;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f275580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f275581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f275582f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(y0 y0Var, List list, i4 i4Var, t2 t2Var) {
        super(0);
        this.f275580d = y0Var;
        this.f275581e = list;
        this.f275582f = i4Var;
    }

    @Override // di5.a
    public Object invoke() {
        List list = this.f275581e;
        i4 i4Var = this.f275582f;
        y0 y0Var = this.f275580d;
        List list2 = y0Var.f275862f;
        try {
            y0Var.f275862f = list;
            i4 i4Var2 = y0Var.E;
            int[] iArr = y0Var.f275871o;
            y0Var.f275871o = null;
            try {
                y0Var.E = i4Var;
                throw null;
            } finally {
            }
        } catch (Throwable th6) {
            y0Var.f275862f = list2;
            throw th6;
        }
    }
}
