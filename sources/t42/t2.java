package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ u2 f361245d;

    /* renamed from: e */
    public final /* synthetic */ boolean f361246e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f361247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(u2 u2Var, boolean z16, c75.s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f361245d = u2Var;
        this.f361246e = z16;
        this.f361247f = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f361245d, this.f361246e, this.f361247f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u2 u2Var = this.f361245d;
        String str = u2Var.f361279v;
        StringBuilder sb6 = new StringBuilder("actual show account around view ");
        boolean z16 = this.f361246e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        View view = u2Var.f12655d;
        View viewFindViewById = view != null ? view.findViewById(R.id.m3n) : null;
        if (viewFindViewById != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperAccountAroundObserver$updateShowAccountAroundView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/component/FeedJumperAccountAroundObserver$updateShowAccountAroundView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            u2Var.C(8);
            return f0Var;
        }
        u2Var.C(0);
        int i17 = u2Var.f12661m;
        c75.s0 s0Var = this.f361247f;
        if (i17 == 39) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            sf2.m2.f355463f.a().g(u2Var.f12657f, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m, sf2.f2.f355346h);
        }
        if (u2Var.f361280w != null) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long j16 = u2Var.f12657f;
            u2Var.getClass();
            y42.l0 l0Var = u2Var.f361280w;
            kotlin.jvm.internal.o.d(l0Var);
            f3Var.aa(context2, j16, "operational_jumpinfo", l0Var);
        }
        return f0Var;
    }
}
