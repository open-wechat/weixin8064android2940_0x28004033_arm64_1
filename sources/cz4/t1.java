package cz4;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f207239d;

    /* renamed from: e */
    public /* synthetic */ Object f207240e;

    /* renamed from: f */
    public final /* synthetic */ u1 f207241f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f207242g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207241f = u1Var;
        this.f207242g = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t1 t1Var = new t1(this.f207241f, this.f207242g, continuation);
        t1Var.f207240e = obj;
        return t1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01b4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
