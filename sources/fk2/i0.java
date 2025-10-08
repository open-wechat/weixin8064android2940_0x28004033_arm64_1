package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.List;
import wq4.al2;
import wq4.hj0;
import wq4.q04;

/* loaded from: classes2.dex */
public final class i0 {

    /* renamed from: a */
    public static final i0 f230361a = new i0();

    public static /* synthetic */ void e(i0 i0Var, al2 al2Var, FinderItem finderItem, int i16, String str, int i17, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        i0Var.c(al2Var, finderItem, i16, str, i17);
    }

    public static /* synthetic */ void f(i0 i0Var, al2 al2Var, sf2.j5 j5Var, int i16, String str, List list, String str2, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            list = null;
        }
        List list2 = list;
        if ((i17 & 32) != 0) {
            str2 = "";
        }
        i0Var.d(al2Var, j5Var, i16, str, list2, str2);
    }

    public static /* synthetic */ void h(i0 i0Var, al2 al2Var, FinderItem finderItem, int i16, String str, int i17, List list, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        int i19 = i17;
        if ((i18 & 32) != 0) {
            list = null;
        }
        i0Var.g(al2Var, finderItem, i16, str, i19, list);
    }

    public static void i(i0 i0Var, al2 al2Var, sf2.j5 j5Var, int i16, String str, int i17, List list, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        int i19 = i17;
        if ((i18 & 32) != 0) {
            list = null;
        }
        List list2 = list;
        i0Var.getClass();
        if (j5Var instanceof BaseFinderFeed) {
            i0Var.g(al2Var, ((BaseFinderFeed) j5Var).getFeedObject(), i16, str, i19, list2);
        }
    }

    public final void a(Context context, sf2.j5 feed, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        b(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), feed, i16);
    }

    public final void b(al2 contextObj, sf2.j5 feed, int i16) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(feed, "feed");
        i(this, contextObj, feed, i16, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", Integer.valueOf(i16)))), 0, null, 48, null);
    }

    public final void c(al2 al2Var, FinderItem finderItem, int i16, String strValue, int i17) {
        kotlin.jvm.internal.o.g(strValue, "strValue");
        h(this, al2Var, finderItem, i16, j42.j.a(ph5.c1.j(new oh5.l("feedActionType", Integer.valueOf(i16)), new oh5.l("strValue", strValue))), i17, null, 32, null);
    }

    public final void d(al2 al2Var, sf2.j5 j5Var, int i16, String strValue, List list, String adExtraInfo) {
        kotlin.jvm.internal.o.g(strValue, "strValue");
        kotlin.jvm.internal.o.g(adExtraInfo, "adExtraInfo");
        i(this, al2Var, j5Var, i16, j42.j.a(ph5.c1.j(new oh5.l("feedActionType", Integer.valueOf(i16)), new oh5.l("strValue", strValue), new oh5.l("ad_extra_info", adExtraInfo))), 0, list, 16, null);
    }

    public final void g(al2 al2Var, FinderItem finderItem, int i16, String feedActionValue, int i17, List list) {
        kotlin.jvm.internal.o.g(feedActionValue, "feedActionValue");
        if (finderItem == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderExtStatsReport", "feedActionType:" + i16 + " finderItem is null !", null);
            return;
        }
        if (al2Var != null) {
            hj0 hj0Var = new hj0();
            hj0Var.set(0, Long.valueOf(finderItem.field_id));
            hj0Var.set(1, finderItem.getUserName());
            if (list != null) {
                hj0Var.getList(9).addAll(list);
            }
            int integer = i17 == 0 ? al2Var.getInteger(5) : i17;
            hj0Var.set(2, ((f3) bv4.n0.c(f3.class)).Md(finderItem.field_id, integer));
            hj0Var.set(3, feedActionValue);
            q04 q04Var = (q04) ph5.n0.X(finderItem.getMediaList());
            hj0Var.set(4, Integer.valueOf(q04Var != null ? q04Var.getInteger(3) : 0));
            hj0Var.set(5, Integer.valueOf(finderItem.getMediaType()));
            com.tencent.mm.sdk.platformtools.m2.j("FinderExtStatsReport", "sendExtStatsReportWithValue feedId:" + ah0.v.t(hj0Var.getLong(0)) + " refScene:" + integer + " commentScene:" + al2Var.getInteger(5) + " feedActionType:" + i16 + " feedActionValue:" + feedActionValue + " videoDuration:" + hj0Var.getInteger(4) + " mediaType:" + hj0Var.getInteger(5) + " username:" + finderItem.getUserName(), null);
            rg0.j1.d().g(new g32.u4(al2Var, 18054, hj0Var, i17 != al2Var.getInteger(5) ? hj0Var.getString(2) : null));
        }
    }
}
