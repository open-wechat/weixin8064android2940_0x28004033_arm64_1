package j72;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import y62.wk;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f278140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f278141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f278142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, View view, View view2) {
        super(0);
        this.f278140d = fVar;
        this.f278141e = view;
        this.f278142f = view2;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        f fVar = this.f278140d;
        String str = fVar.f278167f;
        StringBuilder sb6 = new StringBuilder("on vote_desc back on beforePageAnimEnd!winnerContainner:");
        wk wkVar = fVar.f278166e;
        q qVar = wkVar.f432078o;
        sb6.append((qVar == null || (viewGroup2 = qVar.f278309h) == null) ? null : Integer.valueOf(viewGroup2.getVisibility()));
        sb6.append(",participantContainner:");
        a aVar = wkVar.f432079p;
        sb6.append((aVar == null || (viewGroup = aVar.f278091g) == null) ? null : Integer.valueOf(viewGroup.getVisibility()));
        sb6.append(",voteDescContainer:");
        f fVar2 = wkVar.f432080q;
        sb6.append((fVar2 == null || (view = fVar2.f278169h) == null) ? null : Integer.valueOf(view.getVisibility()));
        m2.j(str, sb6.toString(), null);
        View view2 = this.f278141e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage$onClick$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage$onClick$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f278141e.setTranslationX(0.0f);
        this.f278142f.setTranslationX(0.0f);
        return oh5.f0.f319900a;
    }
}
