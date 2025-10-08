package t8;

import android.net.Uri;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final g8.e[] f362221a;

    /* renamed from: b, reason: collision with root package name */
    public final g8.g f362222b;

    /* renamed from: c, reason: collision with root package name */
    public g8.e f362223c;

    public r(g8.e[] eVarArr, g8.g gVar) {
        this.f362221a = eVarArr;
        this.f362222b = gVar;
    }

    public g8.e a(g8.f fVar, Uri uri) throws r0 {
        g8.e eVar = this.f362223c;
        if (eVar != null) {
            return eVar;
        }
        g8.e[] eVarArr = this.f362221a;
        int length = eVarArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            g8.e eVar2 = eVarArr[i16];
            try {
                if (eVar2.e(fVar)) {
                    this.f362223c = eVar2;
                    ((g8.b) fVar).f236655e = 0;
                    break;
                }
            } catch (EOFException unused) {
            } catch (Throwable th6) {
                ((g8.b) fVar).f236655e = 0;
                throw th6;
            }
            ((g8.b) fVar).f236655e = 0;
            i16++;
        }
        g8.e eVar3 = this.f362223c;
        if (eVar3 != null) {
            eVar3.d(this.f362222b);
            return this.f362223c;
        }
        StringBuilder sb6 = new StringBuilder("None of the available extractors (");
        int i17 = j9.d0.f278579a;
        StringBuilder sb7 = new StringBuilder();
        for (int i18 = 0; i18 < eVarArr.length; i18++) {
            sb7.append(eVarArr[i18].getClass().getSimpleName());
            if (i18 < eVarArr.length - 1) {
                sb7.append(", ");
            }
        }
        sb6.append(sb7.toString());
        sb6.append(") could read the stream.");
        throw new r0(sb6.toString(), uri);
    }
}
