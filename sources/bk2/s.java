package bk2;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f16776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ViewGroup viewGroup) {
        super(0);
        this.f16776d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f16776d.findViewById(R.id.ice);
    }
}
