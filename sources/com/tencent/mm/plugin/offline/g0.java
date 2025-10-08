package com.tencent.mm.plugin.offline;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WearActionEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import dl.g20;
import dl.h20;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import pb0.a3;
import v80.w1;
import w80.b2;

/* loaded from: classes10.dex */
public class g0 implements nd3.s {

    /* renamed from: d, reason: collision with root package name */
    public final IListener f143669d;

    public g0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<WearActionEvent> iListener = new IListener<WearActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.offline.WearOfflineLogic$1
            {
                this.__eventId = 1141445845;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws NumberFormatException {
                WearActionEvent wearActionEvent = (WearActionEvent) iEvent;
                if ((wearActionEvent instanceof WearActionEvent) && wearActionEvent.f52321g.f212897a == 3) {
                    this.f143643d.getClass();
                    boolean zF = ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().f();
                    h20 h20Var = wearActionEvent.f52322h;
                    if (zF) {
                        h20Var.f212986e = 5;
                    } else if (((a3) n0.c(a3.class)).Ma().s()) {
                        h20Var.f212986e = 2;
                    } else if (((a3) n0.c(a3.class)).Ma().y()) {
                        h20Var.f212986e = 3;
                    } else if (((a3) n0.c(a3.class)).Ma().w() && pd3.l.k()) {
                        n nVarAa = c0.da().aa();
                        nVarAa.getClass();
                        boolean z16 = x8.f182599a;
                        m2.j("MicroMsg.OfflineCodesMgr", "generatetKey scene %s isSnapshot %s stack: %s", 9, 0, c4.b(true));
                        String strA = nVarAa.a(9, 0, "");
                        Bitmap bitmapFa = ((w1) ((b2) n0.c(b2.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, strA, 5, 0);
                        Bitmap bitmapFa2 = ((w1) ((b2) n0.c(b2.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, strA, 12, 3);
                        h20Var.f212986e = 1;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        h20Var.f212987f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.reset();
                        bitmapFa2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        h20Var.f212988g = byteArrayOutputStream.toByteArray();
                        h20Var.f212989h = r1.D0(strA);
                        Bankcard bankcardA = pd3.e.f326649a.a(true);
                        if (bankcardA != null) {
                            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l1d, bankcardA.field_desc);
                            h20Var.f212990i = string;
                            m2.j("MicroMsg.Wear.WearOfflineLogic", "payway %s", string);
                        } else {
                            m2.j("MicroMsg.Wear.WearOfflineLogic", "get payway fail", null);
                        }
                    } else if (((a3) n0.c(a3.class)).Ma().w() && !pd3.l.k()) {
                        h20Var.f212986e = 4;
                    } else if (((a3) n0.c(a3.class)).Ma().x()) {
                        h20Var.f212986e = 3;
                    }
                }
                return false;
            }
        };
        this.f143669d = iListener;
        iListener.alive();
        c0.da().sa().j(this);
    }

    public final void a(int i16, String str) {
        WearActionEvent wearActionEvent = new WearActionEvent();
        g20 g20Var = wearActionEvent.f52321g;
        g20Var.f212899c = i16;
        g20Var.f212897a = 4;
        g20Var.f212900d = str;
        wearActionEvent.e();
    }

    @Override // nd3.s
    public boolean onNotify(nd3.v vVar) {
        int i16 = vVar.f310348a;
        if (i16 == 6) {
            nd3.y yVar = (nd3.y) vVar;
            List list = yVar.f310366e.M;
            if (list == null || ((ArrayList) list).size() <= 0) {
                a(9, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49363l15));
            } else {
                Orders.Commodity commodity = (Orders.Commodity) ((ArrayList) yVar.f310366e.M).get(0);
                a(0, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l17, r1.n(commodity.f169679m, commodity.f169686t)));
            }
        } else if (i16 == 8) {
            a(6, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49363l15));
        } else if (i16 == 5) {
            String str = ((nd3.x) vVar).f310355g;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            a(7, str);
        } else if (i16 == 4) {
            a(8, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l16));
        }
        return false;
    }
}
