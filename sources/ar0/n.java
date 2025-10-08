package ar0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import jr0.z7;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f8760d;

    /* renamed from: e */
    public Object f8761e;

    /* renamed from: f */
    public Object f8762f;

    /* renamed from: g */
    public Object f8763g;

    /* renamed from: h */
    public Object f8764h;

    /* renamed from: i */
    public Object f8765i;

    /* renamed from: m */
    public Object f8766m;

    /* renamed from: n */
    public long f8767n;

    /* renamed from: o */
    public int f8768o;

    /* renamed from: p */
    public /* synthetic */ Object f8769p;

    /* renamed from: q */
    public final /* synthetic */ MaterialImportPreviewFragment f8770q;

    /* renamed from: r */
    public final /* synthetic */ z7 f8771r;

    /* renamed from: s */
    public final /* synthetic */ h0 f8772s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(MaterialImportPreviewFragment materialImportPreviewFragment, z7 z7Var, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f8770q = materialImportPreviewFragment;
        this.f8771r = z7Var;
        this.f8772s = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f8770q, this.f8771r, this.f8772s, continuation);
        nVar.f8769p = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02de  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ar0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
