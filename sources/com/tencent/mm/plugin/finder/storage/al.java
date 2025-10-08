package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class al extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final al f119358d = new al();

    public al() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (jl2.m.f280886b) {
            jl2.m.f280886b = false;
            View view = jl2.m.f280888d;
            if (view != null) {
                WindowManager windowManager = jl2.m.f280887c;
                if (windowManager != null) {
                    windowManager.removeView(view);
                }
                jl2.m.f280888d = null;
            }
        } else {
            jl2.m.f280886b = true;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Object systemService = context.getSystemService("window");
            jl2.m.f280887c = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            TextView textView = new TextView(context);
            textView.setPadding(10, 10, 10, 10);
            textView.setBackgroundColor(Color.parseColor("#26000000"));
            textView.setText("\u7ea2\u70b9mock");
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35389aj));
            textView.setTextSize(0, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36665h2));
            textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            textView.setOnClickListener(new jl2.k(context));
            jl2.m.f280888d = textView;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.gravity = 53;
            layoutParams.flags = 8;
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
            WindowManager windowManager2 = jl2.m.f280887c;
            if (windowManager2 != null) {
                windowManager2.addView(jl2.m.f280888d, layoutParams);
            }
        }
        return oh5.f0.f319900a;
    }
}
