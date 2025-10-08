package q72;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.a72;

/* loaded from: classes.dex */
public final class c extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ e f333573d;

    /* renamed from: e */
    public final /* synthetic */ Context f333574e;

    /* renamed from: f */
    public final /* synthetic */ a72 f333575f;

    public c(e eVar, Context context, a72 a72Var) {
        this.f333573d = eVar;
        this.f333574e = context;
        this.f333575f = a72Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/LocationCommentConvert$setCitySpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        e.n(this.f333573d, this.f333574e, this.f333575f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/LocationCommentConvert$setCitySpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        ds5.setColor(this.f333574e.getResources().getColor(R.color.oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
