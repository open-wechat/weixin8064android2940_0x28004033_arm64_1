package rv3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class k extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: x, reason: collision with root package name */
    public static final kotlinx.coroutines.q0 f350108x;

    /* renamed from: o, reason: collision with root package name */
    public final int f350109o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f350110p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f350111q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f350112r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f350113s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f350114t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f350115u;

    /* renamed from: v, reason: collision with root package name */
    public l f350116v;

    /* renamed from: w, reason: collision with root package name */
    public float f350117w;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        f350108x = new j(kotlinx.coroutines.p0.f293213d);
    }

    public k(String str, androidx.lifecycle.y yVar, View view, int i16, boolean z16) {
        super(str, yVar, view);
        this.f350109o = i16;
        this.f350110p = z16;
        this.f350111q = oh5.h.a(new e(view));
        this.f350114t = oh5.h.a(new d(this));
        this.f350115u = oh5.h.a(new c(this));
    }

    public static final /* synthetic */ TextView x(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMHighLightDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        TextView textViewY = kVar.y();
        SnsMethodCalculate.markEndTimeMs("access$getMHighLightDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        return textViewY;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015e  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.k.d(java.lang.Object, boolean):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        super.u((SnsInfo) obj);
        FrameLayout frameLayout = this.f350113s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
    }

    public final TextView y() {
        SnsMethodCalculate.markStartTimeMs("getMHighLightDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        TextView textView = (TextView) ((oh5.n) this.f350115u).getValue();
        SnsMethodCalculate.markEndTimeMs("getMHighLightDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        return textView;
    }

    public final TextView z() {
        SnsMethodCalculate.markStartTimeMs("getMHighLightTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        TextView textView = (TextView) ((oh5.n) this.f350114t).getValue();
        SnsMethodCalculate.markEndTimeMs("getMHighLightTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        return textView;
    }
}
