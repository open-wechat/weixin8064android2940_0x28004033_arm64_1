package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class u3 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f103283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f103284b;

    public u3(b7 b7Var, sf2.y0 y0Var) {
        this.f103283a = b7Var;
        this.f103284b = y0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        if (kotlin.jvm.internal.o.b(str, "finderFeedCommentReportCompleted") && (obj instanceof JSONObject)) {
            JSONObject jSONObject = (JSONObject) obj;
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
            }
            int i17 = jSONObject.has("result") ? jSONObject.getInt("result") : 0;
            if (i17 == 1) {
                final b7 b7Var = this.f103283a;
                final Context context = b7Var.f100473d;
                final sf2.y0 y0Var = this.f103284b;
                new IListener<LiteAppLifeCycleEvent>(y0Var, context) { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$exposeComment$1$1$1

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ sf2.y0 f100282e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super((MMActivity) context);
                        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                        this.__eventId = 1907495603;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                        kotlin.jvm.internal.o.g(event, "event");
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "liteApp close", null);
                        dl.si siVar = event.f51815g;
                        if (siVar.f214096a != 3 || !kotlin.jvm.internal.o.b(siVar.f214098c, "wxalite949d20096e938e0a9b88fb5793431a26")) {
                            return false;
                        }
                        ah0.v.V(new t3(this.f100281d, this.f100282e));
                        dead();
                        return false;
                    }
                }.alive();
            }
        }
        return false;
    }
}
