package cp0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d f204729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f204729d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        d dVar = this.f204729d;
        return fFloatValue > 0.0f ? js4.m.a(dVar.getContext()).getDrawable(R.drawable.cn1, null) : js4.m.a(dVar.getContext()).getDrawable(R.drawable.cni, null);
    }
}
