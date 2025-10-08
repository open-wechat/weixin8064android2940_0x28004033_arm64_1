package nf2;

import android.view.MotionEvent;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean[] f310867d;

    /* renamed from: e */
    public final /* synthetic */ s0 f310868e;

    /* renamed from: f */
    public final /* synthetic */ q f310869f;

    public l(boolean[] zArr, s0 s0Var, q qVar) {
        this.f310867d = zArr;
        this.f310868e = s0Var;
        this.f310869f = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshStarCount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f310867d;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.m7("ce_feed_fav", "<FeedFav>");
            rVar.r2("ce_feed_fav", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_feed_fav");
        }
        StringBuilder sb6 = new StringBuilder("onClickStar: ");
        s0 s0Var = this.f310868e;
        sb6.append(s0Var.getAdapterPosition());
        m2.j("MemberCommonConvert.kt", sb6.toString(), null);
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        jm2.o oVar = jm2.o.f281160e;
        boolean z16 = !jm2.o.f281160e.c(baseFinderFeed.getFeedObject().getFeedObject());
        com.tencent.mm.plugin.finder.member.question.c cVar = this.f310869f.f310876e;
        if (cVar != null) {
            cVar.g3(baseFinderFeed.getFeedObject(), z16, s0Var, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshStarCount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
