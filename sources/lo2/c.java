package lo2;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import d05.z;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.c1;

/* loaded from: classes2.dex */
public final class c implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ g f298908a;

    public c(g gVar) {
        this.f298908a = gVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderItem feedObject3;
        HashMap map = new HashMap();
        g gVar = this.f298908a;
        Context context = gVar.f298913a;
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        map.put("comment_scene", String.valueOf(jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(5)) : null));
        BaseFinderFeed baseFinderFeed = gVar.f298915c;
        map.put("feed_id", v.t((baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject3.getId()));
        BaseFinderFeed baseFinderFeed2 = gVar.f298915c;
        map.put("session_buffer", String.valueOf((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? null : feedObject2.getSessionBuffer()));
        Context context2 = gVar.f298913a;
        o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        map.put("finder_tab_context_id", String.valueOf(jzVar2 != null ? jzVar2.J3().getString(2) : null));
        map.put("expose_playpercent", String.valueOf(gVar.d()));
        map.put("feed_play_forward_interval", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        if (o.b(str, "view_clk")) {
            map.put("before_click_playpercent", String.valueOf(gVar.d()));
            map.put("after_click_playpercent", String.valueOf(g.a(gVar, true)));
        }
        return c1.q(map);
    }
}
