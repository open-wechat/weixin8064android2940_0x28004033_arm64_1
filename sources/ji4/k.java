package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f280287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View view) {
        super(0);
        this.f280287d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f280287d;
        return ph5.c0.i(view.findViewById(R.id.t96), view.findViewById(R.id.t97));
    }
}
