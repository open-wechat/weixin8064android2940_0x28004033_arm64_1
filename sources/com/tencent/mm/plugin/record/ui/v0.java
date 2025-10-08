package com.tencent.mm.plugin.record.ui;

import b45.u5;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.zk0;

/* loaded from: classes7.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f146273d;

    /* renamed from: e */
    public final /* synthetic */ String f146274e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f146275f;

    /* renamed from: g */
    public final /* synthetic */ RecordMsgFileUI f146276g;

    public v0(RecordMsgFileUI recordMsgFileUI, List list, String str, Runnable runnable) {
        this.f146276g = recordMsgFileUI;
        this.f146273d = list;
        this.f146274e = str;
        this.f146275f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecordMsgFileUI recordMsgFileUI = this.f146276g;
        String strT = oh3.g2.t(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1);
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(strT);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXFileObject;
        zk0 zk0Var = recordMsgFileUI.f146080w;
        wXMediaMessage.title = zk0Var.f416077d;
        wXMediaMessage.description = zk0Var.f416081f;
        wXMediaMessage.thumbData = x8.x1(oh3.g2.H(zk0Var, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1));
        for (String str : this.f146273d) {
            com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, "", "", str, 3, null);
            ((u5) p53.s1.a()).ma(this.f146274e, str);
        }
        x3.h(this.f146275f);
    }

    public String toString() {
        return super.toString() + "|onActivityResult2";
    }
}
