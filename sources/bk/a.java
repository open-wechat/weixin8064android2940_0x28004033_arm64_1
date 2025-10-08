package bk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.eu3;
import wq4.mu3;
import wq4.yk5;
import wq4.zk5;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f16560d;

    /* renamed from: e, reason: collision with root package name */
    public final o f16561e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f16562f;

    /* renamed from: g, reason: collision with root package name */
    public final long f16563g = System.currentTimeMillis();

    public a(Context context, String str, int i16, Bundle bundle) {
        mu3 mu3Var;
        this.f16562f = context;
        l lVar = new l();
        lVar.f66577d = 4790;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/mmgettagjump";
        lVar.f66574a = new yk5();
        lVar.f66575b = new zk5();
        o oVarA = lVar.a();
        this.f16561e = oVarA;
        yk5 yk5Var = (yk5) oVarA.f66620a.f66594a;
        yk5Var.f415300e = str;
        yk5Var.f415299d = i16;
        if (bundle == null) {
            mu3Var = null;
        } else {
            mu3Var = new mu3();
            int i17 = bundle.getInt("biz_type");
            eu3 eu3Var = new eu3();
            eu3Var.f398516d = "biz_type";
            eu3Var.f398517e = String.valueOf(i17);
            LinkedList linkedList = mu3Var.f405168d;
            if (linkedList != null) {
                linkedList.add(eu3Var);
            }
            String string = bundle.getString("msg_svr_id");
            if (string != null) {
                eu3 eu3Var2 = new eu3();
                eu3Var2.f398516d = "msg_svr_id";
                eu3Var2.f398517e = string;
                if (linkedList != null) {
                    linkedList.add(eu3Var2);
                }
            }
            int i18 = bundle.getInt("pay_channel");
            eu3 eu3Var3 = new eu3();
            eu3Var3.f398516d = "pay_channel";
            eu3Var3.f398517e = String.valueOf(i18);
            if (linkedList != null) {
                linkedList.add(eu3Var3);
            }
            String string2 = bundle.getString("chat_username");
            if (string2 != null) {
                eu3 eu3Var4 = new eu3();
                eu3Var4.f398516d = "chat_username";
                eu3Var4.f398517e = string2;
                if (linkedList != null) {
                    linkedList.add(eu3Var4);
                }
            }
            String string3 = bundle.getString("sender_username");
            if (string3 != null) {
                eu3 eu3Var5 = new eu3();
                eu3Var5.f398516d = "sender_username";
                eu3Var5.f398517e = string3;
                if (linkedList != null) {
                    linkedList.add(eu3Var5);
                }
            }
            int i19 = bundle.getInt("chat_type");
            eu3 eu3Var6 = new eu3();
            eu3Var6.f398516d = "chat_type";
            eu3Var6.f398517e = String.valueOf(i19);
            if (linkedList != null) {
                linkedList.add(eu3Var6);
            }
            int i26 = bundle.getInt("send_type");
            eu3 eu3Var7 = new eu3();
            eu3Var7.f398516d = "send_type";
            eu3Var7.f398517e = String.valueOf(i26);
            if (linkedList != null) {
                linkedList.add(eu3Var7);
            }
        }
        yk5Var.f415301f = mu3Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f16560d = u0Var;
        return dispatch(sVar, this.f16561e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4790;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneGetTagJump", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f16563g));
        this.f16560d.onSceneEnd(i17, i18, str, this);
    }
}
