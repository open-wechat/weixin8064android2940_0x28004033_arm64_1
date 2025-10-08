package x94;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.LinkedList;
import mh4.f2;
import tw4.t4;
import wq4.gt5;
import wq4.ja6;
import wq4.ma6;
import wq4.ux6;

/* loaded from: classes13.dex */
public class k implements t4 {

    /* renamed from: d */
    public final /* synthetic */ g f421700d;

    /* renamed from: e */
    public final /* synthetic */ Context f421701e;

    /* renamed from: f */
    public final /* synthetic */ ma6 f421702f;

    /* renamed from: g */
    public final /* synthetic */ b f421703g;

    /* renamed from: h */
    public final /* synthetic */ int f421704h;

    /* renamed from: i */
    public final /* synthetic */ m f421705i;

    public k(m mVar, g gVar, Context context, ma6 ma6Var, b bVar, int i16) {
        this.f421705i = mVar;
        this.f421700d = gVar;
        this.f421701e = context;
        this.f421702f = ma6Var;
        this.f421703g = bVar;
        this.f421704h = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        gt5 gt5Var;
        byte[] byteArray;
        gt5 gt5Var2;
        m mVar = this.f421705i;
        boolean z16 = mVar.f421725g;
        b bVar = mVar.f421722d;
        if (z16) {
            bVar.B2().k();
            mVar.f421725g = false;
        }
        bVar.r2();
        int itemId = menuItem.getItemId();
        b1 b1Var = b1.f421620b;
        ma6 ma6Var = this.f421702f;
        Context context = this.f421701e;
        g gVar = this.f421700d;
        b bVar2 = this.f421703g;
        if (itemId == 1) {
            gVar.n();
            ja6 ja6VarV0 = bVar2.v0();
            if (ma6Var != null && ja6VarV0 != null) {
                b1Var.f421621a = ma6Var;
                Intent intent = new Intent();
                intent.putExtra("Ksnsupload_title", ma6Var.f404810o);
                intent.putExtra("Ksnsupload_imgurl", ma6Var.f404813q);
                intent.putExtra("Ksnsupload_link", ma6Var.f404809n);
                intent.putExtra("KContentObjDesc", x8.K0(ma6Var.f404811p) ? context.getString(R.string.hsm) : ma6Var.f404811p);
                intent.putExtra("KlinkThumb_url", ma6Var.f404813q);
                intent.putExtra("Ksnsupload_source", 1);
                intent.putExtra("Ksnsupload_type", 16);
                intent.putExtra("need_result", true);
                ux6 ux6Var = new ux6();
                ux6Var.f412057d = ma6Var.f404806h;
                ux6Var.f412058e = ma6Var.f404820x;
                ux6Var.f412059f = ja6VarV0.f402225m;
                ux6Var.f412060g = ma6Var.f404819w;
                ux6Var.f412061h = 100201L;
                ux6Var.f412063m = ma6Var.f404809n;
                ux6Var.f412064n = ma6Var.f404810o;
                ux6Var.f412065o = ma6Var.f404811p;
                ux6Var.f412066p = ma6Var.f404813q;
                ux6Var.f412067q = ma6Var.f404814r;
                ux6Var.f412068r = ma6Var.f404815s;
                ux6Var.f412069s = ma6Var.f404816t;
                ux6Var.f412070t = ma6Var.f404817u;
                ux6Var.f412062i = ma6Var.f404821y;
                ux6Var.f412071u = ma6Var.f404822z;
                LinkedList linkedList = new LinkedList();
                linkedList.addAll(ja6VarV0.f402229q);
                linkedList.addAll(ma6Var.W);
                ux6Var.f412072v = b1Var.c(linkedList).toString();
                ux6Var.f412073w = h94.b0.s(ma6Var.D).toString();
                long j16 = ma6Var.M;
                ux6Var.f412074x = j16;
                ux6Var.f412075y = ma6Var.f404804f;
                if (((j16 == 100201 || j16 == 100203) ? false : true) && (gt5Var2 = ja6VarV0.f402228p) != null) {
                    ux6Var.f412076z = gt5Var2.f400290i;
                }
                try {
                    byteArray = ux6Var.toByteArray();
                } catch (IOException e16) {
                    m2.n("MicroMsg.TopStory.TopStoryVideoShareMgr", e16, "", new Object[0]);
                    byteArray = null;
                }
                if (byteArray != null) {
                    intent.putExtra("KWebSearchInfo", byteArray);
                }
                oq4.l.n(context, "sns", ".ui.SnsUploadUI", intent, 1024);
            }
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar2.v0(), this.f421702f, this.f421704h, 7, "");
            return;
        }
        if (menuItem.getItemId() == 0) {
            gVar.n();
            ja6 ja6VarV02 = bVar2.v0();
            b1Var.f421621a = ma6Var;
            rn0.q qVar = new rn0.q();
            qVar.f347435i = 5;
            qVar.f347423f = ma6Var.f404810o;
            qVar.f347427g = x8.K0(ma6Var.f404811p) ? context.getString(R.string.hsm) : ma6Var.f404811p;
            String str = ma6Var.f404809n;
            qVar.f347439j = str;
            String str2 = ma6Var.f404813q;
            qVar.f347499y = str2;
            f2 f2Var = new f2();
            f2Var.f305129b = ma6Var.f404806h;
            f2Var.f305130c = ma6Var.f404820x;
            f2Var.f305131d = ja6VarV02.f402225m;
            f2Var.f305132e = ma6Var.f404819w;
            f2Var.f305133f = 100201L;
            f2Var.f305134g = str;
            f2Var.f305135h = ma6Var.f404810o;
            f2Var.f305136i = ma6Var.f404811p;
            f2Var.f305137j = str2;
            f2Var.f305138k = ma6Var.f404814r;
            f2Var.f305139l = ma6Var.f404815s;
            f2Var.f305140m = ma6Var.f404816t;
            f2Var.f305141n = ma6Var.f404817u;
            f2Var.f305142o = ma6Var.f404821y;
            f2Var.f305143p = ma6Var.f404822z;
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(ja6VarV02.f402229q);
            linkedList2.addAll(ma6Var.W);
            f2Var.f305144q = b1Var.c(linkedList2).toString();
            f2Var.f305145r = h94.b0.s(ma6Var.D).toString();
            long j17 = ma6Var.M;
            f2Var.f305146s = j17;
            f2Var.f305147t = ma6Var.f404804f;
            if (((j17 == 100201 || j17 == 100203) ? false : true) && (gt5Var = ja6VarV02.f402228p) != null) {
                f2Var.f305148u = gt5Var.f400290i;
            }
            qVar.f(f2Var);
            String strT = rn0.q.t(qVar, null, null);
            Intent intent2 = new Intent();
            intent2.putExtra("Retr_Msg_Type", 2);
            intent2.putExtra("Retr_Msg_content", strT);
            intent2.putExtra("Multi_Retr", true);
            intent2.putExtra("Retr_go_to_chattingUI", false);
            intent2.putExtra("Retr_show_success_tips", true);
            oq4.l.v(context, ".ui.transmit.MsgRetransmitUI", intent2, 2048);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar2.v0(), this.f421702f, this.f421704h, 6, "");
        }
    }
}
