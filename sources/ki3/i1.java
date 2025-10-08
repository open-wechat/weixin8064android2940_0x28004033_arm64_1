package ki3;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f290091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f290092e;

    public i1(kotlin.jvm.internal.h0 h0Var, TextView textView) {
        this.f290091d = h0Var;
        this.f290092e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f290091d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "DEBUG showVideoDebugInfoIfNeed %s", h0Var.f292782d);
        TextView textView = this.f290092e;
        textView.setVisibility(0);
        textView.setText((CharSequence) h0Var.f292782d);
    }
}
