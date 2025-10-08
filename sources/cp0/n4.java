package cp0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f204936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(Context context) {
        super(0);
        this.f204936d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(js4.m.a(this.f204936d).getColor(R.color.ac8));
    }
}
