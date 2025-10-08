package com.tencent.mm.plugin.finder.live.view;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f110302d;

    public tc(yc ycVar) {
        this.f110302d = ycVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        TextView textView = (TextView) this.f110302d.f110428d.findViewById(R.id.f40679cw1);
        if (textView != null) {
            String string = textView.getContext().getResources().getString(R.string.nm9);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{xi0.l.a(xi0.m.f423963a, iIntValue, ":", false, false, false, 24, null)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            textView.setText(str);
        }
        return oh5.f0.f319900a;
    }
}
