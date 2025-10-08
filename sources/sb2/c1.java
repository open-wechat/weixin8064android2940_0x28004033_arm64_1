package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c1 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ d1 f354452d;

    /* renamed from: e */
    public final /* synthetic */ Context f354453e;

    public c1(d1 d1Var, Context context) {
        this.f354452d = d1Var;
        this.f354453e = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocalSetManager$onBindSetManagerInfo$2$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        this.f354452d.f342825a.j(this.f354453e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocalSetManager$onBindSetManagerInfo$2$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354453e.getResources().getColor(R.color.oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
