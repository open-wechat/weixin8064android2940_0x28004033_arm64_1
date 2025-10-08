package n22;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.finder.service.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.finder.POIFlutterDataReport;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f308254d;

    /* renamed from: e, reason: collision with root package name */
    public int f308255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308256f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f308257g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderFlutterPOIActivity finderFlutterPOIActivity, Map map, Continuation continuation) {
        super(2, continuation);
        this.f308256f = finderFlutterPOIActivity;
        this.f308257g = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f308256f, this.f308257g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objAa;
        FinderFlutterPOIActivity finderFlutterPOIActivity;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308255e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = this.f308256f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroup = (ViewGroup) finderFlutterPOIActivity2.findViewById(R.id.rl7);
            if (viewGroup == null) {
                return f0Var;
            }
            int a16 = finderFlutterPOIActivity2.getA();
            int i17 = finderFlutterPOIActivity2.E;
            AppCompatActivity context = finderFlutterPOIActivity2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderFlutterPOIActivity2.f96077s = new l0(a16, i17, context, finderFlutterPOIActivity2);
            v4 v4Var = (v4) bv4.n0.c(v4.class);
            androidx.lifecycle.o lifecycle = finderFlutterPOIActivity2.getContext().getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
            l0 l0Var = finderFlutterPOIActivity2.f96077s;
            kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type io.flutter.embedding.engine.plugins.FlutterPlugin");
            List listC = ph5.b0.c(l0Var);
            Map map = this.f308257g;
            this.f308254d = finderFlutterPOIActivity2;
            this.f308255e = 1;
            objAa = v4Var.aa(viewGroup, lifecycle, "poi", finderFlutterPOIActivity2, listC, map, this);
            if (objAa == aVar) {
                return aVar;
            }
            finderFlutterPOIActivity = finderFlutterPOIActivity2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FinderFlutterPOIActivity finderFlutterPOIActivity3 = (FinderFlutterPOIActivity) this.f308254d;
            ResultKt.throwOnFailure(obj);
            finderFlutterPOIActivity = finderFlutterPOIActivity3;
            objAa = obj;
        }
        int i18 = FinderFlutterPOIActivity.f96068v1;
        finderFlutterPOIActivity.getClass();
        POIFlutterDataReport pOIFlutterDataReportB7 = finderFlutterPOIActivity2.b7();
        if (pOIFlutterDataReportB7 != null) {
            pOIFlutterDataReportB7.setIsExpanded(finderFlutterPOIActivity2.V, o0.a("setIsExpand"));
        }
        if (finderFlutterPOIActivity2.H) {
            FinderFlutterPOIActivity.V6(finderFlutterPOIActivity2, 1.0f, false, false);
        }
        if (finderFlutterPOIActivity2.f96089z || finderFlutterPOIActivity2.H) {
            FinderFlutterPOIActivity.T6(finderFlutterPOIActivity2);
        } else if (finderFlutterPOIActivity2.Y) {
            l0 l0Var2 = finderFlutterPOIActivity2.f96077s;
            if ((l0Var2 != null ? l0Var2.f308310o : 0L) == 0) {
                m2.j("MicroMsg.FinderFlutterPOIActivity", "Start prefetching poi stream", null);
                kw5 kw5Var = finderFlutterPOIActivity2.f96081u;
                if (kw5Var == null) {
                    m2.j("MicroMsg.FinderFlutterPOIActivity", "Skip prefetching poi stream since location is empty", null);
                } else {
                    String string = kw5Var.getString(5);
                    String string2 = kw5Var.getString(3);
                    int intExtra = finderFlutterPOIActivity2.getIntent().getIntExtra("KEY_ENTER_MEDIA_TAB_TYPE", 0);
                    String stringExtra = finderFlutterPOIActivity2.getIntent().getStringExtra("key_bypass_buffer");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    String str = stringExtra;
                    l0 l0Var3 = finderFlutterPOIActivity2.f96077s;
                    if (l0Var3 != null) {
                        l0Var3.g(kw5Var, finderFlutterPOIActivity2.W, finderFlutterPOIActivity2.D, Integer.valueOf(finderFlutterPOIActivity2.E), intExtra, str, new r(string, string2), new s(string, string2));
                    }
                }
            }
        }
        finderFlutterPOIActivity2.Z6();
        return f0Var;
    }
}
