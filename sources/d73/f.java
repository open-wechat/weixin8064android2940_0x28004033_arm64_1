package d73;

import bv4.n0;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.y2;
import de5.n;
import iw1.e0;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nt0.kc;
import rg0.j1;
import s53.d0;
import wq4.ft6;
import wq4.gt6;

/* loaded from: classes7.dex */
public class f extends n {

    /* renamed from: d */
    public final /* synthetic */ d0 f208561d;

    /* renamed from: e */
    public final /* synthetic */ g f208562e;

    public f(g gVar, d0 d0Var) {
        this.f208562e = gVar;
        this.f208561d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        Map mapC;
        d0 d0Var = this.f208561d;
        if ("gh_f0a92aa7146c".equals(d0Var.f351944a) && d0Var.f351946c.size() != 0) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_android_revert_payplugin_topmsg, false)) {
                m2.j("MicroMsg.WxPaySevice", "revert payplugin topmsg abtest is open, return", null);
                return;
            }
            LinkedList linkedList = new LinkedList();
            Iterator it = d0Var.f351946c.iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                i8 i8Var = (i8) it.next();
                if (i8Var.J0() != 1 && i8Var.n2() && i8Var.Z2() && (mapC = da.c(i8Var.j(), "msg", null)) != null && x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.is_top_msg"), 0) == 1) {
                    String str2 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.top_msg_content");
                    str = str2 != null ? str2 : "";
                    if (!x8.K0(str)) {
                        ft6 ft6Var = new ft6();
                        ft6Var.f399372d = Long.toString(i8Var.P0());
                        ft6Var.f399373e = str;
                        ft6Var.f399374f = kc.a();
                        ft6Var.f399375g = x8.U((String) mapC.get(".msg.appmsg.mmreader.template_detail.top_msg_expiration_period_sec"), 0L) * 1000;
                        m2.j("MicroMsg.WxPaySevice", "get pay plugin topmsg, svrid is %s, content is %s", ft6Var.f399372d, ft6Var.f399373e);
                        linkedList.add(ft6Var);
                    }
                }
            }
            if (linkedList.size() > 0) {
                this.f208562e.getClass();
                j1.i();
                String str3 = (String) j1.u().d().m(y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC, "");
                gt6 gt6Var = new gt6();
                if (x8.K0(str3)) {
                    LinkedList linkedList2 = new LinkedList();
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        linkedList2.addFirst((ft6) it5.next());
                        if (linkedList2.size() > 5) {
                            linkedList2.removeLast();
                        }
                    }
                    gt6Var.f400293d = "gh_f0a92aa7146c";
                    gt6Var.f400294e = linkedList2;
                } else {
                    try {
                        gt6Var.parseFrom(str3.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                    } catch (Exception e16) {
                        m2.s("MicroMsg.WxPaySevice", "parse cacheString exp, " + e16.getLocalizedMessage(), null);
                    }
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        gt6Var.f400294e.addFirst((ft6) it6.next());
                        if (gt6Var.f400294e.size() > 5) {
                            gt6Var.f400294e.removeLast();
                        }
                    }
                }
                try {
                    str = new String(gt6Var.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
                } catch (IOException e17) {
                    m2.e("MicroMsg.WxPaySevice", "save dataString exp, " + e17.getLocalizedMessage(), null);
                }
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC, str);
            }
        }
    }
}
