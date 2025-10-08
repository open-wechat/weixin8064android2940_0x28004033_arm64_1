package jd2;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class e extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f279353d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f279354e;

    public e(String url, Context context) {
        o.g(url, "url");
        o.g(context, "context");
        this.f279353d = url;
        this.f279354e = new WeakReference(context);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ui/SimpleURLSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        Context context = (Context) this.f279354e.get();
        if (context == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ui/SimpleURLSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f279353d);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ui/SimpleURLSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        Context context = (Context) this.f279354e.get();
        if (context == null) {
            return;
        }
        ds5.setColor(context.getResources().getColor(R.color.f36137vo));
    }
}
