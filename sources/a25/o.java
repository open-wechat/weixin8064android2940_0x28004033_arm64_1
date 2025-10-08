package a25;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import b25.h0;
import b25.j0;
import b25.k0;
import b25.l0;
import b25.w;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.live.LiveSwitchableContainer;
import com.tencent.mm.plugin.media.view.OperationInterceptorLayout;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryDebug;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import hl.a1;
import iw1.e0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i0;
import l43.t;

/* loaded from: classes3.dex */
public final class o implements l43.l, n4.p {

    /* renamed from: d */
    public final View f837d;

    /* renamed from: e */
    public final t f838e;

    /* renamed from: f */
    public int f839f;

    /* renamed from: g */
    public l43.n f840g;

    /* renamed from: h */
    public String f841h;

    /* renamed from: i */
    public OperationInterceptorLayout f842i;

    /* renamed from: m */
    public e f843m;

    /* renamed from: n */
    public final l43.p f844n;

    public o(View itemView, t mediaType) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        this.f837d = itemView;
        this.f838e = mediaType;
        this.f839f = -1;
        this.f841h = "";
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f844n = new l43.p(context);
    }

    @Override // l43.l
    public void B() {
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.B();
        }
    }

    @Override // n4.p
    public void a(n4.r rVar, float f16, float f17) {
        this.f837d.setTranslationX(f16);
    }

    @Override // l43.l
    public void b(l43.r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        this.f839f = bindContext.f295712b;
        e eVar = this.f843m;
        if (eVar != null) {
            eVar.f819g = bindContext;
        }
        this.f841h = bindContext.f295711a.getId();
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.b(bindContext);
        }
        View viewFindViewById = this.f837d.findViewById(R.id.cra);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        int i16 = this.f839f;
        if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMediaGalleryDebug()) == 1) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append("\u3010index\u3011" + i16 + " \n");
            sb6.append("\u3010holder\u3011" + c() + "\n\u3010mediaId\u3011" + this.f841h);
            textView.setText(sb6.toString());
        }
    }

    public final String c() {
        String hexString = Integer.toHexString(hashCode());
        kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
        return hexString;
    }

    public void d(int i16, m eventData) {
        n43.h hVar;
        l43.k kVar;
        kotlin.jvm.internal.o.g(eventData, "eventData");
        ki5.d apiKClass = i0.a(n.class);
        l43.p pVar = this.f844n;
        pVar.getClass();
        kotlin.jvm.internal.o.g(apiKClass, "apiKClass");
        n nVar = (n) pVar.a(ci5.a.b(apiKClass));
        if (nVar != null) {
            l0 l0Var = (l0) nVar;
            b25.n0 n0Var = eventData instanceof b25.n0 ? (b25.n0) eventData : null;
            if (n0Var != null) {
                if (n0Var.f11418a) {
                    s43.c cVar = (s43.c) l0Var.f(s43.c.class);
                    if (cVar != null) {
                        String str = n0Var.f11419b;
                        if (str == null) {
                            str = "";
                        }
                        s43.g gVar = (s43.g) cVar;
                        l43.r rVar = gVar.f295706m;
                        if (rVar != null && (kVar = rVar.f295711a) != null) {
                            gVar.K("applyTranslateResult, path: ".concat(str), new Object[0]);
                            t43.a aVar = (t43.a) gVar.D(t43.a.class);
                            if (aVar != null) {
                                h0 h0Var = (h0) aVar;
                                w wVar = kVar instanceof w ? (w) kVar : null;
                                if (wVar != null) {
                                    String mediaId = kVar.getId();
                                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    q43.l lVar = q43.l.f333085g;
                                    linkedHashMap.put(lVar, str);
                                    q43.f fVar = new q43.f(linkedHashMap, mediaId, "", "", null, new q43.a(), 16, null);
                                    String str2 = (String) fVar.f333063a.get(lVar);
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    fVar.f333066d = str2;
                                    fVar.f333067e = lVar;
                                    z7 z7VarA = z7.a(fVar.c());
                                    String str3 = z7VarA.f199965f;
                                    if (str3 != null) {
                                        String strK = e8.k(str3, false, false);
                                        if (!str3.equals(strK)) {
                                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                        }
                                    }
                                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                                    if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                                        t43.i.N3(h0Var, wVar, t43.e.f361426n, null, null, fVar, 6, null);
                                    } else {
                                        t43.i.N3(h0Var, wVar, t43.e.f361424i, null, null, null, 14, null);
                                    }
                                }
                            }
                            s43.a aVar2 = (s43.a) gVar.f295700d.a(s43.a.class);
                            if (aVar2 != null) {
                                ((b25.t) aVar2).g();
                            }
                        }
                    }
                } else {
                    s43.c cVar2 = (s43.c) l0Var.f(s43.c.class);
                    if (cVar2 != null) {
                        s43.g gVar2 = (s43.g) cVar2;
                        s43.a aVar3 = (s43.a) gVar2.f295700d.a(s43.a.class);
                        if (aVar3 != null) {
                            ((b25.t) aVar3).A();
                        }
                        gVar2.P();
                    }
                }
            }
            k0 k0Var = eventData instanceof k0 ? (k0) eventData : null;
            if (k0Var != null) {
                if (k0Var.f11412a) {
                    s43.a aVar4 = (s43.a) l0Var.f(s43.a.class);
                    if (aVar4 != null) {
                        b25.t tVar = (b25.t) aVar4;
                        tVar.M(tVar, tVar.C);
                    }
                } else {
                    s43.a aVar5 = (s43.a) l0Var.f(s43.a.class);
                    if (aVar5 != null) {
                        ((b25.t) aVar5).A();
                    }
                }
            }
            j0 j0Var = eventData instanceof j0 ? (j0) eventData : null;
            if (j0Var != null) {
                s43.c cVar3 = (s43.c) l0Var.f(s43.c.class);
                if (cVar3 != null) {
                    s43.g gVar3 = (s43.g) cVar3;
                    a1 a1Var = gVar3.f351779o;
                    if (a1Var == null) {
                        kotlin.jvm.internal.o.o("rootVB");
                        throw null;
                    }
                    LiveSwitchableContainer liveSwitchableContainerF = a1Var.f();
                    kotlin.jvm.internal.o.f(liveSwitchableContainerF, "getLiveSwitchableContainer(...)");
                    if (liveSwitchableContainerF.getWidth() > liveSwitchableContainerF.getHeight()) {
                        gVar3.Q(false);
                    } else {
                        gVar3.L();
                    }
                }
                if (j0Var.f11410a || (hVar = (s43.a) l0Var.f(s43.a.class)) == null) {
                    return;
                }
                ((n43.g) hVar).V();
            }
        }
    }

    @Override // l43.l
    public void h() {
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.h();
        }
    }

    @Override // l43.l
    public j53.b k() {
        l43.n nVar = this.f840g;
        if (nVar != null) {
            return nVar.k();
        }
        return null;
    }

    @Override // l43.l
    public j53.e n() {
        return this.f843m;
    }

    @Override // l43.l
    public void onPause() {
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.onPause();
        }
    }

    @Override // l43.l
    public void onResume() {
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.onResume();
        }
    }

    @Override // l43.l
    public void p(float f16) {
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.p(f16);
        }
    }

    @Override // l43.l
    public void recycle() {
        c();
        l43.n nVar = this.f840g;
        if (nVar != null) {
            nVar.recycle();
        }
    }

    @Override // l43.l
    public void s(View parentView) {
        l43.n nVarY0;
        kotlin.jvm.internal.o.g(parentView, "parentView");
        if (this.f840g == null) {
            ki5.d dVarA = i0.a(l43.m.class);
            l43.p pVar = this.f844n;
            l43.m mVar = (l43.m) pVar.c(dVarA);
            k43.i iVar = (k43.i) pVar.c(i0.a(k43.i.class));
            View view = this.f837d;
            View viewFindViewById = view.findViewById(R.id.sf8);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f842i = (OperationInterceptorLayout) viewFindViewById;
            if (mVar != null) {
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                nVarY0 = mVar.y0(context, pVar, this.f838e);
            } else {
                nVarY0 = null;
            }
            this.f840g = nVarY0;
            if (nVarY0 != null) {
                nVarY0.o(c());
            }
            l43.n nVar = this.f840g;
            if (nVar != null) {
                OperationInterceptorLayout operationInterceptorLayout = this.f842i;
                if (operationInterceptorLayout == null) {
                    kotlin.jvm.internal.o.o("interceptorLayout");
                    throw null;
                }
                nVar.s(operationInterceptorLayout);
            }
            OperationInterceptorLayout operationInterceptorLayout2 = this.f842i;
            if (operationInterceptorLayout2 == null) {
                kotlin.jvm.internal.o.o("interceptorLayout");
                throw null;
            }
            l43.n nVar2 = this.f840g;
            kotlin.jvm.internal.o.d(nVar2);
            this.f843m = new e(operationInterceptorLayout2, nVar2, iVar);
            OperationInterceptorLayout operationInterceptorLayout3 = this.f842i;
            if (operationInterceptorLayout3 == null) {
                kotlin.jvm.internal.o.o("interceptorLayout");
                throw null;
            }
            operationInterceptorLayout3.setLayer(this.f840g);
            ki5.d api = i0.a(l43.o.class);
            e eVar = this.f843m;
            kotlin.jvm.internal.o.d(eVar);
            kotlin.jvm.internal.o.g(api, "api");
            pVar.d(ci5.a.b(api), eVar);
        }
    }
}
