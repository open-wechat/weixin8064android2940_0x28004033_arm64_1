package ho0;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.nio.ByteBuffer;
import java.util.HashMap;
import os0.s2;
import zj0.s0;

/* loaded from: classes12.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f263540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ go0.k f263541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f263542f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f263543g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f263544h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f263545i;

    public j(String str, go0.k kVar, s0 s0Var, String str2, k kVar2, String str3) {
        this.f263540d = str;
        this.f263541e = kVar;
        this.f263542f = s0Var;
        this.f263543g = str2;
        this.f263544h = kVar2;
        this.f263545i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ByteBuffer byteBufferD = do0.a.d(new r6(this.f263540d));
        go0.k kVar = this.f263541e;
        int iCapacity = byteBufferD.capacity();
        kotlin.jvm.internal.o.g(kVar, "<this>");
        HashMap map = new HashMap();
        map.put("vr_domain", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        map.put("max_result_count", "1");
        map.put(AppMeasurement.Param.TIMESTAMP, String.valueOf(System.nanoTime()));
        map.put(TPReportKeys.Common.COMMON_SEQ, "0");
        map.put("len", String.valueOf(iCapacity));
        map.put("samples_per_sec", String.valueOf(kVar.f254777b));
        map.put("bits_per_sample", "16");
        map.put("voice_file_type", "1");
        map.put("voice_encode_type", "6");
        map.put("result_type", "1");
        map.put("end", "1");
        map.put("cont_res", "1");
        map.put("stable_results", "1");
        map.toString();
        s0 s0Var = this.f263542f;
        String voiceID = this.f263543g;
        kotlin.jvm.internal.o.f(voiceID, "$voiceID");
        k kVar2 = this.f263544h;
        MJILinkAppRequest iLinkAppRequest = kVar2.f263549c;
        i iVar = new i(kVar2, this.f263545i, this.f263543g);
        s2 s2Var = (s2) s0Var;
        s2Var.getClass();
        kotlin.jvm.internal.o.g(iLinkAppRequest, "iLinkAppRequest");
        synchronized (s2Var) {
            if (s2Var.f322031b) {
                return;
            }
            s2Var.f322030a.f(byteBufferD, map, voiceID, iLinkAppRequest, "getfullspeechrecognition", iVar);
        }
    }
}
