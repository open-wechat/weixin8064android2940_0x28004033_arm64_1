package com.tencent.mm.plugin.sns.ui.improve.component.unread;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import c75.s0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.StoryAvatarDotsView;
import d05.z;
import ez3.b;
import ez3.c;
import ez3.d;
import ez3.e;
import ez3.f;
import ez3.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mt3.u1;
import nz3.p;
import oh5.g;
import oh5.h;
import ph5.n0;
import pz3.a;
import s65.a1;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B%\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u0017\u0010\u001bR\u001d\u0010\b\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\r\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/component/unread/ImproveUnreadTierView;", "Landroid/widget/LinearLayout;", "Ljava/util/Observer;", "Landroid/view/ViewGroup;", "d", "Loh5/g;", "getUnreadTipView", "()Landroid/view/ViewGroup;", "unreadTipView", "Lcom/tencent/mm/ui/widget/StoryAvatarDotsView;", "e", "getUnreadAvatarView", "()Lcom/tencent/mm/ui/widget/StoryAvatarDotsView;", "unreadAvatarView", "", "h", "getLazyInflate", "()Z", "lazyInflate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveUnreadTierView extends LinearLayout implements Observer {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f159102i = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g unreadTipView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g unreadAvatarView;

    /* renamed from: f, reason: collision with root package name */
    public a f159105f;

    /* renamed from: g, reason: collision with root package name */
    public s0 f159106g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g lazyInflate;

    public ImproveUnreadTierView(Context context) {
        super(context);
        this.unreadTipView = h.a(new f(this));
        this.unreadAvatarView = h.a(new e(this));
        a1.h(this, new ez3.a(this));
        this.lazyInflate = h.a(new b(this));
    }

    private final boolean getLazyInflate() {
        SnsMethodCalculate.markStartTimeMs("getLazyInflate", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        boolean zBooleanValue = ((Boolean) this.lazyInflate.getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getLazyInflate", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        return zBooleanValue;
    }

    private final StoryAvatarDotsView getUnreadAvatarView() {
        SnsMethodCalculate.markStartTimeMs("getUnreadAvatarView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        StoryAvatarDotsView storyAvatarDotsView = (StoryAvatarDotsView) this.unreadAvatarView.getValue();
        SnsMethodCalculate.markEndTimeMs("getUnreadAvatarView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        return storyAvatarDotsView;
    }

    private final ViewGroup getUnreadTipView() {
        SnsMethodCalculate.markStartTimeMs("getUnreadTipView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        ViewGroup viewGroup = (ViewGroup) this.unreadTipView.getValue();
        SnsMethodCalculate.markEndTimeMs("getUnreadTipView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        return viewGroup;
    }

    public final void a(v vVar, p pVar) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("showUnreadTierView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(ImproveDataUIC.class);
        o.f(c1VarA, "get(...)");
        ImproveDataUIC improveDataUIC = (ImproveDataUIC) c1VarA;
        ArrayList arrayList = improveDataUIC.F3().f143239o;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((a) next).k().f1(), n0.V(vVar.a()))) {
                    break;
                }
            }
        }
        a aVar = (a) next;
        int iIndexOf = arrayList.indexOf(aVar);
        int iIndexOf2 = arrayList.indexOf(this.f159105f);
        if (aVar == null) {
            SnsMethodCalculate.markStartTimeMs("checkUnreadDataPrepared", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            boolean z16 = !improveDataUIC.f158991e.b().isEmpty();
            SnsMethodCalculate.markEndTimeMs("checkUnreadDataPrepared", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            if (!z16) {
                m2.e("MicroMsg.ImproveUnreadTierView", "jump data not prepare, curIndex:" + iIndexOf2 + " targetIndex:" + iIndexOf, null);
                SnsMethodCalculate.markEndTimeMs("showUnreadTierView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("targetUserNames size:");
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getUserNames", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        SnsMethodCalculate.markEndTimeMs("getUserNames", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        sb6.append(vVar.f224730c.size());
        sb6.append(" inflate:");
        sb6.append(getLazyInflate());
        m2.j("MicroMsg.ImproveUnreadTierView", sb6.toString(), null);
        s0 s0Var = this.f159106g;
        u1.a(203, (s0Var != null ? s0Var.getAdapterPosition() : 0) - 1);
        ViewGroup unreadTipView = getUnreadTipView();
        if (unreadTipView == null) {
            SnsMethodCalculate.markEndTimeMs("showUnreadTierView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
            return;
        }
        StoryAvatarDotsView unreadAvatarView = getUnreadAvatarView();
        SnsMethodCalculate.markStartTimeMs("getUserNames", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        SnsMethodCalculate.markEndTimeMs("getUserNames", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        SnsMethodCalculate.markStartTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        if (unreadAvatarView == null) {
            SnsMethodCalculate.markEndTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        } else {
            unreadAvatarView.setVisibility(0);
            unreadAvatarView.setIconSize(is4.a.b(getContext(), 20));
            unreadAvatarView.setIconGap(is4.a.b(getContext(), 24));
            ArrayList arrayList2 = vVar.f224730c;
            if (arrayList2.size() > 0) {
                unreadAvatarView.setVisibility(0);
                unreadAvatarView.setIconLayerCount(Math.min(arrayList2.size(), 3));
                int childCount = unreadAvatarView.getChildCount();
                int i16 = 0;
                while (i16 < childCount) {
                    ((w) ((rt.z) bv4.n0.c(rt.z.class))).ma(unreadAvatarView.a(i16), (String) arrayList2.get(i16), 0.1f);
                    unreadAvatarView.a(i16).setPadding(is4.a.b(getContext(), 1), is4.a.b(getContext(), 1), is4.a.b(getContext(), 1), is4.a.b(getContext(), 1));
                    i16++;
                    childCount = childCount;
                    arrayList2 = arrayList2;
                }
            } else {
                unreadAvatarView.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        }
        unreadTipView.invalidate();
        unreadTipView.post(new c(unreadTipView));
        unreadTipView.setTag(pVar.f1());
        unreadTipView.setOnClickListener(new d(this, iIndexOf, iIndexOf2, pVar, improveDataUIC));
        setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("showUnreadTierView", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("updateVisible", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        a aVar = this.f159105f;
        p pVarK = aVar != null ? aVar.k() : null;
        ez3.g gVar = ImproveUnreadUIC.f159108s;
        if (gVar.a()) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(ImproveMainUIC.class);
            o.f(c1VarA, "get(...)");
            ImproveMainUIC improveMainUIC = (ImproveMainUIC) c1VarA;
            s0 s0Var = this.f159106g;
            boolean z16 = false;
            if (s0Var != null && s0Var.getPosition() == 4) {
                z16 = true;
            }
            if (z16 && !improveMainUIC.O3()) {
                v vVarB = gVar.b();
                o.d(pVarK);
                a(vVarB, pVarK);
                SnsMethodCalculate.markEndTimeMs("updateVisible", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
                return;
            }
        }
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA2 = zVar2.a((AppCompatActivity) context2).a(ImproveUnreadUIC.class);
        o.f(c1VarA2, "get(...)");
        v vVarF3 = ((ImproveUnreadUIC) c1VarA2).F3();
        if (pVarK == null || vVarF3 == null || !o.b(vVarF3.b(), pVarK.f1())) {
            setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("updateVisible", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        } else {
            a(vVarF3, pVarK);
            SnsMethodCalculate.markEndTimeMs("updateVisible", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        b();
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
    }

    public ImproveUnreadTierView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.unreadTipView = h.a(new f(this));
        this.unreadAvatarView = h.a(new e(this));
        a1.h(this, new ez3.a(this));
        this.lazyInflate = h.a(new b(this));
    }

    public ImproveUnreadTierView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.unreadTipView = h.a(new f(this));
        this.unreadAvatarView = h.a(new e(this));
        a1.h(this, new ez3.a(this));
        this.lazyInflate = h.a(new b(this));
    }
}
