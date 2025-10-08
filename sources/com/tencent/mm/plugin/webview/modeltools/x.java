package com.tencent.mm.plugin.webview.modeltools;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import wq4.gu5;

/* loaded from: classes6.dex */
public class x implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f173304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f173305b;

    public x(CountDownLatch countDownLatch, Bundle bundle) {
        this.f173304a = countDownLatch;
        this.f173305b = bundle;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.SmartPickWordHelper", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        CountDownLatch countDownLatch = this.f173304a;
        if (i16 != 0 || i17 != 0) {
            countDownLatch.countDown();
            return;
        }
        gu5 gu5Var = (gu5) oVar.f66621b.f66604a;
        String str2 = gu5Var.f400310d;
        Bundle bundle = this.f173305b;
        bundle.putString("PickedWord", str2);
        bundle.putInt("PrefixOffset", gu5Var.f400311e);
        bundle.putInt("SuffixOffset", gu5Var.f400312f);
        bundle.putString("PrefixText", gu5Var.f400313g);
        bundle.putString("SuffixText", gu5Var.f400314h);
        bundle.putInt("IsMainOrSub", gu5Var.f400315i);
        String str3 = gu5Var.f400310d;
        y.f173310a = str3;
        y.f173312c = gu5Var.f400317n;
        y.f173311b = gu5Var.f400316m;
        m2.j("MicroMsg.SmartPickWordHelper", "response: PrefixText: %s, PickedWord: %s, SuffixText: %s, %d, %d, %d", gu5Var.f400313g, str3, gu5Var.f400314h, Integer.valueOf(gu5Var.f400311e), Integer.valueOf(gu5Var.f400312f), Integer.valueOf(gu5Var.f400315i));
        countDownLatch.countDown();
    }
}
