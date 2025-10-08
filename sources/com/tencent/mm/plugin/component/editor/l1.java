package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import vz1.p4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f91170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91171e;

    public l1(EditorUI editorUI, ArrayList arrayList) {
        this.f91171e = editorUI;
        this.f91170d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        EditorUI editorUI;
        int i16;
        int i17;
        int i18;
        int i19;
        ArrayList arrayList = new ArrayList();
        int i26 = 0;
        while (true) {
            ArrayList arrayList2 = this.f91170d;
            int size = arrayList2.size();
            String str = null;
            editorUI = this.f91171e;
            if (i26 >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i26);
            qp1.j jVar = new qp1.j();
            jVar.f338714q = true;
            jVar.f338713p = 2;
            jVar.f338709l = vp1.d.q().k();
            jVar.f338697a = pp1.b.a(jVar.toString(), 18);
            editorUI.A = new zk0();
            editorUI.A.k0(2);
            editorUI.A.h0(jVar.f338697a);
            zk0 zk0Var = editorUI.A;
            jVar.f338711n = zk0Var;
            String strC = pp1.b.c(zk0Var);
            rj.j jVar2 = t1.f91212a;
            if (x8.K0(strC)) {
                strC = p4.c() + "/" + (rj.k.g((str2 + System.currentTimeMillis()).getBytes()) + "_HD");
            }
            if (w6.k(strC)) {
                str = strC;
            } else {
                BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str2);
                if (optionsJ0 == null || (i16 = optionsJ0.outWidth) <= 0 || (i17 = optionsJ0.outHeight) <= 0) {
                    m2.e("MicroMsg.EditorUtil", "GetImageOptions Error", null);
                } else {
                    int i27 = i16 > 1280 ? 1280 : i16;
                    int i28 = i17 <= 1280 ? i17 : 1280;
                    if (i17 >= i16) {
                        int i29 = i27;
                        i27 = i28;
                        i28 = i29;
                    }
                    if (t2.d(str2) > 0) {
                        i19 = optionsJ0.outHeight;
                        i18 = optionsJ0.outWidth;
                    } else {
                        i18 = i28;
                        i19 = i27;
                    }
                    com.tencent.mm.sdk.platformtools.x.u(str2, i19, i18, Bitmap.CompressFormat.JPEG, 95, strC, true);
                    str = strC;
                }
            }
            jVar.f338708s = str;
            jVar.f338715r = t1.c(str, pp1.b.e(editorUI.A));
            jVar.f338712o = w6.l(jVar.f338708s);
            arrayList.add(jVar);
            i26++;
        }
        ProgressDialog progressDialog = editorUI.f91094z;
        if (progressDialog == null || !progressDialog.isShowing()) {
            m2.j("MicroMsg.EditorActivityUI", "user canceled", null);
            return;
        }
        if (vp1.d.q().e(arrayList)) {
            editorUI.X6();
        } else {
            vp1.d.q().s(arrayList, editorUI.f91082n.c(), true, true, false, true, false);
        }
        editorUI.c7(true, 100L);
        editorUI.b7(1, 0L);
    }
}
