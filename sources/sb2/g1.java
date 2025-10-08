package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.ad1;

/* loaded from: classes3.dex */
public final class g1 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ad1 f354490e;

    public g1(Context context, ad1 ad1Var) {
        this.f354489d = context;
        this.f354490e = ad1Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocation$Companion$setPoiSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        j1.f354501j.b(this.f354489d, this.f354490e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocation$Companion$setPoiSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354489d.getResources().getColor(R.color.f35882oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
