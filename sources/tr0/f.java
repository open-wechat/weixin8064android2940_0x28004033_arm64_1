package tr0;

import android.content.Context;
import com.tencent.mm.R;
import js4.m;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f366718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(0);
        this.f366718d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(m.a(this.f366718d).getColor(R.color.f36237ad3, null));
    }
}
