package ju1;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import cu1.n;
import cu1.p;
import dz0.w6;
import java.util.LinkedHashMap;
import java.util.Map;
import k00.f;
import kotlin.jvm.internal.o;
import l00.e;
import lf0.g;
import pp2.f5;
import rj.v;
import vj.w;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f284299a = new d();

    public final void a(Context context, a pageContext) {
        String str;
        o.g(pageContext, "pageContext");
        if (context == null) {
            m2.e("StoreEmoticonDesignerProfileJumpLogic", "view context is null", null);
            return;
        }
        ((b0) ((s5) n0.c(s5.class))).Ba(pageContext.f383014f);
        if (!(pageContext.f383016h.length() == 0)) {
            pageContext.f383014f = EmojiLogic.d(pageContext.f383016h);
            String str2 = pageContext.f383016h;
            zv4 zv4Var = new zv4();
            Map mapC = da.c(str2, "xml", null);
            try {
                zv4Var.f416410e = (String) mapC.get(".xml.designername");
                zv4Var.f416409d = v.b((String) mapC.get(".xml.designeruin"));
                zv4Var.f416412g = (String) mapC.get(".xml.finderusername");
                zv4Var.f416414i = (String) mapC.get(".xml.finderheadimgurl");
                zv4Var.f416415m = (String) mapC.get(".xml.findernickname");
            } catch (Exception e16) {
                m2.e("MicroMsg.emoji.EmojiLogic", "getDesignerBySnsObjData exception. %s", e16.toString());
            }
            try {
                str = (String) da.c(pageContext.f383016h, "xml", null).get(".xml.designerrediretcturl");
            } catch (Exception e17) {
                m2.e("MicroMsg.emoji.EmojiLogic", "getDesignerRediretctUrlBySnsObjData exception. %s", e17.toString());
                str = "";
            }
            o.f(str, "getDesignerRediretctUrlBySnsObjData(...)");
            pageContext.f383023o = str;
            String str3 = pageContext.f383016h;
            Boolean bool = Boolean.FALSE;
            try {
                if (((String) da.c(str3, "xml", null).get(".xml.finderusername")) != null) {
                    bool = Boolean.TRUE;
                }
            } catch (Exception e18) {
                m2.e("MicroMsg.emoji.EmojiLogic", "isFinderNameExistInDesignerSnsObjData exception. %s", e18.toString());
            }
            o.f(bool, "isFinderNameExistInDesignerSnsObjData(...)");
            if (bool.booleanValue()) {
                pageContext.f383022n = true;
            }
        }
        if (pageContext.f383022n) {
            zv4 zv4Var2 = new zv4();
            zv4Var2.f416409d = pageContext.f383014f;
            zv4Var2.f416410e = pageContext.f383017i;
            zv4Var2.f416412g = pageContext.f383019k;
            zv4Var2.f416415m = pageContext.f383020l;
            zv4Var2.f416414i = pageContext.f383021m;
            p.f206136a.e(zv4Var2, pageContext.f383015g);
            b(context, pageContext, zv4Var2);
            return;
        }
        if (!(pageContext.f383015g.length() > 0)) {
            if (pageContext.f383014f != 0) {
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198357g = 2;
                p.f206136a.b(pageContext.f383014f, new c(b4Var.c(), context, pageContext));
                return;
            }
            return;
        }
        int i17 = c4.f198366n;
        b4 b4Var2 = new b4(context);
        b4Var2.f198357g = 2;
        b4Var2.f198353c = context.getString(R.string.gga);
        c4 c4VarC = b4Var2.c();
        p pVar = p.f206136a;
        String designerId = pageContext.f383015g;
        b bVar = new b(c4VarC, context, pageContext);
        o.g(designerId, "designerId");
        Integer num = (Integer) ((LinkedHashMap) p.f206137b).get(designerId);
        if (num != null) {
            pVar.b(num.intValue(), bVar);
        } else {
            new du1.b0(designerId, 0).a(new n(bVar));
        }
    }

    public final void b(Context context, a aVar, zv4 zv4Var) {
        if ((x8.K0(zv4Var.f416412g) ^ true) && a3.q() && !aVar.f383030v) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", zv4Var.f416412g);
            boolean zB = o.b(zv4Var.f416412g, ((f) ((e) n0.c(e.class))).sa(context));
            ((w6) ((f5) n0.c(f5.class))).Rb(14, 2, zB ? 33 : 32, intent);
            intent.putExtra("KEY_FINDER_SELF_FLAG", zB);
            if (aVar.f383033y || aVar.f383032x) {
                intent.putExtra("key_enter_profile_tab", 10);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("emoticonEnterScene", Integer.valueOf(aVar.f383170a));
            linkedHashMap.put("needJumpToSingleEmoji", Boolean.valueOf(aVar.f383032x));
            linkedHashMap.put("sdkRequestID", aVar.c());
            linkedHashMap.put("enterHasRedDot", Integer.valueOf(aVar.f383034z));
            intent.putExtra("key_biz_passthrough_info", new g(linkedHashMap).toString());
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.t(context, intent);
            return;
        }
        w wVar = new w(zv4Var);
        String str = aVar.f383015g;
        o.g(str, "<set-?>");
        wVar.f383047f = str;
        wVar.f383170a = aVar.f383170a;
        String str2 = aVar.f383016h;
        o.g(str2, "<set-?>");
        wVar.f383048g = str2;
        String str3 = aVar.f383024p;
        o.g(str3, "<set-?>");
        wVar.f383049h = str3;
        String str4 = aVar.f383025q;
        o.g(str4, "<set-?>");
        wVar.f383050i = str4;
        String str5 = aVar.f383026r;
        o.g(str5, "<set-?>");
        wVar.f383051j = str5;
        String str6 = aVar.f383027s;
        o.g(str6, "<set-?>");
        wVar.f383052k = str6;
        String str7 = aVar.f383024p;
        o.g(str7, "<set-?>");
        wVar.f383049h = str7;
        wVar.f383055n = aVar.f383032x;
        wVar.f383171b = aVar.f383171b;
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e("StoreEmoticonDesignerProfileJumpLogic", "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(context, wVar);
        }
    }
}
