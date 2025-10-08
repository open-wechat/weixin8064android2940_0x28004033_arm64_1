package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.u1;
import dv0.v1;
import java.util.List;
import nt0.b2;
import vz1.x3;
import wq4.zk0;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f91140d;

    /* renamed from: e */
    public final /* synthetic */ String f91141e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f91142f;

    /* renamed from: g */
    public final /* synthetic */ EditorFileUI f91143g;

    public h(EditorFileUI editorFileUI, List list, String str, Runnable runnable) {
        this.f91143g = editorFileUI;
        this.f91140d = list;
        this.f91141e = str;
        this.f91142f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strC = pp1.b.c(this.f91143g.f91049t);
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(strC);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXFileObject;
        zk0 zk0Var = this.f91143g.f91049t;
        wXMediaMessage.title = zk0Var.f416077d;
        wXMediaMessage.description = zk0Var.f416081f;
        wXMediaMessage.thumbData = x8.x1(pp1.b.e(zk0Var));
        for (String str : this.f91140d) {
            ((b12.z) ((x3) bv4.n0.c(x3.class))).getClass();
            com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, "", "", str, 3, null);
            if (!x8.K0(this.f91141e)) {
                if (v1.a(str)) {
                    dv0.t1 t1VarA = u1.a(str);
                    t1VarA.h(str);
                    t1VarA.e(this.f91141e);
                    t1VarA.i(b2.A(str));
                    t1VarA.b();
                } else {
                    dv0.t1 t1VarA2 = u1.a(str);
                    t1VarA2.h(str);
                    t1VarA2.e(this.f91141e);
                    t1VarA2.i(b2.A(str));
                    t1VarA2.f216435f = 0;
                    t1VarA2.f216438i = 4;
                    t1VarA2.a().a();
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new g(this));
        com.tencent.mm.sdk.platformtools.x3.h(this.f91142f);
    }

    public String toString() {
        return super.toString() + "|onActivityResult2";
    }
}
