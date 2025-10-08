package wm4;

import android.content.res.AssetManager;

/* loaded from: classes6.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z2 f393981d = new z2();

    public z2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
        a3 a3Var = a3.f393682a;
        kotlin.jvm.internal.o.d(assets);
        StringBuilder sb6 = new StringBuilder("xlab/");
        String str = a3.f393687f;
        sb6.append(str);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        String str2 = a3.f393684c;
        sb7.append(str2);
        sb7.append('/');
        sb7.append(str);
        a3Var.b(assets, string, sb7.toString());
        StringBuilder sb8 = new StringBuilder("xlab/");
        String str3 = a3.f393689h;
        sb8.append(str3);
        a3Var.b(assets, sb8.toString(), str2 + '/' + str3);
        StringBuilder sb9 = new StringBuilder("xlab/");
        String str4 = a3.f393690i;
        sb9.append(str4);
        a3Var.b(assets, sb9.toString(), str2 + '/' + str4);
        StringBuilder sb10 = new StringBuilder("xlab/");
        String str5 = a3.f393685d;
        sb10.append(str5);
        a3Var.b(assets, sb10.toString(), str2 + '/' + str5);
        return oh5.f0.f319900a;
    }
}
