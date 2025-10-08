package com.tencent.mm.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public abstract class tb {
    public static int a(Context context) {
        float fQ = is4.a.q(context);
        if (Float.compare(fQ, is4.a.z(context)) > 0) {
            return R.drawable.b8f;
        }
        is4.a.x(context);
        return Float.compare(fQ, 1.0f) > 0 ? R.drawable.b8h : R.drawable.b8d;
    }

    public static int b(Context context, int i16) {
        return Float.compare(is4.a.q(context), is4.a.z(context)) > 0 ? i16 < 10 ? R.drawable.b8g : R.drawable.b8f : i16 < 10 ? R.drawable.b8e : R.drawable.b8d;
    }
}
