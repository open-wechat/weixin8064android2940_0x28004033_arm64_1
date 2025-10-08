package cz4;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f207096d;

    /* renamed from: e */
    public /* synthetic */ Object f207097e;

    /* renamed from: f */
    public final /* synthetic */ f1 f207098f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f207099g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207098f = f1Var;
        this.f207099g = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e1 e1Var = new e1(this.f207098f, this.f207099g, continuation);
        e1Var.f207097e = obj;
        return e1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0194  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
