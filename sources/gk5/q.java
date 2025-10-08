package gk5;

import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: a */
    public final jk5.c0 f248008a;

    /* renamed from: b */
    public final ti5.v0 f248009b;

    /* renamed from: c */
    public final s f248010c;

    /* renamed from: d */
    public final j f248011d;

    /* renamed from: e */
    public final d f248012e;

    /* renamed from: f */
    public final ti5.e1 f248013f;

    /* renamed from: g */
    public final j0 f248014g;

    /* renamed from: h */
    public final c0 f248015h;

    /* renamed from: i */
    public final bj5.c f248016i;

    /* renamed from: j */
    public final e0 f248017j;

    /* renamed from: k */
    public final Iterable f248018k;

    /* renamed from: l */
    public final ti5.c1 f248019l;

    /* renamed from: m */
    public final p f248020m;

    /* renamed from: n */
    public final vi5.b f248021n;

    /* renamed from: o */
    public final vi5.f f248022o;

    /* renamed from: p */
    public final uj5.l f248023p;

    /* renamed from: q */
    public final lk5.u f248024q;

    /* renamed from: r */
    public final List f248025r;

    /* renamed from: s */
    public final a0 f248026s;

    /* renamed from: t */
    public final m f248027t;

    public q(jk5.c0 storageManager, ti5.v0 moduleDescriptor, s configuration, j classDataFinder, d annotationAndConstantLoader, ti5.e1 packageFragmentProvider, j0 localClassifierTypeSettings, c0 errorReporter, bj5.c lookupTracker, e0 flexibleTypeDeserializer, Iterable fictitiousClassDescriptorFactories, ti5.c1 notFoundClasses, p contractDeserializer, vi5.b additionalClassPartsProvider, vi5.f platformDependentDeclarationFilter, uj5.l extensionRegistryLite, lk5.u kotlinTypeChecker, ck5.a samConversionResolver, List typeAttributeTranslators, a0 enumEntriesDeserializationSupport) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.o.g(configuration, "configuration");
        kotlin.jvm.internal.o.g(classDataFinder, "classDataFinder");
        kotlin.jvm.internal.o.g(annotationAndConstantLoader, "annotationAndConstantLoader");
        kotlin.jvm.internal.o.g(packageFragmentProvider, "packageFragmentProvider");
        kotlin.jvm.internal.o.g(localClassifierTypeSettings, "localClassifierTypeSettings");
        kotlin.jvm.internal.o.g(errorReporter, "errorReporter");
        kotlin.jvm.internal.o.g(lookupTracker, "lookupTracker");
        kotlin.jvm.internal.o.g(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        kotlin.jvm.internal.o.g(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.o.g(contractDeserializer, "contractDeserializer");
        kotlin.jvm.internal.o.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.o.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.o.g(extensionRegistryLite, "extensionRegistryLite");
        kotlin.jvm.internal.o.g(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.o.g(samConversionResolver, "samConversionResolver");
        kotlin.jvm.internal.o.g(typeAttributeTranslators, "typeAttributeTranslators");
        kotlin.jvm.internal.o.g(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f248008a = storageManager;
        this.f248009b = moduleDescriptor;
        this.f248010c = configuration;
        this.f248011d = classDataFinder;
        this.f248012e = annotationAndConstantLoader;
        this.f248013f = packageFragmentProvider;
        this.f248014g = localClassifierTypeSettings;
        this.f248015h = errorReporter;
        this.f248016i = lookupTracker;
        this.f248017j = flexibleTypeDeserializer;
        this.f248018k = fictitiousClassDescriptorFactories;
        this.f248019l = notFoundClasses;
        this.f248020m = contractDeserializer;
        this.f248021n = additionalClassPartsProvider;
        this.f248022o = platformDependentDeclarationFilter;
        this.f248023p = extensionRegistryLite;
        this.f248024q = kotlinTypeChecker;
        this.f248025r = typeAttributeTranslators;
        this.f248026s = enumEntriesDeserializationSupport;
        this.f248027t = new m(this);
    }

    public final t a(ti5.d1 descriptor, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, pj5.a metadataVersion, ik5.z zVar) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        return new t(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, zVar, null, ph5.p0.f327427d);
    }

    public final ti5.g b(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        Set set = m.f247991c;
        return this.f248027t.a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(jk5.c0 c0Var, ti5.v0 v0Var, s sVar, j jVar, d dVar, ti5.e1 e1Var, j0 j0Var, c0 c0Var2, bj5.c cVar, e0 e0Var, Iterable iterable, ti5.c1 c1Var, p pVar, vi5.b bVar, vi5.f fVar, uj5.l lVar, lk5.u uVar, ck5.a aVar, List list, a0 a0Var, int i16, kotlin.jvm.internal.i iVar) {
        lk5.u uVar2;
        vi5.b bVar2 = (i16 & 8192) != 0 ? vi5.a.f382934a : bVar;
        vi5.f fVar2 = (i16 & 16384) != 0 ? vi5.d.f382935a : fVar;
        if ((65536 & i16) != 0) {
            lk5.u.f298639b.getClass();
            uVar2 = lk5.t.f298638b;
        } else {
            uVar2 = uVar;
        }
        this(c0Var, v0Var, sVar, jVar, dVar, e1Var, j0Var, c0Var2, cVar, e0Var, iterable, c1Var, pVar, bVar2, fVar2, lVar, uVar2, aVar, (262144 & i16) != 0 ? ph5.b0.c(kk5.t.f291207a) : list, (i16 & 524288) != 0 ? z.f248073a : a0Var);
    }
}
