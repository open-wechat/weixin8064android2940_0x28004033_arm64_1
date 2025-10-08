package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s9;
import wq4.e74;

/* loaded from: classes3.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f190045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f190046e;

    public y0(u1 u1Var, List list) {
        this.f190046e = u1Var;
        this.f190045d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int i16;
        String str;
        String str2;
        ?? r66;
        String strX;
        String strCb;
        e74 e74Var;
        b25.i0 i0Var;
        Context context;
        LinkedList linkedList;
        boolean z16;
        String str3;
        u1 u1Var = this.f190046e;
        u1Var.getClass();
        int i17 = -1;
        ?? r112 = 1;
        String str4 = "MicroMsg.MediaHistoryGalleryPresenter";
        boolean z17 = false;
        List<i8> list = this.f190045d;
        if (list == null) {
            i16 = 0;
            str = "MicroMsg.MediaHistoryGalleryPresenter";
        } else {
            i16 = 0;
            for (i8 i8Var : list) {
                if (i8Var.C2() || s9.z(i8Var)) {
                    str2 = str4;
                } else {
                    if (com.tencent.mm.ui.chatting.gallery.n0.O(i8Var)) {
                        aw0.t2 t2VarS = com.tencent.mm.ui.chatting.gallery.m0.s(i8Var);
                        if (t2VarS != null) {
                            com.tencent.mm.sdk.platformtools.m2.j(str4, "[checkLegal] getStatus:%s", Integer.valueOf(t2VarS.f9972i));
                            if (t2VarS.f9987x == i17) {
                                String strF = t2VarS.f();
                                strCb = !w6.k(strF) ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), z17) : strF;
                                str2 = str4;
                            } else {
                                String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), z17);
                                String str5 = str4;
                                ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ma(strCb2, i8Var.getMsgId(), 3);
                                if (i8Var.J0() == 1 && (e74Var = t2VarS.H) != null && e74Var.f397992e) {
                                    try {
                                        String strS = w6.s(strCb2);
                                        if (!strS.endsWith("/")) {
                                            strS = strS.concat("/");
                                        }
                                        strCb = strS + w6.r(strCb2) + "_hd.mp4";
                                        boolean zK = w6.k(strCb);
                                        str2 = str5;
                                        try {
                                            com.tencent.mm.sdk.platformtools.m2.j(str2, "local capture video, hdFilePath: %s, exist: %s", strCb, Boolean.valueOf(zK));
                                            if (!zK) {
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            com.tencent.mm.sdk.platformtools.m2.e(str2, "try to get hd filePath error: %s", e.getMessage());
                                            strCb = strCb2;
                                            i16 = t2VarS != null ? i16 + 1 : i16 + 1;
                                            str4 = str2;
                                            z17 = false;
                                            i17 = -1;
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        str2 = str5;
                                    }
                                } else {
                                    str2 = str5;
                                }
                                strCb = strCb2;
                            }
                        } else {
                            str2 = str4;
                            strCb = null;
                        }
                        if (t2VarS != null || t2VarS.f9972i == 198 || (!w6.k(strCb))) {
                        }
                    } else {
                        str2 = str4;
                        com.tencent.mm.modelimage.e0 e0VarV = com.tencent.mm.ui.chatting.gallery.w1.v(i8Var);
                        if (e0VarV != null) {
                            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkLegal] getStatus:%s", Integer.valueOf(e0VarV.f66892q));
                        }
                        if (i8Var.getType() == 268435505) {
                            String strS2 = com.tencent.mm.ui.chatting.gallery.n0.s(i8Var);
                            Object[] objArr = new Object[2];
                            objArr[0] = Boolean.valueOf(x8.K0(strS2));
                            z7 z7VarA = z7.a(strS2 != null ? strS2 : "");
                            String str6 = z7VarA.f199965f;
                            if (str6 != null) {
                                String strK = e8.k(str6, false, false);
                                if (!str6.equals(strK)) {
                                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                }
                            }
                            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                            objArr[1] = Boolean.valueOf(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b));
                            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkLegal] is appmsg! null?%s,exists:%s", objArr);
                            if (!w6.k(strS2)) {
                            }
                        } else {
                            if (e0VarV != null) {
                                r66 = 0;
                                strX = com.tencent.mm.ui.chatting.gallery.w1.x(i8Var, e0VarV, false);
                            } else {
                                r66 = 0;
                                strX = null;
                            }
                            Object[] objArr2 = new Object[2];
                            objArr2[r66] = Boolean.valueOf(x8.K0(strX));
                            z7 z7VarA2 = z7.a(strX != null ? strX : "");
                            String str7 = z7VarA2.f199965f;
                            if (str7 != null) {
                                String strK2 = e8.k(str7, r66, r66);
                                if (!str7.equals(strK2)) {
                                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                                }
                            }
                            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                            objArr2[1] = Boolean.valueOf(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b));
                            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkLegal] null?%s,exists:%s", objArr2);
                            if (e0VarV == null || e0VarV.f66892q == -1 || (!w6.k(strX))) {
                            }
                        }
                    }
                    str4 = str2;
                    z17 = false;
                    i17 = -1;
                }
                str4 = str2;
                z17 = false;
                i17 = -1;
            }
            str = str4;
            com.tencent.mm.sdk.platformtools.m2.j(str, "[checkLegal] count:%s size:%s", Integer.valueOf(i16), Integer.valueOf(list.size()));
        }
        int size = list.size();
        q3 q3Var = u1Var.f190025q;
        if (size == i16) {
            q3Var.post(new u0(this));
            return;
        }
        u1Var.f190026r = i16 > 0;
        LinkedList<i8> linkedList2 = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i0Var = b25.i0.f11408a;
            context = u1Var.f190017f;
            if (!zHasNext) {
                break;
            }
            i8 i8Var2 = (i8) it.next();
            if (!s9.z(i8Var2)) {
                if (com.tencent.mm.ui.chatting.gallery.n0.K(i8Var2)) {
                    if (com.tencent.mm.ui.chatting.gallery.w1.v(i8Var2).k()) {
                        u1Var.f190024p--;
                        com.tencent.mm.ui.chatting.gallery.n0.j(context, i8Var2, false);
                    } else {
                        linkedList2.add(i8Var2);
                    }
                } else if (i8Var2.getType() == 268435505) {
                    if (!x8.K0(com.tencent.mm.ui.chatting.gallery.n0.s(i8Var2))) {
                        z7 z7VarA3 = z7.a(com.tencent.mm.ui.chatting.gallery.n0.s(i8Var2));
                        String str8 = z7VarA3.f199965f;
                        if (str8 != null) {
                            String strK3 = e8.k(str8, false, false);
                            if (!str8.equals(strK3)) {
                                z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                            }
                        }
                        com.tencent.mm.vfs.z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA3, null);
                        if (!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b)) {
                            u1Var.f190024p--;
                            com.tencent.mm.ui.chatting.gallery.n0.j(context, i8Var2, false);
                        }
                    }
                    linkedList2.add(i8Var2);
                } else if (com.tencent.mm.ui.chatting.gallery.n0.L(i8Var2)) {
                    com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.ui.chatting.gallery.w1.v(i8Var2);
                    if (e0VarV2.k()) {
                        b25.w wVar = (b25.w) i0Var.a(i8Var2, e0VarV2);
                        if (w6.k(wVar.e().c()) && w6.k(wVar.a().f208200c)) {
                            u1Var.f190024p--;
                            com.tencent.mm.ui.chatting.gallery.n0.j(context, i8Var2, false);
                        }
                    }
                    linkedList2.add(i8Var2);
                }
            }
        }
        LinkedList<i8> linkedList3 = new LinkedList();
        for (i8 i8Var3 : list) {
            if (!s9.z(i8Var3) && com.tencent.mm.ui.chatting.gallery.n0.O(i8Var3)) {
                if (com.tencent.mm.ui.chatting.gallery.m0.s(i8Var3).i()) {
                    u1Var.f190024p--;
                    com.tencent.mm.ui.chatting.gallery.n0.l(context, i8Var3, false);
                } else {
                    linkedList3.add(i8Var3);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[innerHandleSave] needDownloadImageList size:%s needDownloadVideoList:%s", Integer.valueOf(linkedList2.size()), Integer.valueOf(linkedList3.size()));
        u1Var.f190024p = linkedList2.size() + linkedList3.size();
        if (!w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) && u1Var.f190024p == list.size()) {
            q3Var.post(new v0(this));
            return;
        }
        for (i8 i8Var4 : linkedList2) {
            com.tencent.mm.modelimage.e0 e0VarV3 = com.tencent.mm.ui.chatting.gallery.w1.v(i8Var4);
            Object[] objArr3 = new Object[2];
            objArr3[0] = Boolean.valueOf(i8Var4 == null ? r112 : false);
            objArr3[r112] = Boolean.valueOf(e0VarV3 == null ? r112 : false);
            com.tencent.mm.sdk.platformtools.m2.e(str, "[downloadImg] %s %s ", objArr3);
            if (i8Var4 == null) {
                str3 = str;
                z16 = r112;
                linkedList = linkedList3;
            } else if (com.tencent.mm.ui.chatting.gallery.n0.L(i8Var4)) {
                b1 b1Var = new b1(u1Var, i8Var4);
                kotlin.jvm.internal.o.g(context, "context");
                if (e0VarV3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("C2CLiveExporter", "download check failed, msg null or imgInfo null ", null);
                    b1Var.a();
                } else {
                    b25.w wVar2 = (b25.w) i0Var.a(i8Var4, e0VarV3);
                    if (context instanceof AppCompatActivity) {
                        new b25.h0((AppCompatActivity) context).U3(wVar2, new b25.b(wVar2.getId(), b1Var));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("C2CLiveExporter", "download check  failed, context is not AppCompatActivity ", null);
                        b1Var.a();
                    }
                }
                str3 = str;
                z16 = r112;
                linkedList = linkedList3;
            } else {
                if (i8Var4.getType() == 268435505) {
                    com.tencent.mm.pluginsdk.model.app.t0.d(i8Var4, new e1(u1Var, i8Var4));
                } else if (e0VarV3 != null) {
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    linkedList = linkedList3;
                    String str9 = str;
                    z16 = r112;
                    if (com.tencent.mm.modelimage.c2.ga().b(e0VarV3.f66876a, p53.k1.a(i8Var4), 0, -1, -1, u1Var, 0, true) == -2) {
                        str3 = str9;
                        com.tencent.mm.sdk.platformtools.m2.s(str3, "[downloadImg] this img has download! %s", e0VarV3.f66880e);
                        u1Var.f190024p--;
                        com.tencent.mm.ui.chatting.gallery.n0.j(context, i8Var4, false);
                    } else {
                        str3 = str9;
                    }
                }
                str3 = str;
                z16 = r112;
                linkedList = linkedList3;
            }
            str = str3;
            linkedList3 = linkedList;
            r112 = z16;
        }
        String str10 = str;
        for (i8 i8Var5 : linkedList3) {
            aw0.t2 t2VarS2 = com.tencent.mm.ui.chatting.gallery.m0.s(i8Var5);
            if (t2VarS2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str10, "[saveVideo] info == null", null);
            } else {
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().b(u1Var, Looper.getMainLooper());
                if (t2VarS2.j()) {
                    com.tencent.mm.sdk.platformtools.m2.j(str10, "start complete online video", null);
                    aw0.b3.L(i8Var5.I0());
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str10, "start complete offline video", null);
                    aw0.b3.G(i8Var5.I0(), 10);
                    aw0.b3.M(i8Var5.I0());
                }
            }
        }
        if (u1Var.f190026r) {
            q3Var.post(new w0(this));
        }
        if (!u1Var.e() || u1Var.f190026r) {
            return;
        }
        q3Var.post(new x0(this));
    }
}
