package y42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.LinkedHashMap;
import wq4.al2;

/* loaded from: classes2.dex */
public final class v0 extends o {
    @Override // y42.o, y42.k
    public void s(c75.s0 holder, View jumpView, l0 infoEx) {
        String userName;
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        String strT = ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
        BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (userName = feedObject.getUserName()) == null) {
            userName = "";
        }
        t2 t2Var = t2.f429717a;
        boolean z16 = this.f429592g;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        int currentPosMs = (int) ((finderVideoLayout != null ? finderVideoLayout.getCurrentPosMs() : 0L) / 1000);
        int videoDurationSec = finderVideoLayout != null ? finderVideoLayout.getVideoDurationSec() : 0;
        if (z16) {
            currentPosMs = videoDurationSec;
        }
        int i16 = (int) (((currentPosMs * 1.0f) / videoDurationSec) * 100);
        Integer numValueOf = Integer.valueOf(videoDurationSec);
        Integer numValueOf2 = Integer.valueOf(i16);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        infoEx.f429625o = "shortvideoid=" + strT + "&cpid=" + userName + "&duration=" + numValueOf.intValue() + "&playPercent=" + numValueOf2.intValue() + "&visitorUsername=" + strE + "&commentScene=" + al2VarJ3.getInteger(5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source_feedid", strT);
        String string = al2VarJ3.getString(1);
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("source_contextid", string);
        String string2 = al2VarJ3.getString(2);
        linkedHashMap.put("source_tabcontextid", string2 != null ? string2 : "");
        linkedHashMap.put("source_commentscene", Integer.valueOf(al2VarJ3.getInteger(5)));
        infoEx.f429612c0 = linkedHashMap;
        super.s(holder, jumpView, infoEx);
    }
}
