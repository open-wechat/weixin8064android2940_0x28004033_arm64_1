package com.tencent.mm.plugin.game.luggage;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f131385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f131386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e20.e f131387f;

    public k1(Class cls, String str, e20.e eVar) {
        this.f131385d = cls;
        this.f131386e = str;
        this.f131387f = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.o0 o0Var = new zc.o0(a3.f181960a, this.f131385d);
        HashMap map = p1.f131450a;
        String str = this.f131386e;
        map.put(str, o0Var);
        p1.f131451b.remove(str);
        if (!TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.PreloadGameWebCoreHelp", "loadUrl: %s", str);
            o0Var.j(str);
        }
        e20.e eVar = this.f131387f;
        if (eVar != null) {
            eVar.a();
        }
    }
}
