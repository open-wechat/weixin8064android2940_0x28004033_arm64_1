package pc2;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class j extends r {

    /* renamed from: e, reason: collision with root package name */
    public static ValueAnimator f326533e;

    @Override // c75.r
    public int e() {
        return R.layout.axn;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x047b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r35, c75.c r36, int r37, int r38, boolean r39, java.util.List r40) {
        /*
            Method dump skipped, instructions count: 1578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pc2.j.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        m2.j("PromoteBannerNormalConvert", "onCreate, type: " + i16, null);
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        ValueAnimator valueAnimator = f326533e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
        View viewFindViewById = holder.itemView.findViewById(R.id.fi6);
        o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.view.MMPAGView");
        ((MMPAGView) viewFindViewById).n();
        View viewFindViewById2 = holder.itemView.findViewById(R.id.fig);
        o.e(viewFindViewById2, "null cannot be cast to non-null type com.tencent.mm.view.MMPAGView");
        ((MMPAGView) viewFindViewById2).n();
    }

    public final void n(TextView tv5, boolean z16) {
        o.g(tv5, "tv");
        if (z16) {
            tv5.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            tv5.setMarqueeRepeatLimit(Integer.MAX_VALUE);
            tv5.setSelected(true);
        } else {
            tv5.setEllipsize(null);
            tv5.setMarqueeRepeatLimit(0);
            tv5.setSelected(false);
        }
    }
}
