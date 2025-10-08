package df2;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f210915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar) {
        super(0);
        this.f210915d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f210915d.findViewById(R.id.qka);
    }
}
