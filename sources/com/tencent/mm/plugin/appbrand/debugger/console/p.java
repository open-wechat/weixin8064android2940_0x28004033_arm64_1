package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.widget.AppCompatButton;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class p extends AppCompatButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) throws Resources.NotFoundException {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        setMinHeight(is4.a.f(context, R.dimen.f36732j0));
        setMinWidth(is4.a.f(context, R.dimen.f36731iz));
        setGravity(17);
        setTextSize(0, is4.a.f(context, R.dimen.f36730iy));
        int iF = is4.a.f(context, R.dimen.f36729ix);
        setPadding(iF, 0, iF, 0);
        setAllCaps(false);
        setTextColor(u3.j.b(context, R.color.f35675io));
        setBackgroundResource(R.drawable.f37863jo);
        setText("Console");
    }
}
