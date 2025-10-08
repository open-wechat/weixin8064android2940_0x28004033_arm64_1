package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.ad1;

/* loaded from: classes3.dex */
public final class h1 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ad1 f354494e;

    public h1(Context context, ad1 ad1Var) {
        this.f354493d = context;
        this.f354494e = ad1Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocation$Companion$setPoiSpan$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        j1.f354501j.b(this.f354493d, this.f354494e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocation$Companion$setPoiSpan$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354493d.getResources().getColor(R.color.f35882oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
