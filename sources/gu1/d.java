package gu1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import gq.r0;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d extends r0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a6e, (ViewGroup) null, false);
        o.f(viewInflate, "inflate(...)");
        super(viewInflate, null);
    }
}
