package x60;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bs.x;
import bv4.n0;
import bv4.w;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.j2;
import com.tencent.mm.pluginsdk.ui.otherway.t;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceAppAttach;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceImage;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceVideo;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceWebView;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceWebViewMP;
import com.tencent.mm.repairer.config.openway.RepairerConfigOpenWayEnhanceXFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.container.MMCommonActivity;
import d05.j0;
import fq4.i;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import ph5.d0;
import y60.j;

@cv4.b
/* loaded from: classes6.dex */
public final class g extends w implements x {

    /* renamed from: d, reason: collision with root package name */
    public final String f420917d = "MicroMsg.OpenWayFeatureService";

    public j2 aa(Activity context, d2 d2Var) {
        o.g(context, "context");
        if (d2Var == null) {
            return null;
        }
        return new t(context, d2Var);
    }

    public boolean da(int i16) {
        switch (i16) {
            case 1:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceImage()) == 1;
            case 2:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceVideo()) == 1;
            case 3:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceAppAttach()) == 1;
            case 4:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceXFile()) == 1;
            case 5:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceWebView()) == 1;
            case 6:
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigOpenWayEnhanceWebViewMP()) == 1;
            default:
                return false;
        }
    }

    public void fa(Context context, List msgItemList, int i16) {
        o.g(context, "context");
        o.g(msgItemList, "msgItemList");
        ArrayList<String> arrayList = new ArrayList<>();
        yn4.a aVar = new yn4.a();
        aVar.s(true);
        aVar.t(i16);
        arrayList.add(aVar.toXml());
        ArrayList arrayList2 = new ArrayList(d0.q(msgItemList, 10));
        Iterator it = msgItemList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((yn4.a) it.next()).toXml());
        }
        arrayList.addAll(arrayList2);
        Intent intent = new Intent();
        j0.a(intent, i.class);
        intent.putStringArrayListExtra("IntentKey_MsgData", arrayList);
        m2.j(this.f420917d, "previewMsgList ".concat(ph5.n0.e0(arrayList, ", ", null, null, 0, null, null, 62, null)), null);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = context;
        cVar.d(intent);
        cVar.a(MMCommonActivity.class.getName());
        cVar.f();
    }

    public void ga(d2 d2Var) {
        if (d2Var != null) {
            HashMap mapB = j.f430161a.b(d2Var);
            mapB.put("style_type", 0);
            ((kq1.a) ((v) n0.c(v.class))).yc("view_share_sheet", "view_exp", mapB, 35480);
        }
    }
}
