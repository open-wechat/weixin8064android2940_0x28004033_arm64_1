package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ForegroundColorSpan;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class f0 extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f73240g;

    /* renamed from: h, reason: collision with root package name */
    public SpannableStringBuilder f73241h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        setTextSize(0, is4.a.f(context, R.dimen.f36741j9));
        setVerticalScrollBarEnabled(true);
        setMovementMethod(new ScrollingMovementMethod());
        this.f73240g = new LinkedList();
        this.f73241h = new SpannableStringBuilder();
    }

    public final void a(String str, int i16) {
        LinkedList linkedList = this.f73240g;
        if (1000 <= linkedList.size()) {
            this.f73241h.delete(0, ((String) linkedList.removeFirst()).length());
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i16), 0, str.length(), 33);
        this.f73241h.append((CharSequence) spannableString);
        setText(this.f73241h);
        post(new e0(this));
        linkedList.addLast(str);
    }
}
