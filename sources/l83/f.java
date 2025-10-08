package l83;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f296606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(0);
        this.f296606d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f296606d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (com.tencent.mm.plugin.multitalk.ui.b0) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.multitalk.ui.b0.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
