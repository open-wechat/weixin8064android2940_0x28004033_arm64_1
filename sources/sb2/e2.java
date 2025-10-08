package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import md2.k4;

/* loaded from: classes3.dex */
public final class e2 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f354478e;

    public e2(Context context, f2 f2Var) {
        this.f354477d = context;
        this.f354478e = f2Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemShopMsgAnchorTips$initSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        k4.f304092a.I(this.f354477d, this.f354478e.f354487i);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemShopMsgAnchorTips$initSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354477d.getResources().getColor(R.color.f35882oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
