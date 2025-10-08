package ws2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import nt0.kc;
import oh5.f0;
import ph5.n0;
import rg0.j1;
import wq4.x46;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f416911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f416912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ is2.j f416913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, Context context, is2.j jVar) {
        super(1);
        this.f416911d = xVar;
        this.f416912e = context;
        this.f416913f = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        os2.a it = (os2.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ft4.d dVar = it.f233567d;
        if (dVar != null && (dVar instanceof tc0.c)) {
            tc0.c cVar = (tc0.c) dVar;
            x xVar = this.f416911d;
            boolean zB = kotlin.jvm.internal.o.b(cVar.f363449b, xVar.f416922i);
            boolean z17 = cVar.f363453f;
            if (zB) {
                long j16 = xVar.f416923m;
                long j17 = cVar.f363450c;
                if (j17 == j16) {
                    xVar.f416925o = kc.c();
                    m2.j("MicroMsg.FTSRelevantSearchUIUnit", "[fts][sug] uiunit pardus end hasUpdated:" + xVar.f416927q + ", hitLocal:" + z17 + ", searchId=" + j17, null);
                    synchronized (xVar.f416927q) {
                        if (xVar.f416927q.get()) {
                            z16 = true;
                        } else {
                            xVar.f416927q.set(true);
                            z16 = false;
                        }
                    }
                    if (!z16) {
                        xVar.f416924n = z17;
                        if (!z17) {
                            xVar.f416926p = cVar.f363452e;
                            String str = cVar.f363454g;
                            kotlin.jvm.internal.o.g(str, "<set-?>");
                            xVar.f416928r = str;
                            String str2 = xVar.f416922i;
                            LinkedList linkedList = xVar.f416926p;
                            Context context = this.f416912e;
                            kotlin.jvm.internal.o.g(context, "context");
                            d05.z zVar = d05.z.f207384a;
                            boolean z18 = context instanceof AppCompatActivity;
                            if (!z18) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                            c1 c1VarA = zVar.a(appCompatActivity).a(ns2.g.class);
                            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                            if (((ns2.g) c1VarA).R3()) {
                                if (!(linkedList == null || linkedList.isEmpty()) && kotlin.jvm.internal.o.b(((x46) n0.V(linkedList)).f414009d, str2)) {
                                    m2.j("MicroMsg.FTSRelevantSearchUIUnit", "[fts] removeSugItemEqualToQueryAtFirstIfNeeded: " + str2, null);
                                    linkedList.removeFirst();
                                }
                            }
                            if (!z18) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            c1 c1VarA2 = zVar.a(appCompatActivity).a(ns2.g.class);
                            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                            boolean zR3 = ((ns2.g) c1VarA2).R3();
                            int i16 = cVar.f363455h;
                            if (zR3) {
                                if (i16 <= 0) {
                                    i16 = 0;
                                }
                                LinkedList linkedList2 = xVar.f416926p;
                                int size = linkedList2 != null ? linkedList2.size() : 0;
                                if (i16 > size) {
                                    i16 = size;
                                }
                            } else {
                                if (1 >= i16) {
                                    i16 = 1;
                                }
                                LinkedList linkedList3 = xVar.f416926p;
                                int size2 = linkedList3 != null ? linkedList3.size() : 1;
                                if (i16 > size2) {
                                    i16 = size2;
                                }
                            }
                            xVar.f416929s = i16;
                            long j18 = xVar.f416923m;
                            String str3 = xVar.f416922i;
                            if (str3 == null) {
                                str3 = "";
                            }
                            Context context2 = xVar.f272324e;
                            if (context2 instanceof BaseMvvmActivity) {
                                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity");
                                ft4.f stateCenter = ((BaseMvvmActivity) context2).getStateCenter();
                                if (stateCenter != null) {
                                    stateCenter.v(new tc0.j(j18, str3, false));
                                }
                            }
                        }
                        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
                        if (lifecycleScope != null) {
                            o0 o0Var = p1.f293214a;
                            kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new t(this.f416913f, xVar, null), 2, null);
                        }
                    }
                }
            }
            cVar.f233568a = new tc0.d(z17);
        }
        return f0.f319900a;
    }
}
