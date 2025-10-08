package gr4;

import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import java.io.File;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f255508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f255509f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f255510g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RecoveryToolsUI recoveryToolsUI, TextView textView, TextView textView2, ProgressBar progressBar) {
        super(0);
        this.f255507d = recoveryToolsUI;
        this.f255508e = textView;
        this.f255509f = textView2;
        this.f255510g = progressBar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar;
        TextView textView = this.f255509f;
        TextView textView2 = this.f255508e;
        ProgressBar progressBar = this.f255510g;
        RecoveryToolsUI recoveryToolsUI = this.f255507d;
        try {
            File fileA = tr4.b.a((File) ((oh5.n) recoveryToolsUI.f181722e).getValue());
            if (fileA != null) {
                recoveryToolsUI.runOnUiThread(new a(recoveryToolsUI, fileA));
            }
            recoveryToolsUI.runOnUiThread(new b(textView2, textView, fileA, recoveryToolsUI));
            dVar = new d(progressBar);
        } catch (Throwable th6) {
            try {
                recoveryToolsUI.runOnUiThread(new c(textView2, textView, recoveryToolsUI, oh5.a.b(th6)));
                dVar = new d(progressBar);
            } catch (Throwable th7) {
                recoveryToolsUI.runOnUiThread(new d(progressBar));
                throw th7;
            }
        }
        recoveryToolsUI.runOnUiThread(dVar);
        return f0.f319900a;
    }
}
