package o22;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabParentFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiTabParentFragment f316086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderPoiTabParentFragment finderPoiTabParentFragment) {
        super(0);
        this.f316086d = finderPoiTabParentFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f316086d.getView();
        if (view != null) {
            return (FrameLayout) view.findViewById(R.id.ohb);
        }
        return null;
    }
}
