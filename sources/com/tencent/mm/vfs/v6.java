package com.tencent.mm.vfs;

import java.io.IOException;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class v6 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f199901a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z2 f199902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashSet f199903c;

    public v6(int i16, z2 z2Var, HashSet hashSet) {
        this.f199901a = i16;
        this.f199902b = z2Var;
        this.f199903c = hashSet;
    }

    @Override // com.tencent.mm.vfs.b8
    public boolean accept(Object obj) {
        boolean zV;
        x1 x1Var = (x1) obj;
        String strSubstring = x1Var.f199917a.substring(this.f199901a);
        if (!strSubstring.startsWith("/")) {
            strSubstring = "/".concat(strSubstring);
        }
        StringBuilder sb6 = new StringBuilder();
        z2 z2Var = this.f199902b;
        sb6.append(z2Var.f199953b);
        sb6.append(strSubstring);
        String string = sb6.toString();
        try {
            zV = z2Var.f199952a.v(string, x1Var.f199923g, x1Var.f199917a);
        } catch (IOException unused) {
            zV = false;
        }
        if (zV) {
            this.f199903c.add(string);
        }
        return !zV;
    }
}
