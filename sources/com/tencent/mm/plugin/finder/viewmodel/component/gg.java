package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes13.dex */
public final class gg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f126457e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f126458f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f126459g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pg f126460h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f126461i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f126462m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(boolean z16, boolean z17, boolean z18, pg pgVar, boolean z19, boolean z26, Continuation continuation) {
        super(2, continuation);
        this.f126457e = z16;
        this.f126458f = z17;
        this.f126459g = z18;
        this.f126460h = pgVar;
        this.f126461i = z19;
        this.f126462m = z26;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gg(this.f126457e, this.f126458f, this.f126459g, this.f126460h, this.f126461i, this.f126462m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String string;
        String string2;
        al2 al2Var;
        al2 al2Var2;
        al2 al2Var3;
        FeedData feedData;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126456d;
        boolean z16 = this.f126457e;
        pg pgVar = this.f126460h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l52.o0 o0Var = l52.p1.L;
            o0Var.a().f87720d.f87646s = z16;
            l52.p1 p1VarA = o0Var.a();
            boolean z17 = this.f126458f;
            boolean z18 = this.f126459g;
            com.tencent.mm.plugin.finder.feed.model.fa faVar = pgVar.f127400o;
            boolean z19 = this.f126461i;
            this.f126456d = 1;
            obj = l52.p1.B2(p1VarA, z17, false, z18, faVar, z19, this, 2, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            pgVar.f127395g = true;
        }
        pgVar.f127396h = zBooleanValue;
        StringBuilder sb6 = new StringBuilder("addFloatBall: ret=");
        sb6.append(zBooleanValue);
        sb6.append(", needTriggerBack=");
        boolean z26 = this.f126462m;
        sb6.append(z26);
        sb6.append(", isPassive=");
        sb6.append(this.f126458f);
        sb6.append(", addFromSwipe=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
        if (z26 && zBooleanValue) {
            if (!pgVar.C3(true)) {
                Activity activity = pgVar.getContext();
                kotlin.jvm.internal.o.g(activity, "activity");
                d05.z zVar = d05.z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!((pg) zVar.a((AppCompatActivity) activity).a(pg.class)).f127401p) {
                    pg.f127391z = true;
                    com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "resumeFromClickFloatBallAndBack:true", null);
                }
                pgVar.f127401p = true;
                pgVar.getActivity().onBackPressed();
            }
            l52.o0 o0Var2 = l52.p1.L;
            l52.b0 b0VarG2 = o0Var2.a().G2();
            AppCompatActivity context = pgVar.getActivity();
            b0VarG2.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            fk2.p5 p5Var = fk2.p5.f230556a;
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lf0.g gVar = new lf0.g();
            String str = o0Var2.a().C;
            Object objValueOf = "";
            if (str == null) {
                str = "";
            }
            gVar.h("float_frame_id", str);
            l52.q0 q0Var = o0Var2.a().B;
            gVar.h("feedid", (q0Var == null || (feedData = q0Var.f295959h) == null) ? "" : ah0.v.t(feedData.getFeedId()));
            l52.p1 p1Var = b0VarG2.f295861a;
            l52.q0 q0Var2 = p1Var.f295939w;
            if (q0Var2 == null || (al2Var3 = q0Var2.f295955d) == null || (string = al2Var3.getString(2)) == null) {
                string = "";
            }
            gVar.h("source_tabcontextid", string);
            l52.q0 q0Var3 = p1Var.f295939w;
            if (q0Var3 == null || (al2Var2 = q0Var3.f295955d) == null || (string2 = al2Var2.getString(1)) == null) {
                string2 = "";
            }
            gVar.h("source_contextid", string2);
            l52.q0 q0Var4 = p1Var.f295939w;
            if (q0Var4 != null && (al2Var = q0Var4.f295955d) != null) {
                objValueOf = Integer.valueOf(al2Var.getInteger(5));
            }
            gVar.h("source_commentscene", objValueOf);
            fk2.p5.e(p5Var, al2VarJ3, "button_create_float_frame", 1, gVar, false, 16, null);
        }
        return oh5.f0.f319900a;
    }
}
