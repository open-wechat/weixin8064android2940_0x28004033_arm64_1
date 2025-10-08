package fi;

import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes14.dex */
public class a extends h {

    /* renamed from: b */
    public final /* synthetic */ b f229404b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, h hVar) {
        super(hVar);
        this.f229404b = bVar;
    }

    @Override // fi.h
    public void e(gi.b bVar, int i16, gi.b bVar2, byte[] bArr) {
        gi.b bVar3;
        gi.b bVar4;
        b bVar5 = this.f229404b;
        try {
            if (bVar2.equals(bVar5.f229405b.f229415f)) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                gi.a[] aVarArr = bVar5.f229405b.f229423n;
                int length = aVarArr.length;
                int i17 = 0;
                int i18 = 0;
                while (true) {
                    if (i17 >= length) {
                        bVar3 = null;
                        break;
                    }
                    gi.a aVar = aVarArr[i17];
                    gi.b bVar6 = aVar.f247229b;
                    int i19 = aVar.f247228a;
                    gi.c cVarA = gi.c.a(i19);
                    if (cVarA == null) {
                        throw new IllegalStateException("visit instance failed, lost type def of typeId: " + i19);
                    }
                    if (bVar5.f229405b.f229416g.equals(bVar6)) {
                        bVar3 = (gi.b) hi.a.f(byteArrayInputStream, cVarA, bVar5.f229405b.f229421l);
                        break;
                    }
                    int i26 = bVar5.f229405b.f229421l;
                    int i27 = cVarA.f247235e;
                    if (i27 != 0) {
                        i26 = i27;
                    }
                    hi.a.g(byteArrayInputStream, i26);
                    i18 += i26;
                    i17++;
                }
                if (bVar3 != null && (bVar4 = (gi.b) ((HashMap) bVar5.f229405b.f229412c).get(bVar3)) != null && !bVar3.equals(bVar4) && !bVar3.equals(bVar5.f229405b.f229422m)) {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    byteBufferWrap.position(i18);
                    byteBufferWrap.put(bVar4.f247231a);
                }
            }
            super.e(bVar, i16, bVar2, bArr);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void k(int i16, gi.b bVar, int i17, int i18, int i19, byte[] bArr) {
        b bVar2 = this.f229404b;
        gi.b bVar3 = (gi.b) ((HashMap) bVar2.f229405b.f229412c).get(bVar);
        if ((bVar3 == null || !bVar.equals(bVar3)) && !((HashSet) bVar2.f229405b.f229413d).contains(bVar)) {
            return;
        }
        super.k(i16, bVar, i17, i18, i19, bArr);
    }
}
