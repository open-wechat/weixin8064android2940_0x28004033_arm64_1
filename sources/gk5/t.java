package gk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class t {

    /* renamed from: a */
    public final q f248040a;

    /* renamed from: b */
    public final pj5.g f248041b;

    /* renamed from: c */
    public final ti5.m f248042c;

    /* renamed from: d */
    public final pj5.k f248043d;

    /* renamed from: e */
    public final pj5.m f248044e;

    /* renamed from: f */
    public final pj5.a f248045f;

    /* renamed from: g */
    public final ik5.z f248046g;

    /* renamed from: h */
    public final j1 f248047h;

    /* renamed from: i */
    public final s0 f248048i;

    public t(q components, pj5.g nameResolver, ti5.m containingDeclaration, pj5.k typeTable, pj5.m versionRequirementTable, pj5.a metadataVersion, ik5.z zVar, j1 j1Var, List typeParameters) {
        String strA;
        kotlin.jvm.internal.o.g(components, "components");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(typeParameters, "typeParameters");
        this.f248040a = components;
        this.f248041b = nameResolver;
        this.f248042c = containingDeclaration;
        this.f248043d = typeTable;
        this.f248044e = versionRequirementTable;
        this.f248045f = metadataVersion;
        this.f248046g = zVar;
        this.f248047h = new j1(this, j1Var, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (zVar == null || (strA = zVar.a()) == null) ? "[container not found]" : strA);
        this.f248048i = new s0(this);
    }

    public static /* synthetic */ t b(t tVar, ti5.m mVar, List list, pj5.g gVar, pj5.k kVar, pj5.m mVar2, pj5.a aVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            gVar = tVar.f248041b;
        }
        pj5.g gVar2 = gVar;
        if ((i16 & 8) != 0) {
            kVar = tVar.f248043d;
        }
        pj5.k kVar2 = kVar;
        if ((i16 & 16) != 0) {
            mVar2 = tVar.f248044e;
        }
        pj5.m mVar3 = mVar2;
        if ((i16 & 32) != 0) {
            aVar = tVar.f248045f;
        }
        return tVar.a(mVar, list, gVar2, kVar2, mVar3, aVar);
    }

    public final t a(ti5.m descriptor, List typeParameterProtos, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, pj5.a metadataVersion) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        q qVar = this.f248040a;
        boolean z16 = true;
        int i16 = metadataVersion.f327796b;
        if ((i16 != 1 || metadataVersion.f327797c < 4) && i16 <= 1) {
            z16 = false;
        }
        return new t(qVar, nameResolver, descriptor, typeTable, z16 ? versionRequirementTable : this.f248044e, metadataVersion, this.f248046g, this.f248047h, typeParameterProtos);
    }
}
