package pa4;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f326217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        super(0);
        this.f326217d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f326217d;
        Toast.makeText(context, context.getString(R.string.k3w), 0).show();
        return oh5.f0.f319900a;
    }
}
