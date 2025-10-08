package com.tencent.mm.plugin.webview.luggage;

import java.util.Map;

/* loaded from: classes6.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f172643d;

    /* renamed from: e */
    public final /* synthetic */ String f172644e;

    /* renamed from: f */
    public final /* synthetic */ Map f172645f;

    /* renamed from: g */
    public final /* synthetic */ a1 f172646g;

    public x0(a1 a1Var, String str, String str2, Map map) {
        this.f172646g = a1Var;
        this.f172643d = str;
        this.f172644e = str2;
        this.f172645f = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172646g.f172106a.E(this.f172643d, this.f172644e, this.f172645f);
    }
}
