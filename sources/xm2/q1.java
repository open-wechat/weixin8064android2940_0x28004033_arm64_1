package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;

/* loaded from: classes.dex */
public final class q1 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425123a;

    public q1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f425123a = finderFullSeekBarLayout;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderItem feedObject3;
        oh5.l[] lVarArr = new oh5.l[4];
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425123a;
        Context context = finderFullSeekBarLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(5)) : null);
        BaseFinderFeed baseFinderFeed = finderFullSeekBarLayout.S;
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t((baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject3.getId()));
        BaseFinderFeed baseFinderFeed2 = finderFullSeekBarLayout.S;
        lVarArr[2] = new oh5.l("session_buffer", (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? null : feedObject2.getSessionBuffer());
        Context context2 = finderFullSeekBarLayout.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        lVarArr[3] = new oh5.l("finder_tab_context_id", jzVar2 != null ? jzVar2.J3().getString(2) : null);
        return ph5.c1.j(lVarArr);
    }
}
