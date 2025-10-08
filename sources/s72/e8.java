package s72;

import android.view.View;
import kotlin.coroutines.Continuation;
import wq4.m36;

/* loaded from: classes2.dex */
public final class e8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352923d;

    /* renamed from: e */
    public int f352924e;

    /* renamed from: f */
    public final /* synthetic */ m36 f352925f;

    /* renamed from: g */
    public final /* synthetic */ l8 f352926g;

    /* renamed from: h */
    public final /* synthetic */ sf2.f1 f352927h;

    /* renamed from: i */
    public final /* synthetic */ c75.s0 f352928i;

    /* renamed from: m */
    public final /* synthetic */ m36 f352929m;

    /* renamed from: n */
    public final /* synthetic */ View f352930n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(m36 m36Var, l8 l8Var, sf2.f1 f1Var, c75.s0 s0Var, m36 m36Var2, View view, Continuation continuation) {
        super(2, continuation);
        this.f352925f = m36Var;
        this.f352926g = l8Var;
        this.f352927h = f1Var;
        this.f352928i = s0Var;
        this.f352929m = m36Var2;
        this.f352930n = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e8(this.f352925f, this.f352926g, this.f352927h, this.f352928i, this.f352929m, this.f352930n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x021e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.e8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
