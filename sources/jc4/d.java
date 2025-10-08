package jc4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f279155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f279156e;

    public d(kotlin.jvm.internal.h0 h0Var, TextView textView) {
        this.f279155d = h0Var;
        this.f279156e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f279155d;
        m2.j("MicroMsg.EditVideoPreviewPlugin", "DEBUG showVideoDebugInfoIfNeed %s", h0Var.f292782d);
        TextView textView = this.f279156e;
        textView.setVisibility(0);
        textView.setText((CharSequence) h0Var.f292782d);
    }
}
