package com.tencent.mm.plugin.game.model;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public static boolean f131870e;

    /* renamed from: f */
    public static final LinkedList f131871f = new LinkedList();

    /* renamed from: g */
    public static com.tencent.mm.sdk.platformtools.q3 f131872g;

    /* renamed from: d */
    public int f131873d = 0;

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            f131872g.post(new e0(this, n1Var));
            return;
        }
        f131870e = false;
        f131872g.quit();
        rg0.j1.d().s(1215, this);
    }
}
