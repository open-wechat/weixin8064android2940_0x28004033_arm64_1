package qu3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.yd;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import pp2.i5;
import qu3.c;
import qu3.d;

/* loaded from: classes4.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f340249d;

    public b(d dVar) {
        this.f340249d = dVar;
    }

    /* JADX WARN: Type inference failed for: r10v8, types: [com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener, com.tencent.mm.sdk.event.IListener] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/helper/ActionBtnFollowFinderHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("ActionBtnFollowFinderHelper", "onBtnClick", null);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        final d dVar = this.f340249d;
        Context context = dVar.f340265a;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        Context context2 = dVar.f340265a;
        String string = context2.getString(R.string.f46545yv);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        r3 r3VarP = tw4.e1.P(context, string, context2.getString(R.string.bbj), true, true, null);
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        dVar.f340267c = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        int i16 = dVar.f340281q;
        if (i16 == 1000) {
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            uq3.x xVar = dVar.f340270f;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            com.tencent.mm.plugin.sns.model.t tVar = dVar.f340271g;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            adLandingPagesProxy.addAdFinderContract(xVar, i16, tVar);
        } else {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            uq3.x xVar2 = dVar.f340270f;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markStartTimeMs("doFollowFinder", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            m2.j("ActionBtnFollowFinderHelper", "doFollowFinder, userName=" + xVar2.f375046a, null);
            if (dVar.f340272h == null) {
                ?? r102 = new IListener<FollowUserEvent>(dVar) { // from class: com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener

                    /* renamed from: d, reason: collision with root package name */
                    public final WeakReference f153483d;

                    {
                        super(b0.f50648d);
                        this.f153483d = new WeakReference(dVar);
                        this.__eventId = 398763182;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        yd ydVar;
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener");
                        FollowUserEvent followUserEvent = (FollowUserEvent) iEvent;
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener");
                        d dVar2 = (d) this.f153483d.get();
                        if (dVar2 == null) {
                            m2.s("ActionBtnFollowFinderHelper", "FollowUserEventListener, helper==null", null);
                            dead();
                        } else if (followUserEvent == null || (ydVar = followUserEvent.f51691g) == null) {
                            m2.s("ActionBtnFollowFinderHelper", "FollowUserEventListener, event.data==null", null);
                        } else {
                            m2.j("ActionBtnFollowFinderHelper", "FollowUserEventListener, result=" + ydVar.f214637c + ", opType=" + ydVar.f214636b + ", opScene=" + ydVar.f214638d + ", finderUserName=" + ydVar.f214635a, null);
                            if (ydVar.f214636b == 1 && ydVar.f214638d == 102 && dVar2.b().equals(ydVar.f214635a)) {
                                x3.h(new c(this, followUserEvent, dVar2));
                            } else {
                                m2.s("ActionBtnFollowFinderHelper", "FollowUserEventListener, event from other", null);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener");
                        return true;
                    }
                };
                dVar.f340272h = r102;
                r102.alive();
            }
            try {
                ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).ma(xVar2.f375046a, 1, 0L, false, 102, 0);
            } catch (Throwable th6) {
                m2.e("ActionBtnFollowFinderHelper", "doFollowFinder exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("doFollowFinder", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/helper/ActionBtnFollowFinderHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$2");
    }
}
