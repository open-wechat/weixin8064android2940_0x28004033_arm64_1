package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import wq4.r44;
import wq4.s44;
import wq4.xn3;

/* loaded from: classes10.dex */
public final class f implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ k f93339d;

    public f(k kVar) {
        this.f93339d = kVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "getCdnAuthInfo mediaId = ".concat(mediaId), null);
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        k kVar = this.f93339d;
        String str = kVar.f93402d;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ExDeviceSendIotLogic", "cdnCallback Exception %s", e16);
        }
        if (i16 != 0) {
            kVar.f93407i = false;
            ((rd5.t0) rd5.t0.f344539d).h(new d(this.f93339d), "ExDeviceSendIotLogic");
            return 0;
        }
        if (fVar != null) {
            int i17 = (int) ((fVar.field_finishedLength / fVar.field_toltalLength) * 100);
            if (i17 >= 100) {
                i17 = 99;
            }
            Iterator it = kVar.f93405g.keySet().iterator();
            while (it.hasNext()) {
                p.k((String) it.next(), i17);
            }
        }
        if (gVar != null) {
            s44 s44Var = new s44();
            sn0.f0 f0Var = sn0.g0.U0;
            k kVar2 = this.f93339d;
            i8 i8VarN = f0Var.n(kVar2.f93400b, kVar2.f93399a);
            zv1.d dVar = new zv1.d();
            dVar.field_fileid = gVar.field_fileId;
            dVar.field_fileUrl = gVar.field_fileUrl;
            dVar.field_fileThumbUrl = gVar.field_thumbUrl;
            dVar.field_aeskey = gVar.field_aesKey;
            dVar.field_msgid = this.f93339d.f93399a;
            dVar.field_md5 = gVar.field_filemd5;
            dVar.field_size = (int) gVar.field_fileLength;
            dVar.field_talker = i8VarN != null ? i8VarN.V0() : null;
            if (this.f93339d.f93403e == null) {
                com.tencent.mm.sdk.platformtools.m2.e("ExDeviceSendIotLogic", "no cdn type", null);
            }
            Integer num = this.f93339d.f93403e;
            if (num != null) {
                dVar.field_cdnType = num.intValue();
                int length = zv1.d.D.f264825a.length;
                l3.Ca().replace(dVar);
                dm.l lVar = (dm.l) this.f93339d.f93409k.get(mediaId);
                k kVar3 = this.f93339d;
                p.b(s44Var, lVar, kVar3.f93399a, kVar3.f93400b, "");
                com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "cdn uploaded md5 " + gVar.field_filemd5 + " size " + gVar.field_fileLength, null);
                r44 r44Var = s44Var.f409592h;
                if (r44Var != null) {
                    xn3 xn3Var = r44Var.f408739p;
                    com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "deviceMsg.fileMsg key:" + xn3Var.f414494f + ", nonce: " + xn3Var.f414495g + ", tag: " + xn3Var.f414496h, null);
                }
                w6.h(lVar != null ? lVar.field_fullpath : null);
                w6.h(lVar != null ? lVar.field_thumbpath : null);
                k kVar4 = this.f93339d;
                kVar4.f93406h = s44Var;
                kVar4.f93404f = 2;
                kVar4.f93407i = false;
                ((rd5.t0) rd5.t0.f344539d).h(new e(this.f93339d), "ExDeviceSendIotLogic");
            }
            return 0;
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "decodePrepareResponse ", null);
        return inbuf;
    }
}
