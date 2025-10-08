package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Context context) {
        super(0);
        this.f358039d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(js4.m.a(this.f358039d).getColor(R.color.acq, null));
    }
}
