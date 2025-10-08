package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityToggleAnimEndEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class yq extends UIComponent {

    /* renamed from: m */
    public static long f128410m;

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.feed.zk f128411d;

    /* renamed from: e */
    public com.tencent.mm.plugin.finder.feed.dj f128412e;

    /* renamed from: f */
    public int f128413f;

    /* renamed from: g */
    public int f128414g;

    /* renamed from: h */
    public int f128415h;

    /* renamed from: i */
    public final oh5.g f128416i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128411d = new com.tencent.mm.plugin.finder.feed.zk((MMActivity) activity);
        this.f128413f = com.tencent.mm.ui.qg.a(getContext()).f196354a;
        this.f128415h = 1;
        this.f128416i = oh5.h.a(uq.f128034d);
    }

    public final boolean B3() {
        return ((Boolean) ((oh5.n) this.f128416i).getValue()).booleanValue();
    }

    public final boolean C3(c75.s0 curHolder) throws JSONException {
        d05.z zVar;
        String string;
        kotlin.jvm.internal.o.g(curHolder, "curHolder");
        com.tencent.mm.plugin.finder.feed.zk zkVar = this.f128411d;
        zkVar.getClass();
        FinderObject finderObjectC = zkVar.f105447s.c(((sf2.j5) curHolder.f20435i).getItemId());
        if (finderObjectC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "showVideoEndHint no continue play item", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "showVideoEndHint " + finderObjectC.getId(), null);
        FinderItem finderItemA = FinderItem.Companion.a(finderObjectC, 0);
        sf2.r1 r1Var = new sf2.r1(finderItemA);
        com.tencent.mm.plugin.finder.feed.dj djVarG = zkVar.g();
        com.tencent.mm.plugin.finder.feed.vk vkVar = new com.tencent.mm.plugin.finder.feed.vk(zkVar, r1Var, finderItemA, curHolder);
        View viewN = curHolder.n(R.id.frs);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "bindVideoEndLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "bindVideoEndLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = curHolder.n(R.id.g99);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "bindVideoEndLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "bindVideoEndLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.finder.feed.dj.h(djVarG, djVarG.e(), curHolder, r1Var, vkVar, 0, true, 16, null);
        MMActivity activity = djVarG.f100708a;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar2 = d05.z.f207384a;
        View entHintLayout = ((di) zVar2.a(activity).a(di.class)).F3().getEntHintLayout();
        if (entHintLayout != null) {
            zVar = zVar2;
            com.tencent.mm.plugin.finder.feed.dj.h(djVarG, entHintLayout, curHolder, r1Var, vkVar, 0, false, 16, null);
        } else {
            zVar = zVar2;
        }
        fk2.p5 p5Var = fk2.p5.f230556a;
        MMActivity context = zkVar.f105435d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) zVar.a(context).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("first_feedid", ah0.v.t(zkVar.f105450v));
        jSONObject.put("feedid", ah0.v.t(((sf2.j5) curHolder.f20435i).getItemId()));
        fk2.p5.e(p5Var, al2VarJ3, "feed_replay", 0, jSONObject, false, 16, null);
        jz jzVar2 = (jz) zVar.a(context).a(jz.class);
        al2 al2VarJ32 = jzVar2 != null ? jzVar2.J3() : null;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("first_feedid", ah0.v.t(zkVar.f105450v));
        jSONObject2.put("feedid", ah0.v.t(((sf2.j5) curHolder.f20435i).getItemId()));
        jSONObject2.put("next_feedid", ah0.v.t(r1Var.getItemId()));
        bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
        if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
            string = "";
        }
        jSONObject2.put("recommend_reason", string);
        fk2.p5.e(p5Var, al2VarJ32, "next_feed_play", 0, jSONObject2, false, 16, null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b2d;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(getContext());
        int i16 = this.f128413f;
        int i17 = pgVarA.f196354a;
        if (i17 != i16) {
            this.f128413f = i17;
            this.f128411d.h("screenWidthChange");
        }
        int i18 = this.f128415h;
        int i19 = newConfig.orientation;
        if (i18 != i19) {
            this.f128415h = i19;
            if (i19 == 1) {
                ah0.v.T(0L, new vq(this));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0525  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r43) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.yq.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        final AppCompatActivity activity = getActivity();
        new IListener<ActivityToggleAnimEndEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderLongVideoShareUIC$onCreateAfter$1
            {
                this.__eventId = 2063121603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivityToggleAnimEndEvent event = (ActivityToggleAnimEndEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                yq yqVar = this.f125591d;
                if (yqVar.getActivity().hashCode() != event.f51313g.f212876a) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "ActivityToggleAnimEndEvent: notify adjust progress bar", null);
                ah0.v.V(new xq(yqVar));
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.feed.zk zkVar = this.f128411d;
        zkVar.e().unregister(zkVar.g().f100718k);
        ((com.tencent.mm.plugin.finder.convert.lm) ((oh5.n) zkVar.f105442n).getValue()).K1().removeCallbacksAndMessages(null);
        sf2.j5 j5Var = (sf2.j5) zkVar.f().f20435i;
        if (j5Var != null) {
            fk2.i0.f230361a.a(zkVar.f105435d, j5Var, 55);
        }
        ef2.k kVar = zkVar.B;
        if (kVar != null) {
            kVar.dismiss();
        }
        zkVar.B = null;
        zkVar.g().f100717j = true;
        ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) zkVar.f105441m).getValue()).onDetach();
        bf2.a aVar = zkVar.f105436e;
        if (aVar == null || !aVar.f15056m) {
            return;
        }
        aVar.f15056m = false;
        aVar.a(2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        com.tencent.mm.plugin.finder.feed.zk zkVar = this.f128411d;
        zkVar.f105439h.getClass();
        com.tencent.mm.sdk.platformtools.x3.l(zkVar.D);
        bf2.a aVar = zkVar.f105436e;
        if (aVar != null) {
            synchronized (aVar) {
                if (aVar.f15055l == null) {
                    return;
                }
                if (!aVar.f15057n) {
                    aVar.f15057n = true;
                    aVar.a(3);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.finder.feed.zk zkVar = this.f128411d;
        zkVar.getClass();
        ah0.v.T(0L, new com.tencent.mm.plugin.finder.feed.nk(zkVar));
        bf2.a aVar = zkVar.f105436e;
        if (aVar != null) {
            aVar.e();
        }
        com.tencent.mm.sdk.platformtools.x3.i(zkVar.D, 200L);
    }
}
