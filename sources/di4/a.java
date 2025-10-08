package di4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f211740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view) {
        super(0);
        this.f211740d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f211740d;
        return ph5.c0.i(view.findViewById(R.id.t9a), view.findViewById(R.id.t9b));
    }
}
