package d42;

import ah0.v;
import android.content.res.Resources;
import ap.m0;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import com.tencent.mm.plugin.finder.drama.detail.s;
import com.tencent.mm.plugin.finder.drama.detail.t;
import com.tencent.mm.plugin.finder.drama.detail.x;
import com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionFeedLoader;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import dl.nc;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.al2;
import wq4.is2;
import wq4.yq0;

/* loaded from: classes2.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f208079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaPromotionFeedLoader f208080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f208081f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader, g gVar) {
        super(1);
        this.f208079d = j16;
        this.f208080e = finderNativeDramaPromotionFeedLoader;
        this.f208081f = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        is2 it = (is2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Map map = x.f99508a;
        t tVar = (t) ((LinkedHashMap) x.f99508a).get(Long.valueOf(this.f208079d));
        if (tVar != null) {
            tVar.f99502b = null;
        }
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = this.f208080e;
        finderNativeDramaPromotionFeedLoader.f99512f = true;
        g gVar = this.f208081f;
        gVar.getClass();
        m2.j(gVar.f101243r, "unlockSuccess ".concat(v.t(finderNativeDramaPromotionFeedLoader.f99511e)), null);
        long j16 = finderNativeDramaPromotionFeedLoader.f99511e;
        FinderNativeDramaUnlockEvent finderNativeDramaUnlockEvent = new FinderNativeDramaUnlockEvent();
        nc ncVar = finderNativeDramaUnlockEvent.f51654g;
        ncVar.f213659a = j16;
        ncVar.f213660b = gVar.f208086t;
        finderNativeDramaUnlockEvent.e();
        LinkedList linkedList = new LinkedList();
        yq0 yq0Var = new yq0();
        yq0Var.set(0, Long.valueOf(j16));
        linkedList.add(yq0Var);
        MMActivity activity = gVar.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
        bv4.m mVarC = n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        m0.b((ap.i) mVarC, linkedList, al2VarJ3, 6, gVar.f208090x, new b(j16, gVar), new c(gVar));
        r0 r0Var = gVar.f101373g;
        l lVar = r0Var instanceof l ? (l) r0Var : null;
        if (lVar != null) {
            int i16 = finderNativeDramaPromotionFeedLoader.f99513g;
            if (s.f99493n == 0) {
                s.f99493n = i16;
            }
            s0 s0VarW = lVar.w();
            FinderCountDownTextView finderCountDownTextView = s0VarW != null ? (FinderCountDownTextView) s0VarW.n(R.id.f42781tq2) : null;
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setFinishWordingResId(R.string.npl);
            }
        }
        return f0.f319900a;
    }
}
