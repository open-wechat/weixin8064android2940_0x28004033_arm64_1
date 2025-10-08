package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Context context) {
        super(0);
        this.f358040d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(js4.m.a(this.f358040d).getColor(R.color.acr, null));
    }
}
