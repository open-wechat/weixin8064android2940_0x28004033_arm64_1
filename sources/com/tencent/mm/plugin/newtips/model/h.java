package com.tencent.mm.plugin.newtips.model;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.f96;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f143542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Pair f143543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f143544f;

    public h(a aVar, Pair pair, boolean z16) {
        this.f143542d = aVar;
        this.f143543e = pair;
        this.f143544f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f143542d;
        Pair pair = this.f143543e;
        boolean z16 = this.f143544f;
        Pair pairF = i.f(aVar, pair, z16);
        Object[] objArr = new Object[6];
        objArr[0] = aVar.getPath();
        Object obj = pair.first;
        if (obj == null) {
            obj = "null";
        }
        objArr[1] = obj;
        objArr[2] = i.m((f96) pair.second);
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = pairF.first;
        objArr[5] = pairF.second;
        m2.j("MicroMsg.NewTips.NewTipsHelper", "showNewTipsMainThread() path:%s pair:(%s, %s) show:%s state:%s result:%s", objArr);
    }
}
