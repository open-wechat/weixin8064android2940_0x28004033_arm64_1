package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;

/* loaded from: classes11.dex */
public abstract class k {
    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            za.d dVar = new za.d(stringWriter);
            dVar.f443022h = true;
            com.google.gson.internal.bind.e.A.c(dVar, this);
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new AssertionError(e16);
        }
    }
}
