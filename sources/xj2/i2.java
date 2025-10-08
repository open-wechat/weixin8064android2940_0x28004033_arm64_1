package xj2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(int i16) {
        super(0);
        this.f424148d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        u7.makeText(context, context.getString(this.f424148d), 0).show();
        return oh5.f0.f319900a;
    }
}
