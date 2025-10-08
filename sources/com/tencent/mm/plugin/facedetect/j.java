package com.tencent.mm.plugin.facedetect;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.expansions.i0;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class j implements a65.a {
    public static void b(j jVar, String str, String str2) {
        jVar.getClass();
        if (up4.a.b(str)) {
            jVar.d(str, str2);
        } else {
            m2.j("MicroMsg.TaskInitFace", "copy detect model file detector: %s", str);
            c(a3.f181960a, str2, str);
        }
    }

    public static void c(Context context, String str, String str2) {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).getClass();
        byte[] bArr = i0.f94206a;
        String str3 = z.f182616a;
        s0.d(context, str, str2);
    }

    @Override // a65.a
    public Object call(Object obj) {
        m2.j("MicroMsg.TaskInitFace", "[TaskInitFace init] do copy face model files", null);
        ot4.d.b(new i(this, new String[]{"net1_18.rpnmodel", "net1_18_bin.rpnproto", "net2_36.rpnmodel", "net2_36_bin.rpnproto"}, s0.h().concat("/"), new String[]{"align.rpdm", "align.stb", "align_bin.rpdc", "eye.rpdm", "eye_bin.rpdc"}, new String[]{"rotBasis.bin"}), "FaceReflectCopyModelFile");
        return null;
    }

    public final void d(String str, String str2) {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).getClass();
        byte[] bArr = i0.f94206a;
        String str3 = z.f182616a;
        String strQ = w6.q(str);
        String strQ2 = w6.q("assets:///" + str2);
        m2.j("MicroMsg.TaskInitFace", "localMD5 : " + strQ, null);
        m2.j("MicroMsg.TaskInitFace", "assetMD5 : " + strQ2, null);
        if (strQ == null || strQ.equals(strQ2)) {
            m2.j("MicroMsg.TaskInitFace", "SDPath:%s   exists ", str);
            return;
        }
        w6.h(str);
        m2.j("MicroMsg.TaskInitFace", str + " md5 is wrong", null);
        s0.d(a3.f181960a, str2, str);
    }
}
