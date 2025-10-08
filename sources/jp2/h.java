package jp2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import gf5.m4;

/* loaded from: classes9.dex */
public final class h extends b {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f281714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, z config) {
        super(context, q.f281756i, config);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        TextView textView = new TextView(context);
        textView.setTextSize(12.0f);
        textView.setTextColor(is4.a.d(context, R.color.f35361a84));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.f281714d = textView;
    }

    @Override // jp2.b
    public View b(m4 item) {
        kotlin.jvm.internal.o.g(item, "item");
        if (item.X == 0) {
            return null;
        }
        TextView textView = this.f281714d;
        textView.setText(item.hasFieldNumber(8) ? item.f242191n : "");
        return textView;
    }
}
