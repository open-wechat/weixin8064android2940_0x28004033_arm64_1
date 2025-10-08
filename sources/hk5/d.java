package hk5;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import jk5.c0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nj5.r0;
import ti5.v0;
import uj5.h;
import uj5.h0;
import uj5.l;
import uj5.z;

/* loaded from: classes14.dex */
public final class d {
    public d(i iVar) {
    }

    public final e a(sj5.c fqName, c0 storageManager, v0 module, InputStream inputStream, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z17;
        r0 r0Var;
        o.g(fqName, "fqName");
        o.g(storageManager, "storageManager");
        o.g(module, "module");
        o.g(inputStream, "inputStream");
        try {
            oj5.b bVarA = oj5.b.f320262f.a(inputStream);
            oj5.b ourVersion = oj5.b.f320263g;
            o.g(ourVersion, "ourVersion");
            int i16 = bVarA.f327797c;
            int i17 = ourVersion.f327797c;
            int i18 = ourVersion.f327796b;
            int i19 = bVarA.f327796b;
            if (i19 == 0) {
                if (i18 == 0 && i16 == i17) {
                }
            } else {
                z17 = i19 == i18 && i16 <= i17;
            }
            if (z17) {
                l lVar = new l();
                oj5.c.a(lVar);
                uj5.d dVar = (uj5.d) r0.f312285q;
                dVar.getClass();
                h hVar = new h(inputStream);
                h0 h0Var = (h0) dVar.a(hVar, lVar);
                try {
                    hVar.a(0);
                    dVar.b(h0Var);
                    r0Var = (r0) h0Var;
                } catch (z e16) {
                    e16.f373541d = h0Var;
                    throw e16;
                }
            } else {
                r0Var = null;
            }
            ai5.b.a(inputStream, null);
            if (r0Var != null) {
                return new e(fqName, storageManager, module, r0Var, bVarA, z16, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + bVarA + ". Please update Kotlin");
        } finally {
        }
    }
}
