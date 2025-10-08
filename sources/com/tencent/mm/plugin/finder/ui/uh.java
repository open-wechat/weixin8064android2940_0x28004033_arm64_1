package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class uh extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f122165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh(FinderShareFeedRelUI finderShareFeedRelUI, zk zkVar) {
        super(2);
        this.f122164d = finderShareFeedRelUI;
        this.f122165e = zkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int i16;
        FinderObject feedObject = (FinderObject) obj;
        BaseFinderFeed feed = (BaseFinderFeed) obj2;
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(feed, "feed");
        pp2.m4 m4Var = FinderShareFeedRelUI.f121121a2;
        feed.s1(7);
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122164d;
        finderShareFeedRelUI.E7(false);
        finderShareFeedRelUI.F7(false);
        finderShareFeedRelUI.G1 = feedObject.getContact();
        finderShareFeedRelUI.H1 = feedObject;
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoaderU7 = finderShareFeedRelUI.u7();
        FinderContact contact = feedObject.getContact();
        String username = contact != null ? contact.getUsername() : null;
        if (username == null) {
            username = "";
        }
        finderFeedShareRelativeListLoaderU7.K = username;
        boolean z16 = finderShareFeedRelUI.C1;
        zk zkVar = this.f122165e;
        if (z16 || zkVar.f101370d.getIntent().hasExtra("key_extra_info")) {
            zkVar.f103126x = feedObject.getId();
            finderShareFeedRelUI.U = feedObject.getId();
            finderShareFeedRelUI.u7().f101566d = feedObject.getId();
            MMActivity context = zkVar.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            jz jzVar = (jz) zVar.a(context).a(jz.class);
            if (jzVar != null) {
                long j16 = finderShareFeedRelUI.U;
                FinderContact contact2 = feedObject.getContact();
                jzVar.f4(j16, contact2 != null ? contact2.getUsername() : null);
            }
            FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoaderU72 = finderShareFeedRelUI.u7();
            jz jzVar2 = (jz) zVar.a(context).a(jz.class);
            finderFeedShareRelativeListLoaderU72.setContextObj(jzVar2 != null ? jzVar2.J3() : null);
            com.tencent.mm.plugin.finder.feed.s9 s9Var = finderShareFeedRelUI.J1;
            if (s9Var != null) {
                s9Var.f103130k = finderShareFeedRelUI.G1;
            }
        }
        ux1.o.f376758a.f(zkVar.f101370d.getIntent().getStringExtra("key_extra_info"), finderShareFeedRelUI.u7().K);
        finderShareFeedRelUI.D7(feedObject.getContact());
        oh5.g gVar = finderShareFeedRelUI.F;
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) ((oh5.n) gVar).getValue())) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = (String) ((oh5.n) gVar).getValue();
            ((w90.e) xVar).getClass();
            finderShareFeedRelUI.setMMTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var = zkVar.f101373g;
        RecyclerView recyclerView = r0Var != null ? r0Var.getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        if (zkVar.G == 0 || finderShareFeedRelUI.K1) {
            i16 = 1;
        } else {
            boolean z17 = finderShareFeedRelUI.C1;
            MMActivity context3 = zkVar.f101370d;
            if (z17) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long j17 = zkVar.f103126x;
                int i17 = zkVar.G;
                String str2 = finderShareFeedRelUI.L;
                String str3 = str2 == null ? "" : str2;
                int i18 = finderShareFeedRelUI.f121122J;
                kotlin.jvm.internal.o.g(context3, "activity");
                f3Var.dd(j17, i17, 4L, str3, 1, i18, null, ((jz) d05.z.f207384a.a(context3).a(jz.class)).f126832o, finderShareFeedRelUI.U1, finderShareFeedRelUI.f121132w1, finderShareFeedRelUI.f121134x1);
            } else {
                fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long j18 = zkVar.f103126x;
                int i19 = zkVar.G;
                String str4 = finderShareFeedRelUI.L;
                String str5 = str4 == null ? "" : str4;
                int i26 = finderShareFeedRelUI.f121122J;
                kotlin.jvm.internal.o.g(context3, "context");
                jz jzVar3 = (jz) d05.z.f207384a.a(context3).a(jz.class);
                f3Var2.jd(j18, i19, str5, 1, i26, jzVar3 != null ? jzVar3.J3().getString(1) : null, finderShareFeedRelUI.U1, finderShareFeedRelUI.f121132w1, finderShareFeedRelUI.f121134x1);
            }
            i16 = 1;
            finderShareFeedRelUI.K1 = true;
        }
        com.tencent.mm.plugin.finder.feed.model.m0 m0VarS7 = finderShareFeedRelUI.s7();
        long id6 = feedObject.getId();
        String objectNonceId = feedObject.getObjectNonceId();
        int i27 = zkVar.f101371e;
        boolean z18 = feedObject.getSecondaryShowFlag() != i16;
        String username2 = feedObject.getUsername();
        m0VarS7.x0(id6, objectNonceId, i27, z18, username2 == null ? "" : username2, (32 & 32) != 0 ? -1 : 0, (32 & 64) != 0 ? com.tencent.mm.plugin.finder.feed.model.z.f102620d : null);
        FinderShareFeedRelUI.m7(finderShareFeedRelUI);
        boolean z19 = feedObject.getPreview_flag() == 1;
        zkVar.U = z19;
        if (z19) {
            finderShareFeedRelUI.setMMTitle(R.string.f2g);
            View viewFindViewById = finderShareFeedRelUI.findViewById(R.id.f40037aa4);
            if (viewFindViewById instanceof WeImageView) {
                WeImageView weImageView = (WeImageView) viewFindViewById;
                weImageView.setImageResource(R.raw.icons_outlined_close);
                weImageView.setIconColor(finderShareFeedRelUI.getResources().getColor(R.color.f36090ud));
            }
        } else {
            String str6 = zkVar.I;
            if (str6 == null || str6.length() == 0) {
                finderShareFeedRelUI.r7().f429265c.setVisibility(0);
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(finderShareFeedRelUI).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).G3();
        }
        return oh5.f0.f319900a;
    }
}
