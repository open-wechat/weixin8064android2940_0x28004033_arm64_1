package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kk5.d3;
import kk5.t2;
import kk5.v2;
import ti5.e2;
import ti5.l2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class j0 extends w implements ti5.n0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public Collection E;
    public volatile di5.a F;
    public final ti5.n0 G;
    public final ti5.c H;
    public ti5.n0 I;

    /* renamed from: J */
    public Map f392352J;

    /* renamed from: h */
    public List f392353h;

    /* renamed from: i */
    public List f392354i;

    /* renamed from: m */
    public kk5.o0 f392355m;

    /* renamed from: n */
    public List f392356n;

    /* renamed from: o */
    public ti5.r1 f392357o;

    /* renamed from: p */
    public ti5.r1 f392358p;

    /* renamed from: q */
    public ti5.t0 f392359q;

    /* renamed from: r */
    public ti5.g0 f392360r;

    /* renamed from: s */
    public boolean f392361s;

    /* renamed from: t */
    public boolean f392362t;

    /* renamed from: u */
    public boolean f392363u;

    /* renamed from: v */
    public boolean f392364v;

    /* renamed from: w */
    public boolean f392365w;

    /* renamed from: x */
    public boolean f392366x;

    /* renamed from: y */
    public boolean f392367y;

    /* renamed from: z */
    public boolean f392368z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(ti5.m mVar, ti5.n0 n0Var, ui5.k kVar, sj5.g gVar, ti5.c cVar, x1 x1Var) {
        super(mVar, kVar, gVar, x1Var);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (gVar == null) {
            v(2);
            throw null;
        }
        if (cVar == null) {
            v(3);
            throw null;
        }
        if (x1Var == null) {
            v(4);
            throw null;
        }
        this.f392360r = ti5.f0.f364873i;
        this.f392361s = false;
        this.f392362t = false;
        this.f392363u = false;
        this.f392364v = false;
        this.f392365w = false;
        this.f392366x = false;
        this.f392367y = false;
        this.f392368z = false;
        this.A = false;
        this.B = false;
        this.C = true;
        this.D = false;
        this.E = null;
        this.F = null;
        this.I = null;
        this.f392352J = null;
        this.G = n0Var == null ? this : n0Var;
        this.H = cVar;
    }

    public static /* synthetic */ void v(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i17 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = oa.b.SOURCE;
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i16) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i16) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v2, types: [wi5.s1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ti5.l2] */
    public static List w0(ti5.n0 containingDeclaration, List list, v2 v2Var, boolean z16, boolean z17, boolean[] zArr) {
        if (list == null) {
            v(30);
            throw null;
        }
        if (v2Var == null) {
            v(31);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ?? r46 = (l2) it.next();
            t1 t1Var = (t1) r46;
            kk5.o0 type = t1Var.getType();
            d3 d3Var = d3.f291135g;
            kk5.o0 o0VarK = v2Var.k(type, d3Var);
            s1 s1Var = (s1) r46;
            kk5.o0 o0Var = s1Var.f392421p;
            kk5.o0 o0VarK2 = o0Var == null ? null : v2Var.k(o0Var, d3Var);
            if (o0VarK == null) {
                return null;
            }
            if ((o0VarK != t1Var.getType() || o0Var != o0VarK2) && zArr != null) {
                zArr[0] = true;
            }
            h0 h0Var = r46 instanceof r1 ? new h0((List) ((oh5.n) ((r1) r46).f392413r).getValue()) : null;
            l2 l2Var = z16 ? null : r46;
            int i16 = s1Var.f392417i;
            ui5.k annotations = ((ui5.b) r46).getAnnotations();
            sj5.g name = ((v) r46).getName();
            boolean zS0 = s1Var.s0();
            boolean z18 = s1Var.f392419n;
            boolean z19 = s1Var.f392420o;
            x1 source = z17 ? ((w) r46).getSource() : x1.f364928a;
            kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
            kotlin.jvm.internal.o.g(annotations, "annotations");
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(source, "source");
            arrayList.add(h0Var == null ? new s1(containingDeclaration, l2Var, i16, annotations, name, o0VarK, zS0, z18, z19, o0VarK2, source) : new r1(containingDeclaration, l2Var, i16, annotations, name, o0VarK, zS0, z18, z19, o0VarK2, source, h0Var));
        }
        return arrayList;
    }

    public void A0(boolean z16) {
        this.C = z16;
    }

    public void B0(boolean z16) {
        this.D = z16;
    }

    public void C0(kk5.o0 o0Var) {
        if (o0Var != null) {
            this.f392355m = o0Var;
        } else {
            v(11);
            throw null;
        }
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.m(this, obj);
    }

    public void K(Collection collection) {
        if (collection == null) {
            v(17);
            throw null;
        }
        this.E = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((ti5.n0) it.next()).L()) {
                this.A = true;
                return;
            }
        }
    }

    @Override // ti5.n0
    public boolean L() {
        return this.A;
    }

    public ti5.m0 M() {
        return y0(v2.f291222b);
    }

    @Override // ti5.b
    public List V() {
        List list = this.f392354i;
        if (list != null) {
            return list;
        }
        v(19);
        throw null;
    }

    @Override // ti5.b
    public ti5.r1 Y() {
        return this.f392358p;
    }

    @Override // wi5.w, wi5.v, ti5.m
    public ti5.n0 a() {
        ti5.n0 n0Var = this.G;
        ti5.n0 n0VarA = n0Var == this ? this : n0Var.a();
        if (n0VarA != null) {
            return n0VarA;
        }
        v(20);
        throw null;
    }

    @Override // ti5.b
    public ti5.r1 a0() {
        return this.f392357o;
    }

    @Override // ti5.r0
    public boolean d0() {
        return this.f392367y;
    }

    @Override // ti5.r0
    public ti5.t0 f() {
        ti5.t0 t0Var = this.f392359q;
        if (t0Var != null) {
            return t0Var;
        }
        v(15);
        throw null;
    }

    @Override // ti5.b
    public kk5.o0 getReturnType() {
        return this.f392355m;
    }

    @Override // ti5.b
    public List getTypeParameters() {
        List list = this.f392353h;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = this.f392360r;
        if (g0Var != null) {
            return g0Var;
        }
        v(16);
        throw null;
    }

    public boolean h0() {
        return this.D;
    }

    @Override // ti5.d, ti5.b
    public Collection i() {
        di5.a aVar = this.F;
        if (aVar != null) {
            this.E = (Collection) aVar.invoke();
            this.F = null;
        }
        Collection collectionEmptyList = this.E;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        v(14);
        throw null;
    }

    public boolean isExternal() {
        return this.f392363u;
    }

    @Override // ti5.n0
    public boolean isInfix() {
        if (this.f392362t) {
            return true;
        }
        Iterator it = a().i().iterator();
        while (it.hasNext()) {
            if (((ti5.n0) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f392364v;
    }

    @Override // ti5.n0
    public boolean isOperator() {
        if (this.f392361s) {
            return true;
        }
        Iterator it = a().i().iterator();
        while (it.hasNext()) {
            if (((ti5.n0) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.B;
    }

    @Override // ti5.d
    public ti5.c j() {
        ti5.c cVar = this.H;
        if (cVar != null) {
            return cVar;
        }
        v(21);
        throw null;
    }

    @Override // ti5.r0
    public boolean k0() {
        return this.f392366x;
    }

    @Override // ti5.n0
    public ti5.n0 o0() {
        return this.I;
    }

    @Override // ti5.b
    public List p0() {
        List list = this.f392356n;
        if (list != null) {
            return list;
        }
        v(13);
        throw null;
    }

    @Override // ti5.n0
    public boolean r0() {
        return this.f392368z;
    }

    public boolean s() {
        return this.f392365w;
    }

    public ti5.n0 s0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, boolean z16) {
        ti5.n0 n0VarBuild = M().g(mVar).d(t0Var).n(g0Var).l(cVar).e(z16).build();
        if (n0VarBuild != null) {
            return n0VarBuild;
        }
        v(26);
        throw null;
    }

    public abstract j0 u0(ti5.m mVar, ti5.n0 n0Var, ti5.c cVar, sj5.g gVar, ui5.k kVar, x1 x1Var);

    public ti5.n0 v0(i0 i0Var) throws t2 {
        i1 i1Var;
        ti5.r1 r1Var;
        kk5.o0 o0VarK;
        if (i0Var == null) {
            v(25);
            throw null;
        }
        boolean[] zArr = new boolean[1];
        ui5.k kVarA = i0Var.f392343s != null ? ui5.m.a(getAnnotations(), i0Var.f392343s) : getAnnotations();
        ti5.m mVar = i0Var.f392326b;
        ti5.n0 n0Var = i0Var.f392329e;
        ti5.c cVar = i0Var.f392330f;
        sj5.g gVar = i0Var.f392336l;
        x1 source = i0Var.f392339o ? ((w) (n0Var != null ? n0Var : a())).getSource() : x1.f364928a;
        if (source == null) {
            v(27);
            throw null;
        }
        j0 j0VarU0 = u0(mVar, n0Var, cVar, gVar, kVarA, source);
        List typeParameters = i0Var.f392342r;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        v2 v2VarC = kk5.z.c(typeParameters, i0Var.f392325a, j0VarU0, arrayList, zArr);
        if (v2VarC == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!i0Var.f392332h.isEmpty()) {
            Iterator it = i0Var.f392332h.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                g gVar2 = (g) ((ti5.r1) it.next());
                kk5.o0 o0VarK2 = v2VarC.k(gVar2.getType(), d3.f291135g);
                if (o0VarK2 == null) {
                    return null;
                }
                int i17 = i16 + 1;
                arrayList2.add(wj5.h.b(j0VarU0, o0VarK2, ((ek5.f) gVar2.getValue()).a(), gVar2.getAnnotations(), i16));
                zArr[0] = zArr[0] | (o0VarK2 != gVar2.getType());
                i16 = i17;
            }
        }
        ti5.r1 r1Var2 = i0Var.f392333i;
        if (r1Var2 != null) {
            kk5.o0 o0VarK3 = v2VarC.k(((g) r1Var2).getType(), d3.f291135g);
            if (o0VarK3 == null) {
                return null;
            }
            i1 i1Var2 = new i1(j0VarU0, new ek5.d(j0VarU0, o0VarK3, i0Var.f392333i.getValue()), ((ui5.b) i0Var.f392333i).getAnnotations());
            zArr[0] = (o0VarK3 != ((g) i0Var.f392333i).getType()) | zArr[0];
            i1Var = i1Var2;
        } else {
            i1Var = null;
        }
        ti5.r1 r1Var3 = i0Var.f392334j;
        if (r1Var3 != null) {
            ti5.r1 r1VarD = ((g) r1Var3).d(v2VarC);
            if (r1VarD == null) {
                return null;
            }
            zArr[0] = zArr[0] | (r1VarD != i0Var.f392334j);
            r1Var = r1VarD;
        } else {
            r1Var = null;
        }
        List listW0 = w0(j0VarU0, i0Var.f392331g, v2VarC, i0Var.f392340p, i0Var.f392339o, zArr);
        if (listW0 == null || (o0VarK = v2VarC.k(i0Var.f392335k, d3.f291136h)) == null) {
            return null;
        }
        boolean z16 = zArr[0] | (o0VarK != i0Var.f392335k);
        zArr[0] = z16;
        if (!z16 && i0Var.f392347w) {
            return this;
        }
        j0VarU0.x0(i1Var, r1Var, arrayList2, arrayList, listW0, o0VarK, i0Var.f392327c, i0Var.f392328d);
        j0VarU0.f392361s = this.f392361s;
        j0VarU0.f392362t = this.f392362t;
        j0VarU0.f392363u = this.f392363u;
        j0VarU0.f392364v = this.f392364v;
        j0VarU0.f392365w = this.f392365w;
        j0VarU0.B = this.B;
        j0VarU0.f392366x = this.f392366x;
        j0VarU0.f392367y = this.f392367y;
        j0VarU0.A0(this.C);
        j0VarU0.f392368z = i0Var.f392341q;
        j0VarU0.A = i0Var.f392344t;
        Boolean bool = i0Var.f392346v;
        j0VarU0.B0(bool != null ? bool.booleanValue() : this.D);
        if (!i0Var.f392345u.isEmpty() || this.f392352J != null) {
            Map map = i0Var.f392345u;
            Map map2 = this.f392352J;
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                j0VarU0.f392352J = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
            } else {
                j0VarU0.f392352J = map;
            }
        }
        if (i0Var.f392338n || this.I != null) {
            ti5.n0 n0Var2 = this.I;
            if (n0Var2 == null) {
                n0Var2 = this;
            }
            j0VarU0.I = n0Var2.d(v2VarC);
        }
        if (i0Var.f392337m && !a().i().isEmpty()) {
            if (i0Var.f392325a.e()) {
                di5.a aVar = this.F;
                if (aVar != null) {
                    j0VarU0.F = aVar;
                } else {
                    j0VarU0.K(i());
                }
            } else {
                j0VarU0.F = new g0(this, v2VarC);
            }
        }
        return j0VarU0;
    }

    public Object w(ti5.a aVar) {
        Map map = this.f392352J;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }

    public j0 x0(ti5.r1 r1Var, ti5.r1 r1Var2, List list, List list2, List list3, kk5.o0 o0Var, ti5.t0 t0Var, ti5.g0 g0Var) {
        if (list == null) {
            v(5);
            throw null;
        }
        if (list2 == null) {
            v(6);
            throw null;
        }
        if (list3 == null) {
            v(7);
            throw null;
        }
        if (g0Var == null) {
            v(8);
            throw null;
        }
        this.f392353h = ph5.n0.Q0(list2);
        this.f392354i = ph5.n0.Q0(list3);
        this.f392355m = o0Var;
        this.f392359q = t0Var;
        this.f392360r = g0Var;
        this.f392357o = r1Var;
        this.f392358p = r1Var2;
        this.f392356n = list;
        for (int i16 = 0; i16 < list2.size(); i16++) {
            e2 e2Var = (e2) list2.get(i16);
            if (e2Var.getIndex() != i16) {
                throw new IllegalStateException(e2Var + " index is " + e2Var.getIndex() + " but position is " + i16);
            }
        }
        for (int i17 = 0; i17 < list3.size(); i17++) {
            l2 l2Var = (l2) list3.get(i17);
            if (((s1) l2Var).f392417i != i17 + 0) {
                throw new IllegalStateException(l2Var + "index is " + ((s1) l2Var).f392417i + " but position is " + i17);
            }
        }
        return this;
    }

    public i0 y0(v2 v2Var) {
        if (v2Var != null) {
            return new i0(this, v2Var.g(), e(), f(), getVisibility(), j(), V(), p0(), this.f392357o, getReturnType(), null);
        }
        v(24);
        throw null;
    }

    public void z0(ti5.a aVar, Object obj) {
        if (this.f392352J == null) {
            this.f392352J = new LinkedHashMap();
        }
        this.f392352J.put(aVar, obj);
    }

    @Override // ti5.a2
    public ti5.n0 d(v2 v2Var) {
        if (v2Var == null) {
            v(22);
            throw null;
        }
        if (v2Var.h()) {
            return this;
        }
        i0 i0VarY0 = y0(v2Var);
        i0VarY0.f392329e = a();
        i0VarY0.f392339o = true;
        i0VarY0.f392347w = true;
        return i0VarY0.build();
    }
}
