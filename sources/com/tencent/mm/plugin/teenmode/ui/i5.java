package com.tencent.mm.plugin.teenmode.ui;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class i5 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainFinder f163128d;

    public i5(SettingsTeenModeMainFinder settingsTeenModeMainFinder) {
        this.f163128d = settingsTeenModeMainFinder;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder$7", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        d05.u uVar = d05.u.f207372a;
        w2 w2Var = (w2) uVar.c(this.f163128d.getContext()).a(w2.class);
        w2Var.getClass();
        AppCompatActivity activity = w2Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        new qo2.q(activity).show();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder$7", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f163128d.getResources().getColor(R.color.Link_100));
        textPaint.setUnderlineText(false);
    }
}
