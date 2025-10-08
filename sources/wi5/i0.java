package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kk5.q2;

/* loaded from: classes14.dex */
public class i0 implements ti5.m0 {

    /* renamed from: a */
    public q2 f392325a;

    /* renamed from: b */
    public ti5.m f392326b;

    /* renamed from: c */
    public ti5.t0 f392327c;

    /* renamed from: d */
    public ti5.g0 f392328d;

    /* renamed from: e */
    public ti5.n0 f392329e;

    /* renamed from: f */
    public ti5.c f392330f;

    /* renamed from: g */
    public List f392331g;

    /* renamed from: h */
    public final List f392332h;

    /* renamed from: i */
    public ti5.r1 f392333i;

    /* renamed from: j */
    public ti5.r1 f392334j;

    /* renamed from: k */
    public kk5.o0 f392335k;

    /* renamed from: l */
    public sj5.g f392336l;

    /* renamed from: m */
    public boolean f392337m;

    /* renamed from: n */
    public boolean f392338n;

    /* renamed from: o */
    public boolean f392339o;

    /* renamed from: p */
    public boolean f392340p;

    /* renamed from: q */
    public boolean f392341q;

    /* renamed from: r */
    public List f392342r;

    /* renamed from: s */
    public ui5.k f392343s;

    /* renamed from: t */
    public boolean f392344t;

    /* renamed from: u */
    public final Map f392345u;

    /* renamed from: v */
    public Boolean f392346v;

    /* renamed from: w */
    public boolean f392347w;

    /* renamed from: x */
    public final /* synthetic */ j0 f392348x;

    public i0(j0 j0Var, q2 q2Var, ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, List list, List list2, ti5.r1 r1Var, kk5.o0 o0Var, sj5.g gVar) {
        if (q2Var == null) {
            q(0);
            throw null;
        }
        if (mVar == null) {
            q(1);
            throw null;
        }
        if (t0Var == null) {
            q(2);
            throw null;
        }
        if (g0Var == null) {
            q(3);
            throw null;
        }
        if (cVar == null) {
            q(4);
            throw null;
        }
        if (list == null) {
            q(5);
            throw null;
        }
        if (list2 == null) {
            q(6);
            throw null;
        }
        if (o0Var == null) {
            q(7);
            throw null;
        }
        this.f392348x = j0Var;
        this.f392329e = null;
        this.f392334j = j0Var.f392358p;
        this.f392337m = true;
        this.f392338n = false;
        this.f392339o = false;
        this.f392340p = false;
        this.f392341q = j0Var.f392368z;
        this.f392342r = null;
        this.f392343s = null;
        this.f392344t = j0Var.A;
        this.f392345u = new LinkedHashMap();
        this.f392346v = null;
        this.f392347w = false;
        this.f392325a = q2Var;
        this.f392326b = mVar;
        this.f392327c = t0Var;
        this.f392328d = g0Var;
        this.f392330f = cVar;
        this.f392331g = list;
        this.f392332h = list2;
        this.f392333i = r1Var;
        this.f392335k = o0Var;
        this.f392336l = gVar;
    }

    public static /* synthetic */ void q(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i17 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i16) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i16) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ti5.m0
    public ti5.m0 a() {
        this.f392341q = true;
        return this;
    }

    @Override // ti5.m0
    public ti5.m0 b(ti5.r1 r1Var) {
        this.f392334j = r1Var;
        return this;
    }

    @Override // ti5.m0
    public ti5.n0 build() {
        return this.f392348x.v0(this);
    }

    @Override // ti5.m0
    public ti5.m0 c() {
        this.f392339o = true;
        return this;
    }

    @Override // ti5.m0
    public ti5.m0 d(ti5.t0 t0Var) {
        if (t0Var != null) {
            this.f392327c = t0Var;
            return this;
        }
        q(10);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 e(boolean z16) {
        this.f392337m = z16;
        return this;
    }

    @Override // ti5.m0
    public ti5.m0 f(List list) {
        if (list != null) {
            this.f392342r = list;
            return this;
        }
        q(21);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 g(ti5.m mVar) {
        if (mVar != null) {
            this.f392326b = mVar;
            return this;
        }
        q(8);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 h(List list) {
        if (list != null) {
            this.f392331g = list;
            return this;
        }
        q(19);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 i(kk5.o0 o0Var) {
        if (o0Var != null) {
            this.f392335k = o0Var;
            return this;
        }
        q(23);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 j() {
        this.f392344t = true;
        return this;
    }

    @Override // ti5.m0
    public ti5.m0 k(ti5.a aVar, Object obj) {
        if (aVar != null) {
            this.f392345u.put(aVar, obj);
            return this;
        }
        q(39);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 l(ti5.c cVar) {
        if (cVar != null) {
            this.f392330f = cVar;
            return this;
        }
        q(14);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 m(sj5.g gVar) {
        if (gVar != null) {
            this.f392336l = gVar;
            return this;
        }
        q(17);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 n(ti5.g0 g0Var) {
        if (g0Var != null) {
            this.f392328d = g0Var;
            return this;
        }
        q(12);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 o(ui5.k kVar) {
        if (kVar != null) {
            this.f392343s = kVar;
            return this;
        }
        q(35);
        throw null;
    }

    @Override // ti5.m0
    public ti5.m0 p() {
        this.f392338n = true;
        return this;
    }
}
