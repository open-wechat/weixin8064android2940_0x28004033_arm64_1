package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.method.ScrollingMovementMethod;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.skyline.jni.SkylineJNI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tw4.e1;

/* loaded from: classes6.dex */
public final class k0 implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) throws Resources.NotFoundException {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        HashMap map = new HashMap();
        SkylineJNI.getSkylineDebugInfo(map);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add("[" + ((String) entry.getKey()) + "] " + ((String) entry.getValue()));
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = ((String) next) + '\n' + ((String) it.next());
        }
        TextView textView = new TextView(context);
        textView.setText((String) next);
        textView.setGravity(8388627);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(context.getResources().getColor(R.color.a0c));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        e1.p(context, null, textView, null).setCanceledOnTouchOutside(false);
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "Skyline\u8c03\u8bd5\u4fe1\u606f";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a() && pageView.m1();
    }
}
