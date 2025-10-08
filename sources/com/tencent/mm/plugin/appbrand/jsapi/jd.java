package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import com.tencent.mm.sendtowework.ImgData;

/* loaded from: classes6.dex */
public class jd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f76553d;

    /* renamed from: e */
    public final /* synthetic */ kd f76554e;

    public jd(kd kdVar, String str) {
        this.f76554e = kdVar;
        this.f76553d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        String str = this.f76553d;
        intent.putExtra("Retr_File_Name", str);
        intent.putExtra("Retr_Compress_Type", 0);
        intent.putExtra("Retr_Msg_Type", 0);
        intent.putExtra("from_scene_forward_to_wework", 6);
        intent.putExtra("content_type_forward_to_wework", 2);
        intent.putExtra("Select_Data_Send_To_WeWork", new ImgData(str));
        oq4.l.u(this.f76554e.f76565a.f78794c.getF139119d(), ".ui.transmit.MsgRetransmitUI", intent, null);
    }
}
