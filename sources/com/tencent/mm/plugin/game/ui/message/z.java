package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.plugin.game.model.o1;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes6.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f133210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f133211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f133212f;

    public z(InteractiveMsgMRecycleView interactiveMsgMRecycleView, String str, boolean z16, int i16) {
        this.f133210d = str;
        this.f133211e = z16;
        this.f133212f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        o1 o1VarGa = ((p1) ((s1) bv4.n0.c(s1.class))).ga();
        o1VarGa.getClass();
        o1VarGa.execSQL("GameRawMessage", "update GameRawMessage set isGreet=" + this.f133211e + " , relationType = " + this.f133212f + " where quickResponseContentId = \"" + this.f133210d + "\"");
    }
}
