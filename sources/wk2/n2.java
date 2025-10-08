package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveProductRecordView;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(View view) {
        super(0);
        this.f392995d = view;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveProductRecordView finderLiveProductRecordView = (FinderLiveProductRecordView) this.f392995d.findViewById(R.id.l7m);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(finderLiveProductRecordView);
        h12.f.n(fVar, finderLiveProductRecordView, true, false, false, 6, null);
        return finderLiveProductRecordView;
    }
}
