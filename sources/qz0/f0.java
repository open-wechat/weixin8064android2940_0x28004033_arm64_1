package qz0;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f0 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f341001d;

    public f0(BindLinkedInUI bindLinkedInUI) {
        this.f341001d = bindLinkedInUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f341001d.getResources().getColor(R.color.f36137vo));
        textPaint.setUnderlineText(false);
    }
}
