package com.tencent.mm.plugin.luckymoney.appbrand.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyCompleteUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import o13.a;
import o13.c;
import o13.d;
import r13.b;

/* loaded from: classes10.dex */
public abstract class WxaLuckyMoneyBaseUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public c f136335e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f136336f = 4095;

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f136337g = new SparseArray();

    /* renamed from: h, reason: collision with root package name */
    public final Class[][] f136338h = {new Class[]{b.class, WxaLuckyMoneyReceiveUI.class}, new Class[]{q13.c.class, WxaLuckyMoneyPrepareUI.class}, new Class[]{p13.b.class, WxaLuckyMoneyDetailUI.class}, new Class[]{q13.b.class, WxaLuckyMoneyCompleteUI.class}};

    public void K6(Class cls, Intent intent, d dVar) {
        if (getMainLooper().getThread() != Thread.currentThread()) {
            runOnUiThread(new a(this, cls, intent, dVar));
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        Class<?> cls2 = null;
        for (Class<?>[] clsArr : this.f136338h) {
            if (clsArr[0] == cls) {
                cls2 = clsArr[1];
            }
        }
        if (cls2 == null) {
            throw new IllegalStateException("proceed to ui = [" + cls.getName() + "], but Target is null");
        }
        intent.setClass(getContext(), cls2);
        if (dVar != null) {
            int i16 = this.f136336f;
            this.f136336f = i16 + 1;
            startActivityForResult(intent, i16);
            this.f136337g.put(i16, dVar);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyBaseUI", "proceed", "(Ljava/lang/Class;Landroid/content/Intent;Lcom/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyUIRouter$OnBackListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyBaseUI", "proceed", "(Ljava/lang/Class;Landroid/content/Intent;Lcom/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyUIRouter$OnBackListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        d dVar = (d) this.f136337g.get(i16);
        if (dVar == null) {
            super.onActivityResult(i16, i17, intent);
        } else {
            m2.j("MicroMsg.HjLuckyMoneyBaseUI", "damon warns you, requestCode == [%d], I used it, and skip. check your code if needed!!!!", Integer.valueOf(i16));
            dVar.a(i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c cVar = new c(this);
        this.f136335e = cVar;
        Resources resources = cVar.f138417a.getResources();
        ColorDrawable colorDrawable = new ColorDrawable(resources.getColor(R.color.f36171wx));
        int color = resources.getColor(R.color.f36172wy);
        int color2 = resources.getColor(R.color.f36178x3);
        int color3 = resources.getColor(R.color.f36178x3);
        int color4 = resources.getColor(R.color.f36184x9);
        if (cVar.f138417a.getSupportActionBar() != null) {
            cVar.f138417a.getSupportActionBar().w(colorDrawable);
            View viewJ = cVar.f138417a.getSupportActionBar().j();
            if (viewJ != null) {
                View viewFindViewById = viewJ.findViewById(R.id.d0v);
                if (viewFindViewById != null && color != 0) {
                    viewFindViewById.setBackgroundColor(color);
                }
                TextView textView = (TextView) viewJ.findViewById(android.R.id.text1);
                if (textView != null && color2 != 0) {
                    textView.setTextColor(color2);
                }
                TextView textView2 = (TextView) viewJ.findViewById(android.R.id.text2);
                if (textView2 != null && color3 != 0) {
                    textView2.setTextColor(color3);
                }
                ImageView imageView = (ImageView) viewJ.findViewById(R.id.actionbar_up_indicator_btn);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.alp);
                }
            }
            if (color4 != 0) {
                Window window = cVar.f138417a.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(color4);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f136335e = null;
        this.f136337g.clear();
        super.onDestroy();
    }
}
