package com.tencent.mm.vfs;

import com.tencent.mm.vfs.AssetsSchemeResolver;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class k implements j65.j {

    /* renamed from: d */
    public final /* synthetic */ String f199706d;

    /* renamed from: e */
    public final /* synthetic */ AssetsSchemeResolver.AssetsFileSystem f199707e;

    public k(AssetsSchemeResolver.AssetsFileSystem assetsFileSystem, String str) {
        this.f199707e = assetsFileSystem;
        this.f199706d = str;
    }

    @Override // j65.j
    public Object d(Object obj) throws Throwable {
        InputStream inputStreamOpen;
        x1 x1Var;
        String str = (String) obj;
        String str2 = this.f199706d + str;
        InputStream inputStream = null;
        try {
            inputStreamOpen = this.f199707e.f199379e.open(str2);
        } catch (IOException unused) {
            inputStreamOpen = null;
        } catch (Throwable th6) {
            th = th6;
            e8.c(inputStream);
            throw th;
        }
        try {
            try {
                x1Var = new x1(this.f199707e, str2, str, inputStreamOpen.available(), 0L, 0L, false);
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStreamOpen;
                e8.c(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            x1Var = new x1(this.f199707e, str2, str, 0L, 0L, 0L, true);
            e8.c(inputStreamOpen);
            return x1Var;
        }
        e8.c(inputStreamOpen);
        return x1Var;
    }
}
