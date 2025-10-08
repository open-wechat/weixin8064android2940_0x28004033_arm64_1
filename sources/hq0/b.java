package hq0;

import android.content.Context;
import com.tencent.mm.R;
import js4.m;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f264333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(0);
        this.f264333d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(m.a(this.f264333d).getDimensionPixelSize(R.dimen.ah8));
    }
}
