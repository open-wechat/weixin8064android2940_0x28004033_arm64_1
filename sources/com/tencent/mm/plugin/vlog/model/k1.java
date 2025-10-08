package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class k1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final r4 f165563d = r4.M("MicroMsg.VLogDataManager");

    /* renamed from: e, reason: collision with root package name */
    public final List f165564e;

    static {
        new j1(null);
    }

    public k1() {
        new LinkedList();
        new LinkedHashMap();
        new LinkedList();
        this.f165564e = new ArrayList();
        rg0.j1.d().a(1469, this);
        rg0.j1.d().a(2972, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof hb4.a) {
            if (i16 == 0 && i17 == 0) {
                ((hb4.a) n1Var).getClass();
                kotlin.jvm.internal.o.o("response");
                throw null;
            }
            m2.s("MicroMsg.VLogDataManager", "generate vlog from server error, errType = " + i16 + ", errCode = " + i17, null);
        }
    }
}
