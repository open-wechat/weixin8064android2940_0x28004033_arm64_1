package eo;

import android.content.res.AssetManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public abstract class q {

    /* renamed from: a */
    public static p f222341a = new o();

    public static AssetManager a() {
        return f222341a.getAssets() == null ? a3.f181960a.getAssets() : f222341a.getAssets();
    }

    public static boolean b(String str) {
        return f222341a.a(str);
    }
}
