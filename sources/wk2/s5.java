package wk2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.p7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.hn2;

/* loaded from: classes3.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f393071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f393072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f393073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f393074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u5 f393075h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ hn2 f393076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(com.tencent.mm.sdk.platformtools.r4 r4Var, String str, long j16, u5 u5Var, hn2 hn2Var, Continuation continuation) {
        super(2, continuation);
        this.f393072e = r4Var;
        this.f393073f = str;
        this.f393074g = j16;
        this.f393075h = u5Var;
        this.f393076i = hn2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f393072e, this.f393073f, this.f393074g, this.f393075h, this.f393076i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393071d;
        u5 u5Var = this.f393075h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f393072e.putLong(this.f393073f, this.f393074g);
            Context context = u5Var.f393096e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            zk2.m mVar = new zk2.m(context);
            View viewInflate = LayoutInflater.from(u5Var.f393096e.getContext()).inflate(R.layout.azh, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.kl7);
            TextView textView = (TextView) viewInflate.findViewById(R.id.kln);
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
            v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
            hn2 hn2Var = this.f393076i;
            String string = hn2Var.getString(0);
            if (string == null) {
                string = "";
            }
            gj0.c cVarA = m1Var.a(((p7) d5Var).aa(string, f40.f119622f));
            kotlin.jvm.internal.o.d(imageView);
            ((gj0.b) cVarA).c(imageView);
            textView.setText(hn2Var.getString(1));
            ViewGroup viewGroup = mVar.f445647f;
            viewGroup.removeAllViews();
            viewGroup.addView(viewInflate);
            mVar.a(u5Var.q());
            u5Var.G = mVar;
            u5Var.f393095d.W = true;
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.G, null, null, null, null, null, 0, 0L, null, null, null, null, false, null, 16376, null);
            long integer = hn2Var.getInteger(2) * 1000;
            this.f393071d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zk2.m mVar2 = u5Var.G;
        if (mVar2 != null) {
            mVar2.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
