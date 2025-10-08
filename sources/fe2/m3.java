package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.sa;

/* loaded from: classes3.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f228230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228231e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(View view, td2.c cVar) {
        super(0);
        this.f228230d = view;
        this.f228231e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f228230d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return new sa((ViewGroup) view, this.f228231e);
    }
}
