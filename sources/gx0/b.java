package gx0;

import android.content.Context;
import android.widget.Toast;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f256758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(0);
        this.f256758d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Toast.makeText(this.f256758d, "Plyable Process Dead", 1).show();
        return f0.f319900a;
    }
}
