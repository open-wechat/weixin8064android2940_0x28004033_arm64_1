package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AndroidComposeView androidComposeView) {
        super(1);
        this.f6471d = androidComposeView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.a command = (di5.a) obj;
        kotlin.jvm.internal.o.g(command, "command");
        AndroidComposeView androidComposeView = this.f6471d;
        Handler handler = androidComposeView.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            command.invoke();
        } else {
            Handler handler2 = androidComposeView.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.w$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        di5.a tmp0 = command;
                        kotlin.jvm.internal.o.g(tmp0, "$tmp0");
                        tmp0.invoke();
                    }
                });
            }
        }
        return oh5.f0.f319900a;
    }
}
