package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.td2;

/* loaded from: classes2.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f98168d;

    /* renamed from: e */
    public final /* synthetic */ Context f98169e;

    /* renamed from: f */
    public final /* synthetic */ td2 f98170f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(BaseFinderFeed baseFinderFeed, Context context, td2 td2Var) {
        super(1);
        this.f98168d = baseFinderFeed;
        this.f98169e = context;
        this.f98170f = td2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String txt = (String) obj;
        kotlin.jvm.internal.o.g(txt, "txt");
        n4 n4Var = w5.f99145h;
        if (!n4Var.k()) {
            BaseFinderFeed baseFinderFeed = this.f98168d;
            if (!baseFinderFeed.getIsPreview()) {
                td2 eventDesc = this.f98170f;
                kotlin.jvm.internal.o.f(eventDesc, "$eventDesc");
                if (!n4Var.k() && !baseFinderFeed.getIsPreview()) {
                    Intent intent = new Intent();
                    fz fzVar = jz.f126821y1;
                    Context context = this.f98169e;
                    fzVar.c(context, intent);
                    intent.putExtra("key_activity_id", eventDesc.getLong(0));
                    intent.putExtra("key_activity_name", eventDesc.getString(1));
                    intent.putExtra("key_nick_name", eventDesc.getString(2));
                    intent.putExtra("key_feed_ref_id", baseFinderFeed.getFeedObject().getFeedObject().getId());
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "eventTopicId :" + eventDesc.getLong(0) + " eventName:" + eventDesc.getString(1) + " refId: " + baseFinderFeed.getFeedObject().getFeedObject().getId(), null);
                    intent.putExtra("key_feed_report_id", baseFinderFeed.getFeedObject().getFeedObject().getId());
                    intent.putExtra("key_activity_profile_src_type", "1");
                    intent.putExtra("key_entrance_type", 7);
                    w12.g.f388338a.a(context, intent, nt0.kc.c(), 2);
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) mVarC).fa((MMActivity) context, intent, false);
                    fk2.o4.f230526a.a(context, 1, ah0.v.t(eventDesc.getLong(0)), ah0.v.t(baseFinderFeed.getItemId()));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
