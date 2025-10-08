package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import md2.n4;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(td2.b bVar) {
        super(0);
        this.f220735d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220735d;
        View viewFindViewById = bVar.findViewById(R.id.run);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new bu((ViewGroup) viewFindViewById, n4.f304134d, bVar);
    }
}
