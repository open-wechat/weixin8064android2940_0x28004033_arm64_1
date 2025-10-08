package bk2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f16737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(ViewGroup viewGroup) {
        super(0);
        this.f16737d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveOnliveWidget) this.f16737d.findViewById(R.id.lyy);
    }
}
