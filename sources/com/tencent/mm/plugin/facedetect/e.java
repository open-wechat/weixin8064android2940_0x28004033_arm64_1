package com.tencent.mm.plugin.facedetect;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import e65.q;
import e65.u;
import tn.n;

@cv4.b
/* loaded from: classes8.dex */
public class e extends w {
    public static boolean aa() {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).aa();
        return true;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        m2.j("MicroMsg.PluginFace", "hy: starting execute.", null);
        ((q) ((q) u.d()).i(new j())).p(new f(this));
        if (a3.q() && n.f365950a.c()) {
            n.f365954e = new e$$a();
        }
    }
}
