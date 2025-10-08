package go1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import fo1.g;
import fo1.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import lf0.e;
import lf0.f;
import ln.j;
import oq4.l;
import r53.i3;
import rg0.j1;
import rn0.q;
import tw4.u7;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a */
    public static final u2 f254804a = new u2(3);

    public static fo1.a a(com.tencent.mm.plugin.choosemsgfile.logic.ui.c cVar, i8 i8Var, String str, String str2, String str3) {
        List listE;
        fo1.a gVar = null;
        if (i8Var == null) {
            m2.e("MicroMsg.MsgFileUtils", "getImagePath() msg is null !", null);
            return null;
        }
        if (x8.K0(str2)) {
            str2 = FlattProperty.PROC_ALL;
        }
        listE = e(str3);
        String lowerCase = str2.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "all":
                fo1.a aVarG = g(cVar, i8Var, str, listE);
                if (aVarG == null) {
                    h hVar = (i8Var.isVideo() || i8Var.X2()) ? new h(cVar, i8Var) : null;
                    if (hVar == null) {
                        if (i8Var.r2()) {
                            gVar = new fo1.b(cVar, i8Var);
                        } else if (i8Var.L2()) {
                            gVar = new g(cVar, i8Var);
                        }
                        break;
                    }
                }
                break;
            case "image":
                if (!i8Var.r2()) {
                    if (i8Var.L2()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case "video":
                if (i8Var.isVideo() || i8Var.X2()) {
                    break;
                }
                break;
        }
        return null;
    }

    public static void b(int i16, int i17, Intent intent, j jVar) {
        if (i16 == ln.a.f298806a) {
            if (i17 == -1) {
                if (intent == null) {
                    m2.e("MicroMsg.MsgFileUtils", "data is null", null);
                    if (jVar != null) {
                        jVar.a(1, "data is null", null);
                        return;
                    }
                    return;
                }
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("FILEPATHS");
                if (parcelableArrayListExtra != null) {
                    if (jVar != null) {
                        jVar.a(-1, "", parcelableArrayListExtra);
                        return;
                    }
                    return;
                } else {
                    m2.e("MicroMsg.MsgFileUtils", "msgFiles is null", null);
                    if (jVar != null) {
                        jVar.a(1, "msgFiles is null", null);
                        return;
                    }
                    return;
                }
            }
            if (i17 == 0) {
                if (jVar != null) {
                    jVar.a(0, "", null);
                }
            } else {
                if (i17 != 1) {
                    return;
                }
                if (intent == null) {
                    m2.e("MicroMsg.MsgFileUtils", "data is null", null);
                    if (jVar != null) {
                        jVar.a(1, "data is null", null);
                        return;
                    }
                    return;
                }
                String stringExtra = intent.getStringExtra("ERRMSG");
                if (jVar != null) {
                    jVar.a(1, stringExtra, null);
                }
            }
        }
    }

    public static void c(Context context, long j16, String str) {
        if (!j1.u().l()) {
            u7.k(context, null);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra("app_msg_id", j16);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        intent.putExtra("msg_talker", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/util/MsgFileUtils", "enterFileProfile", "(Landroid/content/Context;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/choosemsgfile/logic/util/MsgFileUtils", "enterFileProfile", "(Landroid/content/Context;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void d(Context context, View view, fo1.a aVar) {
        int width;
        int height;
        Intent intent = new Intent();
        if (aVar == null) {
            m2.e("MicroMsg.MsgFileUtils", "[enterGallery] item == null", null);
            return;
        }
        i8 i8Var = aVar.f232274b;
        if (i8Var == null) {
            m2.e("MicroMsg.MsgFileUtils", "[enterGallery] msg == null", null);
            return;
        }
        int i16 = context.getResources().getConfiguration().orientation;
        int[] iArr = new int[2];
        if (view != null) {
            width = view.getWidth();
            height = view.getHeight();
            view.getLocationInWindow(iArr);
        } else {
            width = 0;
            height = 0;
        }
        intent.addFlags(536870912);
        intent.putExtra("img_gallery_msg_id", i8Var.getMsgId()).putExtra("img_gallery_msg_svr_id", i8Var.P0()).putExtra("img_gallery_talker", i8Var.V0()).putExtra("img_gallery_chatroom_name", i8Var.V0()).putExtra("img_gallery_orientation", i16).putExtra("show_enter_grid", false).putExtra("img_gallery_enter_from_scene", 1);
        if (view != null) {
            intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]).putExtra("img_gallery_enter_from_grid", true);
        } else {
            intent.putExtra("img_gallery_back_from_grid", true);
        }
        l.u(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", intent, null);
        ((Activity) context).overridePendingTransition(0, 0);
    }

    public static List e(String str) {
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            return arrayList;
        }
        try {
            e eVar = new e(str);
            for (int i16 = 0; i16 < eVar.length(); i16++) {
                String strOptString = eVar.optString(i16, "");
                if (!x8.K0(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        } catch (f e16) {
            m2.n("MicroMsg.MsgFileUtils", e16, "", new Object[0]);
        }
        return arrayList;
    }

    public static String f(String str) {
        if (!d3.E4(str)) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
            if (d3VarN != null) {
                return d3VarN.S0();
            }
            m2.e("MicroMsg.MsgFileUtils", "%s, contact is null", str);
            return "";
        }
        d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN2 != null && !x8.K0(d3VarN2.S0())) {
            return d3VarN2.S0();
        }
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 != null) {
            return e2VarG0.field_displayname;
        }
        m2.e("MicroMsg.MsgFileUtils", "%s chatRoomMember is null", str);
        return "";
    }

    public static fo1.a g(com.tencent.mm.plugin.choosemsgfile.logic.ui.c cVar, i8 i8Var, String str, List list) {
        String strJ;
        q qVarU;
        if (!i8Var.n2() || (strJ = i8Var.j()) == null || (qVarU = q.u(strJ)) == null || qVarU.f347435i != 6) {
            return null;
        }
        fo1.f fVar = new fo1.f(cVar, i8Var, str);
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (fVar.d().endsWith((String) it.next())) {
                }
            }
            return null;
        }
        return fVar;
    }

    public static void h(Context context, int i16) {
        String str = String.format(context.getString(R.string.b78), Integer.valueOf(i16));
        r1 r1Var = new r1(context);
        r1Var.g(str);
        r1Var.a(false);
        r1Var.l(new c());
        r1Var.o();
    }
}
