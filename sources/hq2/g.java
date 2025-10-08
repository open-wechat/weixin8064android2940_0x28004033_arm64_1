package hq2;

import bv4.n0;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a */
    public static final String f264343a = s0.h().concat("/fdv_");

    public static int a() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_face_flash_verify_waiting_time, 1500);
        m2.j("MicroMsg.FaceFlashManagerConfig", "getFaceWaitingTimeMs %d", Integer.valueOf(iSa));
        return iSa;
    }
}
