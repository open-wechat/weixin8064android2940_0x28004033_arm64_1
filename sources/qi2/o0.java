package qi2;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.k9;
import wq4.al2;

/* loaded from: classes9.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f337399d;

    /* renamed from: e */
    public final /* synthetic */ u0 f337400e;

    /* renamed from: f */
    public final /* synthetic */ View f337401f;

    /* renamed from: g */
    public final /* synthetic */ int f337402g;

    /* renamed from: h */
    public final /* synthetic */ long f337403h;

    /* renamed from: i */
    public final /* synthetic */ String f337404i;

    /* renamed from: m */
    public final /* synthetic */ boolean f337405m;

    /* renamed from: n */
    public final /* synthetic */ boolean f337406n;

    /* renamed from: o */
    public final /* synthetic */ String f337407o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(u0 u0Var, View view, int i16, long j16, String str, boolean z16, boolean z17, String str2, Continuation continuation) {
        super(2, continuation);
        this.f337400e = u0Var;
        this.f337401f = view;
        this.f337402g = i16;
        this.f337403h = j16;
        this.f337404i = str;
        this.f337405m = z16;
        this.f337406n = z17;
        this.f337407o = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f337400e, this.f337401f, this.f337402g, this.f337403h, this.f337404i, this.f337405m, this.f337406n, this.f337407o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337399d;
        View view = this.f337401f;
        u0 u0Var = this.f337400e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("Finder.FinderPaidCollectionPayUIC", "doPay", null);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int i17 = this.f337402g;
            long j16 = this.f337403h;
            String str = this.f337404i;
            String str2 = this.f337407o;
            if (str2 == null) {
                str2 = u0Var.f337439d;
            }
            this.f337399d = 1;
            u0Var.getClass();
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
            m2.j("Finder.FinderPaidCollectionPayUIC", "#orderAndPay authorFinderUsername: " + str + " price: " + i17 + " requestId:" + string + " commentScene:" + al2VarJ3.getInteger(5) + " sourceFeedId:" + str2, null);
            objD3 = this.f337405m ? u0Var.D3(al2VarJ3, i17, j16, str, string, str2, this) : this.f337406n ? u0Var.E3(al2VarJ3, i17, j16, str, string, str2, this) : new k0(false, "unknown paidCollection type", "", -1);
            if (objD3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD3 = obj;
        }
        k0 k0Var = (k0) objD3;
        if (k0Var.f337372a) {
            u0Var.f337441f = true;
            Activity context2 = u0Var.getContext();
            n0 n0Var = n0.f337397d;
            kotlin.jvm.internal.o.g(context2, "context");
            qp2.f fVar = new qp2.f();
            fVar.f338743c = 0L;
            new WeakReference(context2);
            qp2.q qVar = new qp2.q();
            qVar.f338765d = n0Var;
            qVar.f338767a = new WeakReference(context2);
            fVar.f338742b = qVar;
            u0Var.f337440e = fVar;
            qp2.f fVar2 = u0Var.f337440e;
            if (fVar2 != null) {
                fVar2.a();
            }
            dl2.d0 d0Var = dl2.d0.f214826a;
            dl2.d0.f214827b.put(Long.valueOf(this.f337403h), Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            u0Var.f337441f = false;
            if (view.getContext() != null && k0Var.f337375d != 0) {
                Context context3 = view.getContext();
                int i18 = c4.f198366n;
                b4 b4Var = new b4(context3);
                b4Var.f198353c = view.getContext().getString(R.string.lq7);
                b4Var.b(R.raw.icons_filled_info);
                b4Var.c();
            }
        }
        return oh5.f0.f319900a;
    }
}
