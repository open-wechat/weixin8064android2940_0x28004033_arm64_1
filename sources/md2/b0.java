package md2;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.coroutines.Continuation;
import wq4.d24;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f303951d;

    /* renamed from: e, reason: collision with root package name */
    public int f303952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f303953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuItem f303954g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.n f303955h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d24 f303956i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f303957m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d24 f303958n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(com.tencent.mm.ui.widget.dialog.i1 i1Var, MenuItem menuItem, us4.n nVar, d24 d24Var, AppCompatActivity appCompatActivity, d24 d24Var2, Continuation continuation) {
        super(2, continuation);
        this.f303953f = i1Var;
        this.f303954g = menuItem;
        this.f303955h = nVar;
        this.f303956i = d24Var;
        this.f303957m = appCompatActivity;
        this.f303958n = d24Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f303953f, this.f303954g, this.f303955h, this.f303956i, this.f303957m, this.f303958n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
