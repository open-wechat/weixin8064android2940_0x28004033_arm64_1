package qo2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f338405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(0);
        this.f338405d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        return View.inflate(this.f338405d.getContext(), R.layout.e76, null);
    }
}
