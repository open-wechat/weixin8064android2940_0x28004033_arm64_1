package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderColumnUpdatePostionEvent;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.ui.FinderFeedListUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.af2;
import wq4.al2;
import wq4.at0;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003B\u001b\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u00a2\u0006\u0004\b7\u00108J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\"\u0010.\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\"\u00102\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderColumnFrameLayout;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/view/u;", "Lcom/tencent/mm/plugin/finder/view/y3;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnItemClickListener", "Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "g", "Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "getRecyclerView", "()Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "setRecyclerView", "(Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;)V", "recyclerView", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "h", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "getLoadingView", "()Lcom/tencent/mm/ui/widget/MMProcessBar;", "setLoadingView", "(Lcom/tencent/mm/ui/widget/MMProcessBar;)V", "loadingView", "Lym2/b;", "i", "Lym2/b;", "getColumnFeedSelectorAdapter", "()Lym2/b;", "setColumnFeedSelectorAdapter", "(Lym2/b;)V", "columnFeedSelectorAdapter", "", "r", "I", "getCurrentStats", "()I", "setCurrentStats", "(I)V", "currentStats", "s", "getLastState", "setLastState", "lastState", "t", "getDraggingDistance", "setDraggingDistance", "draggingDistance", "u", "getLastSnappedPosition", "setLastSnappedPosition", "lastSnappedPosition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderColumnFrameLayout extends FrameLayout implements u {

    /* renamed from: d, reason: collision with root package name */
    public xm2.k9 f123124d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.v1 f123125e;

    /* renamed from: f, reason: collision with root package name */
    public af2 f123126f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public FinderRecyclerView recyclerView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public MMProcessBar loadingView;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public ym2.b columnFeedSelectorAdapter;

    /* renamed from: m, reason: collision with root package name */
    public to2.s f123130m;

    /* renamed from: n, reason: collision with root package name */
    public int f123131n;

    /* renamed from: o, reason: collision with root package name */
    public int f123132o;

    /* renamed from: p, reason: collision with root package name */
    public final int f123133p;

    /* renamed from: q, reason: collision with root package name */
    public final int f123134q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public int currentStats;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public int lastState;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int draggingDistance;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public int lastSnappedPosition;

    /* renamed from: v, reason: collision with root package name */
    public final FinderColumnFrameLayout$finderColumnUpdatePostionEvent$1 f123139v;

    /* renamed from: w, reason: collision with root package name */
    public final FinderColumnFrameLayout$feedChangeListener$1 f123140w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout$finderColumnUpdatePostionEvent$1] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout$feedChangeListener$1] */
    public FinderColumnFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123125e = new androidx.recyclerview.widget.v1();
        this.columnFeedSelectorAdapter = new ym2.b();
        this.f123131n = -1;
        this.f123133p = ah0.v.R(20);
        this.f123134q = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics().widthPixels;
        this.lastSnappedPosition = -1;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f123139v = new IListener<FinderColumnUpdatePostionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout$finderColumnUpdatePostionEvent$1
            {
                this.__eventId = -1000932889;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                to2.s sVar;
                androidx.lifecycle.j0 j0Var;
                DataBuffer dataBuffer;
                FinderColumnUpdatePostionEvent event = (FinderColumnUpdatePostionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ua uaVar = event.f51610g;
                int i16 = uaVar.f214229a;
                if (i16 != -1) {
                    FinderColumnFrameLayout finderColumnFrameLayout = this.f123142d;
                    if (i16 != finderColumnFrameLayout.getLastSnappedPosition() && (sVar = finderColumnFrameLayout.f123130m) != null && (j0Var = sVar.f366370s) != null && (dataBuffer = (DataBuffer) j0Var.getValue()) != null) {
                        Iterator<T> it = dataBuffer.iterator();
                        int i17 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i17 = -1;
                                break;
                            }
                            sf2.j5 j5Var = (sf2.j5) it.next();
                            BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                            if (baseFinderFeed != null && baseFinderFeed.getItemId() == uaVar.f214230b) {
                                break;
                            }
                            i17++;
                        }
                        if (i17 != -1) {
                            finderColumnFrameLayout.setLastSnappedPosition(uaVar.f214229a);
                            to2.s sVar2 = finderColumnFrameLayout.f123130m;
                            if (sVar2 != null) {
                                sVar2.A3(finderColumnFrameLayout.getLastSnappedPosition());
                            }
                            finderColumnFrameLayout.b(i17, dataBuffer.size());
                        }
                    }
                }
                return false;
            }
        };
        this.f123140w = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new h4(event, this.f123141d));
                return true;
            }
        };
    }

    public static final void a(FinderColumnFrameLayout finderColumnFrameLayout, int i16, View view) throws JSONException {
        Object obj;
        String string;
        at0 at0Var;
        at0 at0Var2;
        androidx.lifecycle.j0 j0Var;
        to2.s sVar = finderColumnFrameLayout.f123130m;
        DataBuffer dataBuffer = (sVar == null || (j0Var = sVar.f366370s) == null) ? null : (DataBuffer) j0Var.getValue();
        kotlin.jvm.internal.o.e(dataBuffer, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer<com.tencent.mm.plugin.finder.model.RVFeed>");
        Object obj2 = dataBuffer.get(i16);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj2;
        Context context = finderColumnFrameLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarK3 = jzVar != null ? jzVar.K3(finderColumnFrameLayout.f123132o) : new al2();
        com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "onClick " + i16 + " id:" + baseFinderFeed.getFeedObject().getId() + ", pos:" + i16, null);
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) view.findViewById(R.id.e_k);
        if (finderVideoLayout != null) {
            finderVideoLayout.Y(baseFinderFeed.getItemId(), false, 3);
        }
        af2 af2Var = finderColumnFrameLayout.f123126f;
        int integer = (af2Var == null || (at0Var2 = (at0) af2Var.getCustom(11)) == null) ? 0 : at0Var2.getInteger(0);
        to2.s sVar2 = finderColumnFrameLayout.f123130m;
        if (sVar2 != null) {
            String strB3 = sVar2.B3();
            if (baseFinderFeed.getFeedObject().isLive()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("feed_columnid", Integer.valueOf(integer));
                pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
                yc2.u1 u1Var = yc2.u1.f434591n;
                String strValueOf = String.valueOf(al2VarK3.getInteger(5));
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                ((yc2.h0) qaVar).hb(baseFinderFeed, i16, u1Var, strValueOf, string2, baseFinderFeed.c0());
                com.tencent.mm.plugin.finder.assist.j0 j0Var2 = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context2 = finderColumnFrameLayout.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                j0Var2.getClass();
                int i17 = dz0.ta.f217403a;
                boolean zQ9 = ((f82.j0) bv4.n0.c(f82.j0.class)).q9();
                com.tencent.mm.sdk.platformtools.m2.j("ILiveEnterAnimStrategy", "createLiveEnterAnimImpl isSupport=" + zQ9, null);
                dz0.ta l7Var = zQ9 ? new dz0.l7() : dz0.i7.f217222b;
                AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                up2.a aVar = up2.a.f374655f;
                com.tencent.mm.plugin.finder.assist.c cVar = new com.tencent.mm.plugin.finder.assist.c(j0Var2, context2, baseFinderFeed, dataBuffer, al2VarK3, strB3, jSONObject);
                obj = "feed_columnid";
                l7Var.b(view, appCompatActivity, baseFinderFeed, aVar, cVar);
            } else {
                obj = "feed_columnid";
                com.tencent.mm.plugin.finder.assist.j0 j0Var3 = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context3 = finderColumnFrameLayout.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                af2 af2Var2 = finderColumnFrameLayout.f123126f;
                String string3 = af2Var2 != null ? af2Var2.getString(0) : null;
                j0Var3.getClass();
                Intent intent = new Intent();
                String str = string3;
                new com.tencent.mm.plugin.finder.feed.model.z9().b(new com.tencent.mm.plugin.finder.feed.model.s9(dataBuffer, null, i16, null, null, 16, null), intent);
                Intent intent2 = !(context3 instanceof Activity) ? intent : null;
                if (intent2 != null) {
                    intent2.addFlags(268435456);
                }
                intent.setClass(context3, FinderFeedListUI.class);
                intent.putExtra("KEY_FINDER_FEEDLIST_TITLE", str);
                intent.putExtra("KEY_FINDER_FEEDLIST_VM_KEY", strB3);
                intent.putExtra("KEY_FINDER_FEEDLIST_COLUMN_ID", integer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedListUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;Ljava/lang/String;ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context3.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context3, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedListUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;Ljava/lang/String;ILjava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else {
            obj = "feed_columnid";
        }
        qh5.m mVar = new qh5.m();
        af2 af2Var3 = finderColumnFrameLayout.f123126f;
        if (af2Var3 == null || (string = af2Var3.getString(0)) == null) {
            string = "";
        }
        mVar.put("feed_column_name", string);
        af2 af2Var4 = finderColumnFrameLayout.f123126f;
        mVar.put(obj, Integer.valueOf((af2Var4 == null || (at0Var = (at0) af2Var4.getCustom(11)) == null) ? 0 : at0Var.getInteger(0)));
        mVar.put("column_exp_index", Integer.valueOf(finderColumnFrameLayout.f123131n + 1));
        mVar.put("column_card_index", Integer.valueOf(i16 + 1));
        mVar.put("session_buffer", baseFinderFeed.c0());
        mVar.put("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        j42.o0.d(view, "column_card", "view_clk", true, ph5.b1.b(mVar), null, 16, null);
    }

    public final void b(int i16, int i17) {
        getRecyclerView().post(new l4(this, i16, i17));
    }

    @Override // com.tencent.mm.plugin.finder.view.u
    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return this.lastSnappedPosition != 0 || i16 >= 0;
    }

    public final ym2.b getColumnFeedSelectorAdapter() {
        return this.columnFeedSelectorAdapter;
    }

    public final int getCurrentStats() {
        return this.currentStats;
    }

    public final int getDraggingDistance() {
        return this.draggingDistance;
    }

    public final int getLastSnappedPosition() {
        return this.lastSnappedPosition;
    }

    public final int getLastState() {
        return this.lastState;
    }

    public final MMProcessBar getLoadingView() {
        MMProcessBar mMProcessBar = this.loadingView;
        if (mMProcessBar != null) {
            return mMProcessBar;
        }
        kotlin.jvm.internal.o.o("loadingView");
        throw null;
    }

    public final FinderRecyclerView getRecyclerView() {
        FinderRecyclerView finderRecyclerView = this.recyclerView;
        if (finderRecyclerView != null) {
            return finderRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        alive();
        alive();
        com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "onAttachedToWindow position:" + this.f123131n, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "onDetachedFromWindow position:" + this.f123131n, null);
        super.onDetachedFromWindow();
        dead();
        dead();
    }

    public final void setColumnFeedSelectorAdapter(ym2.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        this.columnFeedSelectorAdapter = bVar;
    }

    public final void setCurrentStats(int i16) {
        this.currentStats = i16;
    }

    public final void setDraggingDistance(int i16) {
        this.draggingDistance = i16;
    }

    public final void setLastSnappedPosition(int i16) {
        this.lastSnappedPosition = i16;
    }

    public final void setLastState(int i16) {
        this.lastState = i16;
    }

    public final void setLoadingView(MMProcessBar mMProcessBar) {
        kotlin.jvm.internal.o.g(mMProcessBar, "<set-?>");
        this.loadingView = mMProcessBar;
    }

    public final void setOnItemClickListener(y3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }

    public final void setRecyclerView(FinderRecyclerView finderRecyclerView) {
        kotlin.jvm.internal.o.g(finderRecyclerView, "<set-?>");
        this.recyclerView = finderRecyclerView;
    }
}
