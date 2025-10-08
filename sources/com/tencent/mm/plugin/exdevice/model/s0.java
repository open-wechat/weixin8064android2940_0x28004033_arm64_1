package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.storage.i8;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import wq4.r44;
import wq4.s44;
import wq4.t44;
import wq4.x44;

/* loaded from: classes10.dex */
public class s0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ z0 f93514d;

    public s0(z0 z0Var) {
        this.f93514d = z0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "getCdnAuthInfo mediaId = " + str, null);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        z0 z0Var = this.f93514d;
        String str2 = z0Var.f93588t;
        boolean z17 = z0Var.f93584p;
        if (fVar != null) {
            try {
                int i17 = (int) ((fVar.field_finishedLength / fVar.field_toltalLength) * 100.0f);
                if (i17 >= 100) {
                    i17 = 99;
                }
                Iterator it = z0Var.f93586r.keySet().iterator();
                while (it.hasNext()) {
                    p.k((String) it.next(), i17);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "cdnCallback Exception %s", e16);
            }
        }
        if (gVar != null && z0Var.f93584p) {
            z0Var.f93578g = false;
            s44 s44Var = new s44();
            z0Var.b(s44Var, z0Var.f93579h, z0Var.f93580i);
            z0Var.f93584p = false;
            i8 i8VarCh = sn0.g0.ch(z0Var.f93580i, z0Var.f93579h);
            if (p.h(i8VarCh).booleanValue() || p.f(i8VarCh).booleanValue()) {
                t44 t44Var = s44Var.f409591g;
                t44Var.f410471i = gVar.field_aesKey;
                t44Var.f410473n = z0Var.f93590v + "";
                t44 t44Var2 = s44Var.f409591g;
                t44Var2.f410470h = gVar.field_fileId;
                String str3 = gVar.field_fileUrl;
                t44Var2.f410472m = str3;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "image_msg.url:[%s]", str3);
            } else if (p.g(i8VarCh).booleanValue()) {
                r44 r44Var = s44Var.f409592h;
                r44Var.f408735i = gVar.field_aesKey;
                r44Var.f408734h = gVar.field_fileId;
                String str4 = gVar.field_fileUrl;
                r44Var.f408736m = str4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "file_msg.url:[%s]", str4);
            } else if (p.i(i8VarCh).booleanValue()) {
                x44 x44Var = s44Var.f409594m;
                String str5 = gVar.field_fileUrl;
                x44Var.f414000g = str5;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "video_msg.url:[%s]", str5);
            }
            z0Var.f93587s = s44Var;
            for (String str6 : z0Var.f93586r.keySet()) {
                NetworkDeviceInfo networkDeviceInfo = (NetworkDeviceInfo) z0Var.f93586r.get(str6);
                if (networkDeviceInfo != null && !networkDeviceInfo.f62751o) {
                    rg0.j1.n().f345592b.g(new g2(s44Var, networkDeviceInfo.f62744e, str6, 1));
                }
            }
            z0Var.f93586r.clear();
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "decodePrepareResponse ", null);
        return bArr;
    }
}
