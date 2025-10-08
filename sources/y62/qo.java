package y62;

import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;
import wq4.ko1;

/* loaded from: classes3.dex */
public final class qo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431559d;

    /* renamed from: e, reason: collision with root package name */
    public int f431560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ko1 f431561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f431562g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ to f431563h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f431564i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo(ko1 ko1Var, boolean z16, to toVar, FrameLayout frameLayout, Continuation continuation) {
        super(2, continuation);
        this.f431561f = ko1Var;
        this.f431562g = z16;
        this.f431563h = toVar;
        this.f431564i = frameLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qo(this.f431561f, this.f431562g, this.f431563h, this.f431564i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x033b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1939
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.qo.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
