package ti4;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import g32.w3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONObject;
import pp2.oa;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f364808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f364809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f364810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f364811g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f364812h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, JSONObject jSONObject, LifecycleScope lifecycleScope, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f364809e = context;
        this.f364810f = jSONObject;
        this.f364811g = lifecycleScope;
        this.f364812h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f364809e, this.f364810f, this.f364811g, this.f364812h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364808d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fp2.i iVar = (fp2.i) ((oa) n0.c(oa.class));
            iVar.getClass();
            Context context = this.f364809e;
            kotlin.jvm.internal.o.g(context, "context");
            JSONObject json = this.f364810f;
            kotlin.jvm.internal.o.g(json, "json");
            zk5.w wVarA = zk5.z.a(0, null, null, 7, null);
            m2.j("Finder.WebSearchService", "[getFinderItemDetail] " + json, null);
            try {
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string2 = json.has("feedid") ? json.getString("feedid") : null;
            long jY = ah0.v.Y(string2);
            try {
                string = json.has("nonceid") ? json.getString("nonceid") : null;
            } catch (Exception e17) {
                m2.m("safeGetString", "", e17);
                string = null;
            }
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            ma5.g gVarJ = new w3(jY, string, 1100001, 2, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j();
            gVarJ.m((MMActivity) context);
            gVarJ.i(new fp2.h(context, wVarA, iVar));
            kotlinx.coroutines.flow.j jVarF = kotlinx.coroutines.flow.l.f(wVarA);
            e eVar = new e(this.f364811g, this.f364812h);
            this.f364808d = 1;
            if (((kotlinx.coroutines.flow.e) jVarF).a(eVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
