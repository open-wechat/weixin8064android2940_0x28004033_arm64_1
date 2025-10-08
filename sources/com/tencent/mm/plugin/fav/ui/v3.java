package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.ui.MMActivity;
import dl.zl;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al0;
import wq4.bm0;
import wq4.ll0;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class v3 {
    public static void a(vz1.d2 d2Var, int i16, String str) {
        zk0 zk0Var = new zk0();
        zk0Var.k0(1);
        zk0Var.p0(str);
        d2Var.field_favProto.f410838f.add(i16, zk0Var);
    }

    public static void b(MMActivity mMActivity, long j16, vz1.e2 e2Var) {
        boolean z16;
        LinkedList linkedList;
        try {
            vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(j16);
            tl0 tl0Var = d2VarV.field_favProto;
            if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
                z16 = true;
            } else {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    long j17 = ((zk0) it.next()).R;
                    ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).getClass();
                    if (j17 > ho.c.g()) {
                        z16 = false;
                        break;
                    }
                }
                z16 = true;
            }
            if (!z16) {
                tw4.e1.s(mMActivity, mMActivity.getString(R.string.ccp, Integer.valueOf(((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Db())), "", new u3());
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15378, Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_type));
            c(mMActivity, d2VarV);
            vl0 vl0Var = new vl0();
            if (e2Var != null) {
                vl0Var.f412605d = e2Var.f387307a;
                vl0Var.f412606e = e2Var.f387324r;
                vl0Var.f412607f = e2Var.f387308b;
                vl0Var.f412609h = e2Var.f387327u;
                vl0Var.f412608g = e2Var.f387325s;
                vl0Var.f412610i = e2Var.f387328v;
            }
            d(mMActivity, d2VarV, true, vl0Var);
            mMActivity.finish();
        } catch (Throwable unused) {
            co.a.makeText(mMActivity, mMActivity.getString(R.string.ccn), 0).show();
        }
    }

    public static void c(Context context, vz1.d2 d2Var) throws NoSuchAlgorithmException {
        al0 al0Var;
        String str;
        String str2;
        d2Var.field_flag = 0;
        d2Var.field_updateTime = System.currentTimeMillis();
        d2Var.field_localId = -1L;
        d2Var.field_sourceType = 6;
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            bm0Var.i("");
            d2Var.field_favProto.f410836d.g(6);
            d2Var.field_favProto.f410836d.e(nt0.w1.s());
        }
        d2Var.field_fromUser = nt0.w1.s();
        if (d2Var.field_type == 1) {
            d2Var.field_favProto.d(new LinkedList());
            a(d2Var, 0, f(d2Var.field_favProto.f410848s));
        } else if (d2Var.field_favProto.f410838f != null) {
            int i16 = 0;
            int i17 = 1;
            while (i16 < d2Var.field_favProto.f410838f.size()) {
                zk0 zk0Var = (zk0) d2Var.field_favProto.f410838f.get(i16);
                if (d2Var.field_type != 18 || !zk0Var.G1.equals("WeNoteHtmlFile")) {
                    String strX = vz1.o1.x(zk0Var);
                    String strU = vz1.o1.U(zk0Var);
                    zk0Var.h0(vz1.r1.d(zk0Var.toString(), 18));
                    String strX2 = vz1.o1.x(zk0Var);
                    String strU2 = vz1.o1.U(zk0Var);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strX) && !com.tencent.mm.sdk.platformtools.x8.K0(strX2) && com.tencent.mm.vfs.w6.k(strX)) {
                        com.tencent.mm.vfs.w6.c(strX, strX2);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strU) && !com.tencent.mm.sdk.platformtools.x8.K0(strU2) && com.tencent.mm.vfs.w6.k(strU)) {
                        com.tencent.mm.vfs.w6.c(strU, strU2);
                    }
                }
                int i18 = d2Var.field_type;
                if (i18 != 18) {
                    if (zk0Var.I != 1) {
                        StringBuilder sb6 = new StringBuilder("WeNote_");
                        int i19 = i17 + 1;
                        sb6.append(i17);
                        zk0Var.w0(sb6.toString());
                        if (d2Var.field_type == 14 && zk0Var.B1 != null) {
                            a(d2Var, i16, f(zk0Var.B1 + ":"));
                            i16++;
                        }
                        int i26 = zk0Var.I;
                        if (!(i26 == 1 || i26 == 2 || i26 == 3 || i26 == 6 || i26 == 8 || i26 == 4 || i26 == 0 || i26 == 22)) {
                            e(context, d2Var, i16, zk0Var);
                        } else if (i26 == 4 && (al0Var = zk0Var.A1) != null && al0Var.f394877x != null) {
                            e(context, d2Var, i16, zk0Var);
                        }
                        if (zk0Var.I == 3) {
                            zk0Var.k0(20);
                        }
                        i17 = i19;
                    } else if (i18 == 14) {
                        if (zk0Var.f416081f == null) {
                            str = "\n";
                        } else {
                            str = zk0Var.f416081f + "\n";
                        }
                        if (zk0Var.B1 == null) {
                            str2 = "";
                        } else {
                            str2 = zk0Var.B1 + ":\n";
                        }
                        zk0Var.p0(f(str2 + str + "\n"));
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.f416081f)) {
                        zk0Var.p0(f(zk0Var.f416081f));
                    }
                } else if (zk0Var.I == 20) {
                    zk0Var.e0("");
                    zk0Var.d0("");
                }
                i16++;
            }
        }
        d2Var.field_localId = System.currentTimeMillis();
        d2Var.field_type = 18;
        d2Var.field_xml = vz1.d2.O0(d2Var);
    }

    public static void d(Context context, vz1.d2 d2Var, boolean z16, vl0 vl0Var) {
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.field_localId = d2Var.field_localId;
        zlVar.f214759k = 5;
        zlVar.f214750b = d2Var.field_xml;
        zlVar.f214752d = context;
        Bundle bundle = new Bundle();
        ll0 ll0Var = d2Var.field_favProto.G;
        if (ll0Var != null) {
            bundle.putString("noteauthor", ll0Var.f404199d);
            bundle.putString("noteeditor", ll0Var.f404200e);
        }
        bundle.putLong("edittime", d2Var.field_updateTime);
        zl zlVar2 = notifyWNNoteOperationEvent.f51900g;
        zlVar2.f214756h = bundle;
        zlVar2.field_favProto = d2Var.field_favProto;
        zlVar2.f214749a = 2;
        zlVar2.f214760l = z16;
        zlVar2.f214761m = vl0Var;
        notifyWNNoteOperationEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(android.content.Context r4, vz1.d2 r5, int r6, wq4.zk0 r7) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.v3.e(android.content.Context, vz1.d2, int, wq4.zk0):void");
    }

    public static String f(String str) {
        return str.replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll(" ", "&nbsp;");
    }
}
