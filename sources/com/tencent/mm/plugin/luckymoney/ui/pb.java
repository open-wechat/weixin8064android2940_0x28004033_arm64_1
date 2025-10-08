package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class pb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138679d;

    public pb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138679d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138679d;
        intent.putExtra("key_username", luckyMoneyNewPrepareUI.f137603y1);
        intent.setClass(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyIndexUI.class);
        intent.addFlags(67108864);
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onSceneEnd$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onSceneEnd$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewPrepareUI.finish();
    }
}
