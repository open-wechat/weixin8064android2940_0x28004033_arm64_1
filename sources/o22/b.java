package o22;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabParentFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiTabParentFragment f316085d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderPoiTabParentFragment finderPoiTabParentFragment) {
        super(0);
        this.f316085d = finderPoiTabParentFragment;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentActivity activity = this.f316085d.getActivity();
        if (activity != null) {
            return (FrameLayout) activity.findViewById(R.id.ohb);
        }
        return null;
    }
}
