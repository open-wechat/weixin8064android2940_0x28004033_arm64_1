package com.google.gson;

import java.io.IOException;

/* loaded from: classes11.dex */
class Gson$3 extends r {
    @Override // com.google.gson.r
    public Object b(za.b bVar) throws IOException {
        if (bVar.I() != za.c.NULL) {
            return Long.valueOf(bVar.z());
        }
        bVar.C();
        return null;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            dVar.q();
        } else {
            dVar.A(number.toString());
        }
    }
}
