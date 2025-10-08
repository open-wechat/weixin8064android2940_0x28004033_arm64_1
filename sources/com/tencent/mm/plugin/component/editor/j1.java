package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import wq4.zk0;

/* loaded from: classes13.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f91157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91159f;

    public j1(EditorUI editorUI, String str, String str2) {
        this.f91159f = editorUI;
        this.f91157d = str;
        this.f91158e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f91157d;
        r6 r6Var = new r6(str);
        qp1.b bVar = new qp1.b();
        String str2 = this.f91158e;
        bVar.f338725s = x8.K0(str2) ? r6Var.getName() : str2;
        bVar.f338726t = pp1.b.d(r6Var.z());
        bVar.f338709l = vp1.d.q().k();
        bVar.f338713p = 5;
        bVar.f338714q = true;
        bVar.f338727u = up4.a.e(str, str2);
        bVar.f338712o = r6Var.z();
        bVar.f338697a = pp1.b.a(bVar.toString(), 18);
        zk0 zk0Var = new zk0();
        EditorUI editorUI = this.f91159f;
        editorUI.A = zk0Var;
        editorUI.A.k0(8);
        editorUI.A.h0(bVar.f338697a);
        editorUI.A.l0(bVar.f338727u);
        zk0 zk0Var2 = editorUI.A;
        bVar.f338711n = zk0Var2;
        bVar.f338715r = pp1.b.c(zk0Var2);
        vp1.d dVarQ = vp1.d.q();
        dVarQ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        if (dVarQ.e(arrayList)) {
            editorUI.X6();
        } else {
            w6.c(str, bVar.f338715r);
            vp1.d.q().r(bVar, editorUI.f91082n.c(), true, true, false, true, false);
        }
        editorUI.c7(true, 100L);
        editorUI.b7(1, 0L);
    }
}
