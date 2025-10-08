package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.jl3;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ jl3 f131879d;

    /* renamed from: e */
    public final /* synthetic */ h f131880e;

    public g(h hVar, jl3 jl3Var) {
        this.f131880e = hVar;
        this.f131879d = jl3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f131880e.f131887d;
        String str2 = l.f131921a;
        jl3 jl3Var = this.f131879d;
        if (jl3Var == null) {
            return;
        }
        LinkedList linkedList = jl3Var.f402518d;
        if (x8.L0(linkedList)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCommOpertionProcessor", "menu list is null. appid:%s", str);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(linkedList);
        l.a(arrayList, new i(str, jl3Var));
    }
}
