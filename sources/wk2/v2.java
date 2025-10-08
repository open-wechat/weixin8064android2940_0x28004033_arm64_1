package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes3.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(View view) {
        super(0);
        this.f393124d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveOnliveWidget) this.f393124d.findViewById(R.id.lcc);
    }
}
