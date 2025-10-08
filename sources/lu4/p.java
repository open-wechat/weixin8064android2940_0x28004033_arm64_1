package lu4;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f300794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(0);
        this.f300794d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f300794d;
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).finish();
        }
        return f0.f319900a;
    }
}
