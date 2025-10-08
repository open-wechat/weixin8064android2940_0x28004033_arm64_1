package com.google.gson;

import java.io.IOException;
import java.util.Date;

/* loaded from: classes11.dex */
final class DefaultDateTypeAdapter extends r {
    @Override // com.google.gson.r
    public Object b(za.b bVar) throws IOException {
        if (bVar.I() == za.c.NULL) {
            bVar.C();
            return null;
        }
        bVar.E();
        throw null;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) throws IOException {
        if (((Date) obj) != null) {
            throw null;
        }
        dVar.q();
    }

    public String toString() {
        throw null;
    }
}
