package hl2;

import ah0.v;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;
import jm2.g1;
import jm2.m1;
import ph5.c1;

/* loaded from: classes2.dex */
public final class a implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f263157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f263158b;

    public a(BaseFinderFeed baseFinderFeed, String str) {
        this.f263157a = baseFinderFeed;
        this.f263158b = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[3];
        g1 g1Var = m1.f281150g;
        m1 m1Var = m1.f281151h;
        BaseFinderFeed baseFinderFeed = this.f263157a;
        lVarArr[0] = new oh5.l("like_cnt", Integer.valueOf(m1Var.l(baseFinderFeed.getFeedObject().getFeedObject())));
        String str2 = this.f263158b;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[1] = new oh5.l("recom_uin", str2);
        lVarArr[2] = new oh5.l("feed_id", v.t(baseFinderFeed.getItemId()));
        return c1.k(lVarArr);
    }
}
