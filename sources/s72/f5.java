package s72;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import kotlin.coroutines.Continuation;
import wq4.e36;

/* loaded from: classes2.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352947d;

    /* renamed from: e */
    public int f352948e;

    /* renamed from: f */
    public final /* synthetic */ e36 f352949f;

    /* renamed from: g */
    public final /* synthetic */ MMPAGView f352950g;

    /* renamed from: h */
    public final /* synthetic */ g5 f352951h;

    /* renamed from: i */
    public final /* synthetic */ View f352952i;

    /* renamed from: m */
    public final /* synthetic */ int f352953m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(e36 e36Var, MMPAGView mMPAGView, g5 g5Var, View view, int i16, Continuation continuation) {
        super(2, continuation);
        this.f352949f = e36Var;
        this.f352950g = mMPAGView;
        this.f352951h = g5Var;
        this.f352952i = view;
        this.f352953m = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f352949f, this.f352950g, this.f352951h, this.f352952i, this.f352953m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x018b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.f5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
