package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import nt0.kc;
import wq4.a85;
import wq4.ox6;
import wq4.y96;

/* loaded from: classes8.dex */
public class g implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ox6 f165216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f165217e;

    public g(j jVar, ox6 ox6Var, String str) {
        this.f165216d = ox6Var;
        this.f165217e = str;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "TopStory.CacheHomeData";
    }

    @Override // java.lang.Runnable
    public void run() {
        y96 y96Var = new y96();
        ox6 ox6Var = this.f165216d;
        y96Var.f415021h = ox6Var.f406879h.f394532f;
        y96Var.f415018e = kc.c();
        a85 a85Var = ox6Var.f406879h;
        y96Var.f415019f = a85Var.f394530d;
        y96Var.f415020g = a85Var.f394531e;
        y96Var.f415017d = this.f165217e;
        y96Var.f415022i = a85Var.f394533g;
        ((o94.p) bv4.n0.c(o94.p.class)).aa().f165065f.put(Integer.valueOf(y96Var.f415021h), y96Var);
        try {
            byte[] byteArray = y96Var.toByteArray();
            z7 z7VarA = z7.a(h94.b0.g());
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            w6.S(h94.b0.g() + y96Var.f415021h, byteArray);
            m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "putHomeDataCache write data key: %d length: %d", Integer.valueOf(y96Var.f415021h), Integer.valueOf(byteArray.length));
        } catch (IOException e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewMgr", e16, "putHomeDataCache ", new Object[0]);
        }
        ((o94.p) bv4.n0.c(o94.p.class)).aa().d(y96Var.f415021h, "");
    }
}
