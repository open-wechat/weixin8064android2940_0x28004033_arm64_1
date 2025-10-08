package fi;

import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes14.dex */
public class e extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f229408b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, h hVar) {
        super(hVar);
        this.f229408b = fVar;
    }

    @Override // fi.h
    public void e(gi.b bVar, int i16, gi.b bVar2, byte[] bArr) {
        f fVar = this.f229408b;
        try {
            gi.b bVar3 = fVar.f229409b.f229415f;
            g gVar = fVar.f229409b;
            gi.b bVar4 = null;
            if (bVar3 == null || !bVar3.equals(bVar2)) {
                gi.b bVar5 = gVar.f229419j;
                if (bVar5 == null || !bVar5.equals(bVar2)) {
                    return;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                gi.a[] aVarArr = gVar.f229424o;
                int length = aVarArr.length;
                while (i < length) {
                    gi.a aVar = aVarArr[i];
                    gi.b bVar6 = aVar.f247229b;
                    int i17 = aVar.f247228a;
                    gi.c cVarA = gi.c.a(i17);
                    if (cVarA == null) {
                        throw new IllegalStateException("visit string instance failed, lost type def of typeId: " + i17);
                    }
                    if (!gVar.f229420k.equals(bVar6)) {
                        if (bVar4 != null) {
                            break;
                        }
                        int i18 = gVar.f229421l;
                        int i19 = cVarA.f247235e;
                        if (i19 != 0) {
                            i18 = i19;
                        }
                        hi.a.g(byteArrayInputStream, i18);
                    } else {
                        bVar4 = (gi.b) hi.a.f(byteArrayInputStream, cVarA, gVar.f229421l);
                    }
                    i++;
                }
                byteArrayInputStream.close();
                if (bVar4 == null || bVar4.equals(gVar.f229422m)) {
                    return;
                }
                ((HashSet) gVar.f229413d).add(bVar4);
                return;
            }
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            Boolean bool = null;
            for (gi.a aVar2 : gVar.f229423n) {
                gi.b bVar7 = aVar2.f247229b;
                int i26 = aVar2.f247228a;
                gi.c cVarA2 = gi.c.a(i26);
                if (cVarA2 == null) {
                    throw new IllegalStateException("visit bmp instance failed, lost type def of typeId: " + i26);
                }
                if (gVar.f229416g.equals(bVar7)) {
                    bVar4 = (gi.b) hi.a.f(byteArrayInputStream2, cVarA2, gVar.f229421l);
                } else if (!gVar.f229417h.equals(bVar7)) {
                    if (bVar4 != null && bool != null) {
                        break;
                    }
                    int i27 = gVar.f229421l;
                    int i28 = cVarA2.f247235e;
                    if (i28 != 0) {
                        i27 = i28;
                    }
                    hi.a.g(byteArrayInputStream2, i27);
                } else {
                    bool = (Boolean) hi.a.f(byteArrayInputStream2, cVarA2, gVar.f229421l);
                }
            }
            byteArrayInputStream2.close();
            i = (bool == null || !bool.booleanValue()) ? 1 : 0;
            if (bVar4 == null || i == 0 || bVar4.equals(gVar.f229422m)) {
                return;
            }
            ((HashSet) gVar.f229410a).add(bVar4);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void k(int i16, gi.b bVar, int i17, int i18, int i19, byte[] bArr) {
        ((HashMap) this.f229408b.f229409b.f229411b).put(bVar, bArr);
    }
}
