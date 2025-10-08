package fq0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f232806d;

    /* renamed from: e */
    public final /* synthetic */ a0 f232807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, a0 a0Var) {
        super(0);
        this.f232806d = context;
        this.f232807e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LayoutInflater layoutInflaterB = ad.b(this.f232806d);
        a0 a0Var = this.f232807e;
        View viewInflate = layoutInflaterB.inflate(R.layout.dve, (ViewGroup) a0Var, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, a0Var.f232694s1));
        return viewInflate;
    }
}
