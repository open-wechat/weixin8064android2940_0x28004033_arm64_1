package com.tencent.mm.plugin.expansions;

import android.content.res.AssetManager;
import com.tencent.mm.sdk.platformtools.a3;
import java.io.File;

/* loaded from: classes11.dex */
public class d0 implements sv4.c {
    @Override // sv4.c
    public File a() {
        return new File(a3.f181960a.getApplicationInfo().nativeLibraryDir);
    }

    @Override // sv4.c
    public AssetManager getAssets() {
        return a3.f181960a.getAssets();
    }
}
