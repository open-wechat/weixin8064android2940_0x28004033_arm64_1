package lj5;

import androidx.exifinterface.media.ExifInterface;

/* loaded from: classes14.dex */
public final class h0 implements g0 {

    /* renamed from: a */
    public static final h0 f298444a = new h0();

    public f0 a(String representation) {
        bk5.e eVar;
        f0 d0Var;
        kotlin.jvm.internal.o.g(representation, "representation");
        char cCharAt = representation.charAt(0);
        bk5.e[] eVarArrValues = bk5.e.values();
        int length = eVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i16];
            if (eVar.h().charAt(0) == cCharAt) {
                break;
            }
            i16++;
        }
        if (eVar != null) {
            return new e0(eVar);
        }
        if (cCharAt == 'V') {
            return new e0(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            d0Var = new c0(a(strSubstring));
        } else {
            if (cCharAt == 'L') {
                wk5.n0.B(representation, ';', false, 2, null);
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            d0Var = new d0(strSubstring2);
        }
        return d0Var;
    }

    public d0 b(String internalName) {
        kotlin.jvm.internal.o.g(internalName, "internalName");
        return new d0(internalName);
    }

    public String c(f0 type) {
        String strH;
        kotlin.jvm.internal.o.g(type, "type");
        if (type instanceof c0) {
            return "[" + c(((c0) type).f298416i);
        }
        if (type instanceof e0) {
            bk5.e eVar = ((e0) type).f298433i;
            return (eVar == null || (strH = eVar.h()) == null) ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : strH;
        }
        if (!(type instanceof d0)) {
            throw new oh5.j();
        }
        return "L" + ((d0) type).f298420i + ';';
    }
}
