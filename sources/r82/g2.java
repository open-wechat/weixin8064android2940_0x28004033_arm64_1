package r82;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f343206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2 f343207g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ sq1 f343208h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343209i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(kotlin.jvm.internal.h0 h0Var, boolean z16, o2 o2Var, sq1 sq1Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f343205e = h0Var;
        this.f343206f = z16;
        this.f343207g = o2Var;
        this.f343208h = sq1Var;
        this.f343209i = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f343205e, this.f343206f, this.f343207g, this.f343208h, this.f343209i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343204d;
        sq1 sq1Var = this.f343208h;
        o2 o2Var = this.f343207g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f343204d = 1;
            if (kotlinx.coroutines.j1.b(60000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                o2 o2Var2 = this.f343207g;
                kotlin.jvm.internal.h0 h0Var = this.f343209i;
                o2.N3(o2Var2, false, (JSONObject) h0Var.f292782d, 60000L, this.f343208h);
                v82.f fVarY3 = o2Var.Y3();
                String unique_id = sq1Var.f410093e;
                kotlin.jvm.internal.o.f(unique_id, "unique_id");
                fVarY3.B3(unique_id, v82.b.f380211p, new f2(h0Var));
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        q2 q2Var = (q2) this.f343205e.f292782d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        StringBuilder sb6 = new StringBuilder("timeout, mainSinger: ");
        boolean z16 = this.f343206f;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
        if (!z16) {
            List list = (List) ((g3) o2Var.e4().A).getValue();
            if (list != null) {
                o2Var.j4(list, false);
            }
            return oh5.f0.f319900a;
        }
        String string = o2Var.B3().getResources().getString(R.string.f47481mj3);
        this.f343204d = 2;
        if (o2Var.g4(sq1Var, string, this) == aVar) {
            return aVar;
        }
        o2 o2Var22 = this.f343207g;
        kotlin.jvm.internal.h0 h0Var2 = this.f343209i;
        o2.N3(o2Var22, false, (JSONObject) h0Var2.f292782d, 60000L, this.f343208h);
        v82.f fVarY32 = o2Var.Y3();
        String unique_id2 = sq1Var.f410093e;
        kotlin.jvm.internal.o.f(unique_id2, "unique_id");
        fVarY32.B3(unique_id2, v82.b.f380211p, new f2(h0Var2));
        return oh5.f0.f319900a;
    }
}
