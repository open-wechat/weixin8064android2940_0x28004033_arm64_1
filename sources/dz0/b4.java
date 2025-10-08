package dz0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.FinderPostRouterUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.vt2;

/* loaded from: classes2.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f217071d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f217072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f217073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f217074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f217075h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(String str, Context context, Intent intent, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f217073f = str;
        this.f217074g = context;
        this.f217075h = intent;
        this.f217076i = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b4 b4Var = new b4(this.f217073f, this.f217074g, this.f217075h, this.f217076i, continuation);
        b4Var.f217072e = obj;
        return b4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objG;
        kotlinx.coroutines.q2 q2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217071d;
        Context context = this.f217074g;
        kotlin.jvm.internal.h0 h0Var = this.f217076i;
        String str = this.f217073f;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d((kotlinx.coroutines.x0) this.f217072e, null, null, new z3(h0Var, context, null), 3, null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            a4 a4Var = new a4(str, null);
            this.f217072e = q2VarD;
            this.f217071d = 1;
            objG = kotlinx.coroutines.l.g(o0Var, a4Var, this);
            if (objG == aVar) {
                return aVar;
            }
            q2Var = q2VarD;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q2Var = (kotlinx.coroutines.q2) this.f217072e;
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) objG;
        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var.f292782d = null;
        vt2 vt2Var = fVar instanceof vt2 ? (vt2) fVar : null;
        if (vt2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterFinderAIGCGeneratePreviewUI " + str + " >> task is null " + vt2Var, null);
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.o87);
            b4Var.c();
        } else {
            ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).da(true);
            Intent intent = this.f217075h;
            intent.putExtra("key_finder_post_from", 29);
            intent.putExtra("KEY_FINDER_POST_DRAFT_LOCAL_ID", ah0.v.Y(str));
            intent.putExtra("KEY_POST_VIDEO_TEMPLATE", vt2Var.toByteArray());
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            if (intent != null) {
                if (gp.b.g(context2) || gp.b.C(context2) || gp.b.v(context2) || gp.b.c(context2, true)) {
                    com.tencent.mm.sdk.platformtools.m2.j("LogPost.FinderPostChecker", "camera check false", null);
                    z16 = false;
                }
                if (z16) {
                    fk2.k2 k2Var = fk2.k2.f230402a;
                    k2Var.V(k2Var.i(context2, 104, false));
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(rg0.j1.b().j());
                    sb6.append('_');
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    sb6.append(System.currentTimeMillis());
                    String string = sb6.toString();
                    k2Var.S(string, null);
                    k2Var.Q(string);
                    fz.e(jz.f126821y1, context2, intent, 0L, null, 0, 0, false, 0, 252, null);
                    intent.putExtra("key_finder_post_id", string);
                    String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                    if (strYa == null) {
                        strYa = "";
                    }
                    intent.putExtra("key_finder_session_id", strYa);
                    intent.putExtra("key_maas_entrance", 10);
                    intent.putExtra("key_finder_post_router", 17);
                    intent.putExtra("key_finder_post_from", 29);
                    Intent intentB = np2.c.b(context2, FinderPostRouterUI.class, intent, false, false, 24, null);
                    ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ya("FinderAsyncAigc", 104, 0, string, true);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentB);
                    Collections.reverse(arrayList);
                    ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderAIGCGeneratePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context2, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderAIGCGeneratePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    if (context2 instanceof Activity) {
                        ((Activity) context2).overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderPostRouterUI cameraCheck false!", null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
