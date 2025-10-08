package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kk5.d3;
import kk5.q2;
import kk5.t2;
import kk5.v2;
import ti5.l2;
import ti5.x1;

/* loaded from: classes14.dex */
public class e1 {

    /* renamed from: a */
    public ti5.m f392293a;

    /* renamed from: b */
    public ti5.t0 f392294b;

    /* renamed from: c */
    public ti5.g0 f392295c;

    /* renamed from: e */
    public ti5.c f392297e;

    /* renamed from: h */
    public final ti5.r1 f392300h;

    /* renamed from: i */
    public final sj5.g f392301i;

    /* renamed from: j */
    public final kk5.o0 f392302j;

    /* renamed from: k */
    public final /* synthetic */ f1 f392303k;

    /* renamed from: d */
    public ti5.o1 f392296d = null;

    /* renamed from: f */
    public q2 f392298f = q2.f291203a;

    /* renamed from: g */
    public boolean f392299g = true;

    public e1(f1 f1Var) {
        this.f392303k = f1Var;
        this.f392293a = f1Var.e();
        this.f392294b = f1Var.f();
        this.f392295c = f1Var.getVisibility();
        this.f392297e = f1Var.j();
        this.f392300h = f1Var.A;
        this.f392301i = f1Var.getName();
        this.f392302j = f1Var.getType();
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 5 || i16 == 7 || i16 == 9 || i16 == 11 || i16 == 19 || i16 == 13 || i16 == 14 || i16 == 16 || i16 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 2 || i16 == 3 || i16 == 5 || i16 == 7 || i16 == 9 || i16 == 11 || i16 == 19 || i16 == 13 || i16 == 14 || i16 == 16 || i16 == 17) ? 2 : 3];
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i16 == 1) {
            objArr[1] = "setOwner";
        } else if (i16 == 2) {
            objArr[1] = "setOriginal";
        } else if (i16 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i16 == 5) {
            objArr[1] = "setReturnType";
        } else if (i16 == 7) {
            objArr[1] = "setModality";
        } else if (i16 == 9) {
            objArr[1] = "setVisibility";
        } else if (i16 == 11) {
            objArr[1] = "setKind";
        } else if (i16 == 19) {
            objArr[1] = "setName";
        } else if (i16 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i16 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i16 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i16 != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 2 && i16 != 3 && i16 != 5 && i16 != 7 && i16 != 9 && i16 != 11 && i16 != 19 && i16 != 13 && i16 != 14 && i16 != 16 && i16 != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public ti5.o1 b() throws t2 {
        ti5.r1 r1Var;
        i1 i1Var;
        g1 g1Var;
        h1 h1Var;
        di5.a aVar;
        f1 f1Var = this.f392303k;
        f1Var.getClass();
        ti5.m mVar = this.f392293a;
        ti5.t0 t0Var = this.f392294b;
        ti5.g0 g0Var = this.f392295c;
        ti5.o1 o1Var = this.f392296d;
        ti5.c cVar = this.f392297e;
        sj5.g gVar = this.f392301i;
        x1 x1Var = x1.f364928a;
        f1 f1VarW0 = f1Var.w0(mVar, t0Var, g0Var, o1Var, cVar, gVar, x1Var);
        List typeParameters = f1Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(typeParameters.size());
        v2 v2VarB = kk5.z.b(typeParameters, this.f392298f, f1VarW0, arrayList);
        d3 d3Var = d3.f291136h;
        kk5.o0 o0Var = this.f392302j;
        kk5.o0 o0VarK = v2VarB.k(o0Var, d3Var);
        if (o0VarK != null) {
            d3 d3Var2 = d3.f291135g;
            kk5.o0 o0VarK2 = v2VarB.k(o0Var, d3Var2);
            if (o0VarK2 != null) {
                f1VarW0.z0(o0VarK2);
            }
            ti5.r1 r1Var2 = this.f392300h;
            if (r1Var2 != null) {
                ti5.r1 r1VarD = ((g) r1Var2).d(v2VarB);
                r1Var = r1VarD != null ? r1VarD : null;
            }
            ti5.r1 r1Var3 = f1Var.B;
            if (r1Var3 != null) {
                g gVar2 = (g) r1Var3;
                kk5.o0 o0VarK3 = v2VarB.k(gVar2.getType(), d3Var2);
                i1Var = o0VarK3 == null ? null : new i1(f1VarW0, new ek5.d(f1VarW0, o0VarK3, gVar2.getValue()), gVar2.getAnnotations());
            } else {
                i1Var = null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = f1Var.f392315z.iterator();
            while (it.hasNext()) {
                g gVar3 = (g) ((ti5.r1) it.next());
                kk5.o0 o0VarK4 = v2VarB.k(gVar3.getType(), d3.f291135g);
                i1 i1Var2 = o0VarK4 == null ? null : new i1(f1VarW0, new ek5.c(f1VarW0, o0VarK4, ((ek5.f) gVar3.getValue()).a(), gVar3.getValue()), gVar3.getAnnotations());
                if (i1Var2 != null) {
                    arrayList2.add(i1Var2);
                }
            }
            f1VarW0.A0(o0VarK, arrayList, r1Var, i1Var, arrayList2);
            g1 g1Var2 = f1Var.D;
            ti5.c cVar2 = ti5.c.FAKE_OVERRIDE;
            if (g1Var2 == null) {
                g1Var = null;
            } else {
                ui5.k annotations = g1Var2.getAnnotations();
                ti5.t0 t0Var2 = this.f392294b;
                ti5.g0 visibility = f1Var.D.getVisibility();
                if (this.f392297e == cVar2 && ti5.f0.e(ti5.f0.g(((ti5.r) visibility).f364905a.c()))) {
                    visibility = ti5.f0.f364872h;
                }
                ti5.g0 g0Var2 = visibility;
                g1 g1Var3 = f1Var.D;
                boolean z16 = g1Var3.f392277h;
                boolean z17 = g1Var3.f392278i;
                boolean z18 = g1Var3.f392281o;
                ti5.c cVar3 = this.f392297e;
                ti5.o1 o1Var2 = this.f392296d;
                g1Var = new g1(f1VarW0, annotations, t0Var2, g0Var2, z16, z17, z18, cVar3, o1Var2 == null ? null : o1Var2.c(), x1Var);
            }
            if (g1Var != null) {
                g1 g1Var4 = f1Var.D;
                kk5.o0 o0Var2 = g1Var4.f392318s;
                g1Var.f392284r = f1.x0(v2VarB, g1Var4);
                g1Var.w0(o0Var2 != null ? v2VarB.k(o0Var2, d3.f291136h) : null);
            }
            ui5.a aVar2 = f1Var.E;
            if (aVar2 == null) {
                h1Var = null;
            } else {
                ui5.k annotations2 = ((ui5.b) aVar2).getAnnotations();
                ti5.t0 t0Var3 = this.f392294b;
                ti5.g0 visibility2 = ((d1) f1Var.E).getVisibility();
                if (this.f392297e == cVar2 && ti5.f0.e(ti5.f0.g(((ti5.r) visibility2).f364905a.c()))) {
                    visibility2 = ti5.f0.f364872h;
                }
                ti5.g0 g0Var3 = visibility2;
                d1 d1Var = (d1) f1Var.E;
                boolean z19 = d1Var.f392277h;
                boolean z26 = d1Var.f392278i;
                boolean z27 = d1Var.f392281o;
                ti5.c cVar4 = this.f392297e;
                ti5.o1 o1Var3 = this.f392296d;
                h1Var = new h1(f1VarW0, annotations2, t0Var3, g0Var3, z19, z26, z27, cVar4, o1Var3 == null ? null : o1Var3.b(), x1Var);
            }
            if (h1Var != null) {
                List listW0 = j0.w0(h1Var, ((h1) f1Var.E).V(), v2VarB, false, false, null);
                if (listW0 == null) {
                    listW0 = Collections.singletonList(h1.v0(h1Var, ak5.f.e(this.f392293a).o(), ((ui5.b) ((l2) ((h1) f1Var.E).V().get(0))).getAnnotations()));
                }
                if (listW0.size() != 1) {
                    throw new IllegalStateException();
                }
                h1Var.f392284r = f1.x0(v2VarB, f1Var.E);
                l2 l2Var = (l2) listW0.get(0);
                if (l2Var == null) {
                    h1.v(6);
                    throw null;
                }
                h1Var.f392322s = l2Var;
            }
            ui5.a aVar3 = f1Var.F;
            f0 f0Var = aVar3 == null ? null : new f0(((ui5.b) aVar3).getAnnotations(), f1VarW0);
            ui5.a aVar4 = f1Var.G;
            f1VarW0.y0(g1Var, h1Var, f0Var, aVar4 != null ? new f0(((ui5.b) aVar4).getAnnotations(), f1VarW0) : null);
            if (this.f392299g) {
                tk5.u uVarA = tk5.u.f365346f.a();
                Iterator it5 = f1Var.i().iterator();
                while (it5.hasNext()) {
                    uVarA.add(((ti5.o1) it5.next()).d(v2VarB));
                }
                f1VarW0.K(uVarA);
            }
            if (!f1Var.E() || (aVar = f1Var.f392437n) == null) {
                return f1VarW0;
            }
            f1VarW0.s0(f1Var.f392436m, aVar);
            return f1VarW0;
        }
        return null;
    }
}
