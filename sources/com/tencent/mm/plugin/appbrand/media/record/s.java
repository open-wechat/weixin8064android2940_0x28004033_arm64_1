package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Looper;
import com.tencent.mm.autogen.events.OperateRecordEvent;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wn;

/* loaded from: classes15.dex */
public class s implements y91.d {

    /* renamed from: a */
    public final /* synthetic */ a0 f80903a;

    public s(a0 a0Var) {
        this.f80903a = a0Var;
    }

    @Override // y91.d
    public void a(byte[] bArr, int i16, boolean z16) {
        a0 a0Var = this.f80903a;
        a0Var.getClass();
        m2.j("MicroMsg.Record.AudioRecordMgr", "onFrameRecorded  buffSize:%d, isLastFrameL:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214478c = "frameRecorded";
        RecordParam recordParam = a0Var.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        wnVar.f214476a = 5;
        byte[] bArr2 = new byte[i16];
        System.arraycopy(bArr, 0, bArr2, 0, i16);
        wnVar.f214481f = bArr2;
        wnVar.f214482g = z16;
        operateRecordEvent.b(Looper.getMainLooper());
    }
}
