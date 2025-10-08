package se2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f355158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tr1 f355159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f355160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, tr1 tr1Var, int i16) {
        super(0);
        this.f355158d = zVar;
        this.f355159e = tr1Var;
        this.f355160f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f355158d.f355179s = false;
        StringBuilder sb6 = new StringBuilder("playLotteringAnim done, id:");
        sb6.append(this.f355159e.getString(0));
        sb6.append(",status:");
        sb6.append(this.f355160f);
        sb6.append(",callback:");
        di5.l lVar = this.f355158d.f355184x;
        sb6.append(lVar != null ? Integer.valueOf(lVar.hashCode()) : null);
        m2.j("FinderLiveLotteryCardPlugin", sb6.toString(), null);
        z zVar = this.f355158d;
        di5.l lVar2 = zVar.f355184x;
        if (lVar2 != null) {
            lVar2.invoke(zVar.f355185y);
        }
        View view = this.f355158d.f355181u;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$playLotteringAnim$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$playLotteringAnim$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
