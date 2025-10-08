package com.tencent.mm.plugin.record.ui;

import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.List;
import nt0.n8;
import wq4.zk0;

/* loaded from: classes7.dex */
public class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f146222d;

    /* renamed from: e */
    public final /* synthetic */ String f146223e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f146224f;

    /* renamed from: g */
    public final /* synthetic */ RecordMsgFileUI f146225g;

    public l1(RecordMsgFileUI recordMsgFileUI, List list, String str, Runnable runnable) {
        this.f146225g = recordMsgFileUI;
        this.f146222d = list;
        this.f146223e = str;
        this.f146224f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RecordMsgFileUI recordMsgFileUI = this.f146225g;
        r6 r6Var = new r6(oh3.g2.t(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1));
        for (String str : this.f146222d) {
            if (r6Var.m()) {
                String strL6 = recordMsgFileUI.L6();
                r6Var.o();
                if (recordMsgFileUI.K6() == 15) {
                    p53.z0 z0VarA = p53.s1.a();
                    AppCompatActivity context = recordMsgFileUI.getContext();
                    String strO = r6Var.o();
                    zk0 zk0Var = recordMsgFileUI.f146080w;
                    ((u5) z0VarA).Na(context, str, strO, strL6, 62, zk0Var.f416120y, false, false, "", zk0Var.f416086h2);
                } else {
                    p53.z0 z0VarA2 = p53.s1.a();
                    AppCompatActivity context2 = recordMsgFileUI.getContext();
                    String strO2 = r6Var.o();
                    zk0 zk0Var2 = recordMsgFileUI.f146080w;
                    ((u5) z0VarA2).Na(context2, str, strO2, strL6, 1, zk0Var2.f416120y, false, false, "", zk0Var2.f416086h2);
                }
            } else {
                String str2 = recordMsgFileUI.f146080w.A;
                if (!x8.K0(str2)) {
                    WXVideoObject wXVideoObject = new WXVideoObject();
                    wXVideoObject.videoUrl = str2;
                    WXMediaMessage wXMediaMessage = new WXMediaMessage(wXVideoObject);
                    String str3 = recordMsgFileUI.f146080w.f416077d;
                    String string = recordMsgFileUI.getContext().getResources().getString(R.string.cdy);
                    if (str3 == null) {
                        str3 = string;
                    }
                    wXMediaMessage.mediaObject = wXVideoObject;
                    wXMediaMessage.title = str3;
                    zk0 zk0Var3 = recordMsgFileUI.f146080w;
                    wXMediaMessage.description = zk0Var3.f416081f;
                    byte[] bArrX1 = x8.x1(oh3.g2.H(zk0Var3, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1));
                    wXMediaMessage.thumbData = bArrX1;
                    if (bArrX1 == null) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(n8.b().f());
                        sb6.append("web/");
                        String str4 = recordMsgFileUI.f146080w.G;
                        if (str4 == null) {
                            str4 = "";
                        }
                        sb6.append(rj.k.g(str4.getBytes()));
                        wXMediaMessage.thumbData = x8.x1(sb6.toString());
                    }
                    com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, "", "", str, 3, null);
                }
            }
            ((u5) p53.s1.a()).ma(this.f146223e, str);
        }
        recordMsgFileUI.S6(2, 7);
        x3.h(this.f146224f);
    }

    public String toString() {
        return super.toString() + "|onActivityResult1";
    }
}
