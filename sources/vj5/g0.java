package vj5;

import java.util.Set;
import ph5.r0;

/* loaded from: classes14.dex */
public final class g0 implements c0 {
    public static final /* synthetic */ ki5.v[] X = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "withDefinedIn", "getWithDefinedIn()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "modifiers", "getModifiers()Ljava/util/Set;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "startFromName", "getStartFromName()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "debugMode", "getDebugMode()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "verbose", "getVerbose()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "unitReturnType", "getUnitReturnType()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "withoutReturnType", "getWithoutReturnType()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "enhancedTypes", "getEnhancedTypes()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderDefaultModality", "getRenderDefaultModality()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "receiverAfterName", "getReceiverAfterName()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(kotlin.jvm.internal.i0.a(g0.class), "informativeErrorType", "getInformativeErrorType()Z"))};
    public final gi5.d A;
    public final gi5.d B;
    public final gi5.d C;
    public final gi5.d D;
    public final gi5.d E;
    public final gi5.d F;
    public final gi5.d G;
    public final gi5.d H;
    public final gi5.d I;

    /* renamed from: J, reason: collision with root package name */
    public final gi5.d f383589J;
    public final gi5.d K;
    public final gi5.d L;
    public final gi5.d M;
    public final gi5.d N;
    public final gi5.d O;
    public final gi5.d P;
    public final gi5.d Q;
    public final gi5.d R;
    public final gi5.d S;
    public final gi5.d T;
    public final gi5.d U;
    public final gi5.d V;
    public final gi5.d W;

    /* renamed from: a, reason: collision with root package name */
    public boolean f383590a;

    /* renamed from: b, reason: collision with root package name */
    public final gi5.d f383591b = new e0(d.f383583a, this);

    /* renamed from: c, reason: collision with root package name */
    public final gi5.d f383592c;

    /* renamed from: d, reason: collision with root package name */
    public final gi5.d f383593d;

    /* renamed from: e, reason: collision with root package name */
    public final gi5.d f383594e;

    /* renamed from: f, reason: collision with root package name */
    public final gi5.d f383595f;

    /* renamed from: g, reason: collision with root package name */
    public final gi5.d f383596g;

    /* renamed from: h, reason: collision with root package name */
    public final gi5.d f383597h;

    /* renamed from: i, reason: collision with root package name */
    public final gi5.d f383598i;

    /* renamed from: j, reason: collision with root package name */
    public final gi5.d f383599j;

    /* renamed from: k, reason: collision with root package name */
    public final gi5.d f383600k;

    /* renamed from: l, reason: collision with root package name */
    public final gi5.d f383601l;

    /* renamed from: m, reason: collision with root package name */
    public final gi5.d f383602m;

    /* renamed from: n, reason: collision with root package name */
    public final gi5.d f383603n;

    /* renamed from: o, reason: collision with root package name */
    public final gi5.d f383604o;

    /* renamed from: p, reason: collision with root package name */
    public final gi5.d f383605p;

    /* renamed from: q, reason: collision with root package name */
    public final gi5.d f383606q;

    /* renamed from: r, reason: collision with root package name */
    public final gi5.d f383607r;

    /* renamed from: s, reason: collision with root package name */
    public final gi5.d f383608s;

    /* renamed from: t, reason: collision with root package name */
    public final gi5.d f383609t;

    /* renamed from: u, reason: collision with root package name */
    public final gi5.d f383610u;

    /* renamed from: v, reason: collision with root package name */
    public final gi5.d f383611v;

    /* renamed from: w, reason: collision with root package name */
    public final gi5.d f383612w;

    /* renamed from: x, reason: collision with root package name */
    public final gi5.d f383613x;

    /* renamed from: y, reason: collision with root package name */
    public final gi5.d f383614y;

    /* renamed from: z, reason: collision with root package name */
    public final gi5.d f383615z;

    public g0() {
        Boolean bool = Boolean.TRUE;
        this.f383592c = new e0(bool, this);
        this.f383593d = new e0(bool, this);
        this.f383594e = new e0(b0.f383564e, this);
        Boolean bool2 = Boolean.FALSE;
        this.f383595f = new e0(bool2, this);
        this.f383596g = new e0(bool2, this);
        this.f383597h = new e0(bool2, this);
        this.f383598i = new e0(bool2, this);
        this.f383599j = new e0(bool2, this);
        this.f383600k = new e0(bool, this);
        this.f383601l = new e0(bool2, this);
        this.f383602m = new e0(bool2, this);
        this.f383603n = new e0(bool2, this);
        this.f383604o = new e0(bool, this);
        this.f383605p = new e0(bool, this);
        this.f383606q = new e0(bool2, this);
        this.f383607r = new e0(bool2, this);
        this.f383608s = new e0(bool2, this);
        this.f383609t = new e0(bool2, this);
        this.f383610u = new e0(bool2, this);
        this.f383611v = new e0(null, this);
        this.f383612w = new e0(bool2, this);
        this.f383613x = new e0(bool2, this);
        this.f383614y = new e0(f0.f383587d, this);
        this.f383615z = new e0(d0.f383584d, this);
        this.A = new e0(bool, this);
        this.B = new e0(j0.f383622e, this);
        this.C = new e0(q.f383639a, this);
        this.D = new e0(o0.f383636d, this);
        this.E = new e0(k0.f383625d, this);
        this.F = new e0(bool2, this);
        this.G = new e0(bool2, this);
        this.H = new e0(l0.f383630d, this);
        this.I = new e0(bool2, this);
        this.f383589J = new e0(bool2, this);
        this.K = new e0(r0.f327433d, this);
        Set set = h0.f383617a;
        this.L = new e0(h0.f383617a, this);
        this.M = new e0(null, this);
        this.N = new e0(a.f383557f, this);
        this.O = new e0(bool2, this);
        this.P = new e0(bool, this);
        this.Q = new e0(bool, this);
        this.R = new e0(bool2, this);
        this.S = new e0(bool, this);
        this.T = new e0(bool, this);
        this.U = new e0(bool2, this);
        this.V = new e0(bool2, this);
        this.W = new e0(bool, this);
    }

    @Override // vj5.c0
    public boolean a() {
        return ((Boolean) ((gi5.b) this.f383602m).a(this, X[11])).booleanValue();
    }

    @Override // vj5.c0
    public Set b() {
        return (Set) ((gi5.b) this.L).a(this, X[36]);
    }

    @Override // vj5.c0
    public boolean c() {
        return ((Boolean) ((gi5.b) this.f383597h).a(this, X[6])).booleanValue();
    }

    @Override // vj5.c0
    public void d(Set set) {
        kotlin.jvm.internal.o.g(set, "<set-?>");
        ((gi5.b) this.L).d(this, X[36], set);
    }

    @Override // vj5.c0
    public void e(Set set) {
        kotlin.jvm.internal.o.g(set, "<set-?>");
        ((gi5.b) this.f383594e).d(this, X[3], set);
    }

    @Override // vj5.c0
    public void f(boolean z16) {
        ((gi5.b) this.f383597h).d(this, X[6], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void g(boolean z16) {
        ((gi5.b) this.f383612w).d(this, X[21], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void h(boolean z16) {
        ((gi5.b) this.f383595f).d(this, X[4], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void i(boolean z16) {
        ((gi5.b) this.f383592c).d(this, X[1], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void j(boolean z16) {
        ((gi5.b) this.f383613x).d(this, X[22], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void k(boolean z16) {
        ((gi5.b) this.F).d(this, X[30], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void l(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<set-?>");
        ((gi5.b) this.D).d(this, X[28], o0Var);
    }

    @Override // vj5.c0
    public void m(boolean z16) {
        ((gi5.b) this.G).d(this, X[31], Boolean.valueOf(z16));
    }

    @Override // vj5.c0
    public void n(k0 k0Var) {
        kotlin.jvm.internal.o.g(k0Var, "<set-?>");
        ((gi5.b) this.E).d(this, X[29], k0Var);
    }

    @Override // vj5.c0
    public void o(e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        ((gi5.b) this.f383591b).d(this, X[0], eVar);
    }

    public a p() {
        return (a) ((gi5.b) this.N).a(this, X[38]);
    }
}
