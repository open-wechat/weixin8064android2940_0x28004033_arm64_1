package qt2;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import com.tencent.mm.plugin.gallery.ui.SpeedyLinearLayoutManager;

/* loaded from: classes10.dex */
public class d6 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ SpeedyLinearLayoutManager f339786n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(SpeedyLinearLayoutManager speedyLinearLayoutManager, Context context) {
        super(context);
        this.f339786n = speedyLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return this.f339786n.a(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return this.f339786n.f130235v / displayMetrics.densityDpi;
    }
}
