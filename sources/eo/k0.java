package eo;

import vn.v1;

/* loaded from: classes7.dex */
public abstract class k0 {
    public static String a(String str) {
        vn.o oVar;
        int i16;
        return (str == null || (i16 = (oVar = v1.f384945m).f384864j) == 2 || oVar.f384870p == 1 || i16 != 1 || !str.contains("\n")) ? str : str.replace("\n", " ");
    }
}
