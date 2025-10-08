package ph1;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y0 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public long f327304d;

    /* renamed from: e, reason: collision with root package name */
    public final int f327305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f327306f;

    public y0(z0 z0Var, di5.a aVar) {
        this.f327306f = aVar;
        this.f327305e = z0Var.getContext().getColor(R.color.Link_100);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$setHintAndClickableStr$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f327304d < 500) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$setHintAndClickableStr$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f327304d = jCurrentTimeMillis;
        this.f327306f.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$setHintAndClickableStr$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f327305e);
    }
}
