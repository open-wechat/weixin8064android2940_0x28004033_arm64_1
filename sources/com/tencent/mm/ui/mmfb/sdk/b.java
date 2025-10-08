package com.tencent.mm.ui.mmfb.sdk;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import vz0.g0;
import vz0.i0;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f196050d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f196051e;

    /* renamed from: f */
    public final /* synthetic */ String f196052f;

    /* renamed from: g */
    public final /* synthetic */ c f196053g;

    /* renamed from: h */
    public final /* synthetic */ Object f196054h;

    /* renamed from: i */
    public final /* synthetic */ d f196055i;

    public b(d dVar, String str, Bundle bundle, String str2, c cVar, Object obj) {
        this.f196055i = dVar;
        this.f196050d = str;
        this.f196051e = bundle;
        this.f196052f = str2;
        this.f196053g = cVar;
        this.f196054h = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f196053g;
        try {
            ((g0) cVar).a(this.f196055i.f196056a.f(this.f196050d, this.f196051e, this.f196052f), this.f196054h);
        } catch (FileNotFoundException e16) {
            g0 g0Var = (g0) cVar;
            g0Var.getClass();
            m2.e("MicroMsg.RefreshTokenRunner", "onFileNotFoundException", null);
            i0.a(g0Var.f387240a, 2, e16.getMessage());
        } catch (MalformedURLException e17) {
            g0 g0Var2 = (g0) cVar;
            g0Var2.getClass();
            m2.e("MicroMsg.RefreshTokenRunner", "onMalformedURLException", null);
            i0.a(g0Var2.f387240a, 2, e17.getMessage());
        } catch (IOException e18) {
            g0 g0Var3 = (g0) cVar;
            g0Var3.getClass();
            m2.e("MicroMsg.RefreshTokenRunner", "onIOException", null);
            i0.a(g0Var3.f387240a, 2, e18.getMessage());
        }
    }
}
