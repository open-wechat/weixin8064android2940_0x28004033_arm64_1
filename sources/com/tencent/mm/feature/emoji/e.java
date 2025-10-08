package com.tencent.mm.feature.emoji;

import java.io.InputStream;
import java.lang.ref.WeakReference;

@cv4.b
/* loaded from: classes10.dex */
public class e extends bv4.w implements com.tencent.mm.feature.emoji.api.j5 {
    public com.tencent.mm.plugin.gif.b aa(String str, InputStream inputStream) {
        com.tencent.mm.plugin.gif.d dVarC = com.tencent.mm.plugin.gif.d.c();
        if (inputStream == null) {
            dVarC.getClass();
            return null;
        }
        on0.f fVar = (on0.f) dVarC.f133663b;
        com.tencent.mm.plugin.gif.b bVar = fVar.get(str) != null ? (com.tencent.mm.plugin.gif.b) ((WeakReference) fVar.get(str)).get() : null;
        if (bVar != null) {
            return bVar;
        }
        com.tencent.mm.plugin.gif.k kVar = new com.tencent.mm.plugin.gif.k(inputStream);
        fVar.put(str, new WeakReference(kVar));
        return kVar;
    }
}
