package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.jp1;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/GuideSquareLivingCardView;", "Lcom/tencent/mm/plugin/finder/live/view/EasySimpleLivingCardView;", "", "g", "Loh5/g;", "getContextId", "()Ljava/lang/String;", "contextId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GuideSquareLivingCardView extends EasySimpleLivingCardView {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g contextId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideSquareLivingCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.contextId = oh5.h.a(ic.f110031d);
    }

    private final String getContextId() {
        return (String) ((oh5.n) this.contextId).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void b(FinderItem item) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        xb2.p.f422195t.a(5);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        long refObjectId = item.getRefObjectId();
        jp1 liveInfo = item.getLiveInfo();
        yc2.t0 t0Var = new yc2.t0(refObjectId, liveInfo != null ? liveInfo.getLong(0) : -1L, item.getUserName(), -1L, item.getLiveInfo() != null ? r2.getInteger(1) : -1L, yc2.u1.f434591n, "313", 0L, 0L, null, null, 1, null, null, null, getContextId(), item.getFeedObject(), 30592, null);
        h0Var.getClass();
        h0Var.aa(t0Var, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void c(FinderItem item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String userName = item.getUserName();
        String strValueOf = String.valueOf(item.getRefObjectId());
        long refObjectId = item.getRefObjectId();
        jp1 liveInfo = item.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        yc2.u1 u1Var = yc2.u1.f434586f;
        jp1 liveInfo2 = item.getLiveInfo();
        int integer = liveInfo2 != null ? liveInfo2.getInteger(1) : -1;
        String nickname = item.getFeedObject().getNickname();
        if (nickname == null) {
            nickname = "";
        }
        ((f12.a1) qaVar).aa(new yc2.d0(null, userName, i16, strValueOf, refObjectId, j16, u1Var, "313", integer, nickname, yc2.c0.f433766f, false, false, 0, null, null, null, null, 1L, null, 0, 0L, 0, null, getContextId(), null, 50065408, null));
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void d(FinderItem item, String id6) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(id6, "id");
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f("313");
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        yc2.x3 x3Var = yc2.x3.f434688f;
        h4Var.getClass();
        h4Var.I = x3Var;
        super.d(item, getContextId());
    }
}
