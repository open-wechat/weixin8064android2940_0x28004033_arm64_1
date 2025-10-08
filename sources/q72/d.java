package q72;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.a72;

/* loaded from: classes.dex */
public final class d extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f333576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f333577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a72 f333578f;

    public d(e eVar, Context context, a72 a72Var) {
        this.f333576d = eVar;
        this.f333577e = context;
        this.f333578f = a72Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/LocationCommentConvert$setPoiIconSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        e.n(this.f333576d, this.f333577e, this.f333578f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/LocationCommentConvert$setPoiIconSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
    }
}
