package tr0;

import android.content.Context;
import com.tencent.mm.R;
import js4.m;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f366717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(0);
        this.f366717d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(m.a(this.f366717d).getDimensionPixelSize(R.dimen.ain));
    }
}
