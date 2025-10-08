package cn2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f25460d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t tVar) {
        super(0);
        this.f25460d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f25460d;
        return LayoutInflater.from(tVar.f25480e.getContext()).inflate(R.layout.b7x, (ViewGroup) tVar.f25486n, false);
    }
}
