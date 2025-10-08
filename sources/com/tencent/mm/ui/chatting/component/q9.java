package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class q9 implements Runnable {

    /* renamed from: d */
    public final com.tencent.mm.storage.i8 f188000d;

    /* renamed from: e */
    public final com.tencent.mm.modelimage.e0 f188001e;

    /* renamed from: f */
    public final int f188002f;

    /* renamed from: g */
    public final /* synthetic */ s9 f188003g;

    public q9(s9 s9Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, int i16) {
        this.f188003g = s9Var;
        this.f188000d = i8Var;
        this.f188001e = e0Var;
        this.f188002f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashSet hashSet = hu0.c3.Ma().f265160u;
        StringBuilder sb6 = new StringBuilder("image_");
        com.tencent.mm.storage.i8 i8Var = this.f188000d;
        sb6.append(i8Var.getMsgId());
        hashSet.add(sb6.toString());
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.c2.ga().b(this.f188001e.f66876a, p53.k1.a(i8Var), 0, Integer.valueOf(this.f188002f), R.drawable.bzt, this.f188003g, -1, true);
    }
}
