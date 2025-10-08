package fw;

import com.tencent.mm.modelimage.m;
import d30.b0;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f233899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f233900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b0 b0Var, b bVar) {
        super(1);
        this.f233899d = b0Var;
        this.f233900e = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((m) this.f233899d).d(this.f233900e);
        return f0.f319900a;
    }
}
