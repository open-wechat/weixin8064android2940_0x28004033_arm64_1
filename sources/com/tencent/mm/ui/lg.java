package com.tencent.mm.ui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class lg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f195929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg(Context context) {
        super(0);
        this.f195929d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f195929d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        WeakReference weakReference = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).f277661f;
        if (weakReference != null) {
            return (PullDownListView) weakReference.get();
        }
        return null;
    }
}
