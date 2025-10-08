package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import java.util.HashMap;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class m2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f172525d;

    public m2(v2 v2Var) {
        this.f172525d = v2Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        v2 v2Var = this.f172525d;
        e0 e0Var = v2Var.f172605a;
        Context context = e0Var.f443406d;
        com.tencent.mm.plugin.webview.luggage.menu.y yVar = v2Var.f172606b;
        for (com.tencent.mm.plugin.webview.luggage.menu.z zVar : yVar.f172537a) {
            if (!zVar.f172541c && zVar.f172543e) {
                com.tencent.mm.plugin.webview.luggage.menu.a aVar = (com.tencent.mm.plugin.webview.luggage.menu.a) ((HashMap) yVar.f172538b).get(Integer.valueOf(zVar.f172539a));
                if (aVar != null) {
                    aVar.a(context, e0Var, g4Var);
                }
            }
        }
    }
}
