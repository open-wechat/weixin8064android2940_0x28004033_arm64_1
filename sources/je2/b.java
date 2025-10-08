package je2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.finder.live.widget.manager.FinderLiveMsgLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import zd2.a5;

/* loaded from: classes10.dex */
public final class b extends l1 {

    /* renamed from: n */
    public final /* synthetic */ FinderLiveMsgLinearLayoutManager f279575n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderLiveMsgLinearLayoutManager finderLiveMsgLinearLayoutManager, Context context) {
        super(context);
        this.f279575n = finderLiveMsgLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.l1
    public int i(View view, int i16) {
        int i17 = super.i(view, i16);
        m2.j(this.f279575n.f112495v, "[calculateDyToMakeVisible] dy = " + i17, null);
        return i17;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        o.g(displayMetrics, "displayMetrics");
        int i16 = a5.f443570o;
        return a5.f443570o / displayMetrics.densityDpi;
    }
}
