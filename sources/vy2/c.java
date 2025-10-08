package vy2;

import android.os.Looper;
import com.tencent.mm.plugin.ipcall.j;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import cz2.f;
import java.util.LinkedList;
import nd4.d0;
import ty2.g;
import wq4.ac5;
import wq4.bc5;
import wq4.eq6;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: c */
    public boolean f387174c = false;

    /* renamed from: d */
    public boolean f387175d = false;

    /* renamed from: e */
    public boolean f387176e = false;

    /* renamed from: f */
    public b f387177f = null;

    /* renamed from: b */
    public q3 f387173b = new a(this, Looper.getMainLooper());

    /* renamed from: a */
    public final v2protocal f387172a = new v2protocal(this.f387173b);

    public void a() {
        if (this.f387174c) {
            return;
        }
        m2.j("MicroMsg.IPCallEngineManager", "requestChannelConnect", null);
        g gVar = r.Ka().f134028u;
        if (gVar != null) {
            LinkedList linkedList = gVar.B;
            if (linkedList != null) {
                f.g(linkedList);
                f.g(gVar.C);
                eq6 eq6Var = new eq6();
                eq6Var.f398409d = 0;
                eq6Var.f398410e = 0;
                eq6Var.f398411f = 0;
                eq6Var.f398412g = "";
                eq6Var.f398413h = "";
            }
            v2protocal v2protocalVar = this.f387172a;
            v2protocalVar.f166856y = gVar.f368086w;
            v2protocalVar.f166807h1 = gVar.f368089z;
            com.tencent.mm.protobuf.g gVar2 = gVar.A;
            if (gVar2 != null) {
                v2protocalVar.f166810i1 = gVar2.g();
            }
            com.tencent.mm.protobuf.g gVar3 = gVar.f368087x;
            if (gVar3 != null) {
                v2protocalVar.f166859z = gVar3.g();
            }
            int i16 = gVar.f368064a;
            v2protocalVar.f166832q = i16;
            long j16 = gVar.f368065b;
            v2protocalVar.f166841t = j16;
            int i17 = gVar.f368074k;
            v2protocalVar.f166838s = i17;
            int i18 = gVar.f368084u;
            v2protocalVar.C = i18;
            int i19 = gVar.f368085v;
            v2protocalVar.B = i19;
            int i26 = gVar.D;
            v2protocalVar.D = i26;
            byte[] bArr = v2protocalVar.f166859z;
            int configInfo = v2protocalVar.setConfigInfo(v2protocalVar.f166829p, i16, i17, 0, j16, v2protocalVar.field_peerId, 1, i19, i18, v2protocalVar.f166856y, bArr == null ? 0 : bArr.length, bArr, i26, 0, 0, v2protocalVar.f166807h1, v2protocalVar.f166810i1, 255, 0, 0L, 0, null, 0, null, 0, 0, 0, 0, "", "", "");
            if (configInfo == 0) {
                ac5 ac5Var = new ac5();
                ac5Var.f394633d = 0;
                ac5Var.f394634e = "";
                ac5Var.f394635f = "";
                ac5Var.f394636g = 4;
                ac5Var.f394637h = 4;
                ac5Var.f394638i = 2;
                ac5Var.f394639m = f.g(gVar.B);
                ac5Var.f394640n = f.g(gVar.C);
                bc5 bc5Var = new bc5();
                bc5Var.f395451d = 1;
                LinkedList linkedList2 = new LinkedList();
                bc5Var.f395452e = linkedList2;
                linkedList2.add(ac5Var);
                try {
                    v2protocalVar.f166861z1 = bc5Var.toByteArray();
                } catch (Exception unused) {
                    m2.e("MicroMsg.IPCallEngineManager", "relay conn info to byte array fail..", null);
                }
                byte[] bArr2 = v2protocalVar.f166861z1;
                if (bArr2 == null) {
                    d0.b("MicroMsg.IPCallEngineManager", "relay conns buf null");
                    b bVar = this.f387177f;
                    if (bVar != null) {
                        ((j) bVar).i(21);
                    }
                } else {
                    int iAddNewRelayConns = v2protocalVar.AddNewRelayConns(bArr2, bArr2.length, 0, false);
                    if (iAddNewRelayConns < 0) {
                        d0.b("MicroMsg.IPCallEngineManager", "add relayconns err:" + iAddNewRelayConns);
                        b bVar2 = this.f387177f;
                        if (bVar2 != null) {
                            ((j) bVar2).i(21);
                        }
                    }
                }
            } else if (configInfo < 0) {
                m2.e("MicroMsg.IPCallEngineManager", "setConfigInfo failed, ret: %d", Integer.valueOf(configInfo));
                b bVar3 = this.f387177f;
                if (bVar3 != null) {
                    ((j) bVar3).i(21);
                }
            }
            this.f387174c = true;
        }
    }

    public void b(int i16) {
        int iSetDTMFPayload;
        if (this.f387175d && (iSetDTMFPayload = this.f387172a.SetDTMFPayload(i16)) < 0) {
            m2.j("MicroMsg.IPCallEngineManager", "setDtmfPayloadType failed, ret: %d", Integer.valueOf(iSetDTMFPayload));
        }
    }
}
