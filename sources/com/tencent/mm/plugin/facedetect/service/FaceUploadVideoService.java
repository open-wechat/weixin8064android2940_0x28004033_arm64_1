package com.tencent.mm.plugin.facedetect.service;

import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMService;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dm.l;
import jz1.c0;
import jz1.d0;
import jz1.x;
import lq2.c;
import mz1.k;
import rg0.j1;
import xv.z;

/* loaded from: classes13.dex */
public class FaceUploadVideoService extends MMService implements u0 {

    /* renamed from: i, reason: collision with root package name */
    public int f94513i = -1;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.FaceUploadVideoService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        return null;
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) {
        if (intent == null) {
            m2.e("MicroMsg.FaceUploadVideoService", "hy: null intent called to FaceUploadVideoService! Stub", null);
            super.g(null, i16, i17);
            return 0;
        }
        String stringExtra = intent.getStringExtra("key_video_file_name");
        long longExtra = intent.getLongExtra("k_bio_id", -1L);
        String stringExtra2 = intent.getStringExtra("key_app_id");
        this.f94513i = intent.getIntExtra("key_face_type", -1);
        m2.j("MicroMsg.FaceUploadVideoService", "hy: start uploading %s", stringExtra);
        if (x8.K0(stringExtra)) {
            m2.s("MicroMsg.FaceUploadVideoService", "hy: null file name", null);
            c.i(this.f94513i, -2, "null file name");
            super.g(intent, i16, i17);
            return 0;
        }
        z7 z7VarA = z7.a(stringExtra);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.s("MicroMsg.FaceUploadVideoService", "hy: file not exist", null);
            c.i(this.f94513i, -3, "file not exist");
            super.g(intent, i16, i17);
            return 0;
        }
        if (longExtra == -1 && x8.K0(stringExtra2)) {
            m2.s("MicroMsg.FaceUploadVideoService", "hy: bioId or app id null", null);
            c.i(this.f94513i, -4, "bioId or app id null");
            w6.h(stringExtra);
            super.g(intent, i16, i17);
            return 0;
        }
        l lVar = new l();
        lVar.f214947d = "task_FaceUploadVideoService";
        lVar.field_mediaId = s0.f(stringExtra);
        lVar.field_fullpath = stringExtra;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 0;
        lVar.field_bzScene = 0;
        lVar.field_largesvideo = 0;
        int intExtra = intent.getIntExtra("key_video_upload_type", 0);
        lVar.f214949f = new k(this, intent);
        if (intExtra == 1) {
            lVar.f214949f = new mz1.l(this, intent);
        }
        if (!((wv.l) ((z) n0.c(z.class))).fa(lVar)) {
            m2.e("MicroMsg.FaceUploadVideoService", "hy: video task info failed. clientid:%s", lVar.field_mediaId);
            c.i(this.f94513i, -5, "add task fail");
            w6.h(stringExtra);
            FaceDetectReporter.d(longExtra, 1, 10086);
        }
        super.g(intent, i16, i17);
        return 0;
    }

    public final void j(String str, boolean z16) {
        g0.INSTANCE.idkeyStat(917L, z16 ? 25L : 26L, 1L, false);
        w6.h(str);
        stopSelf();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var == null) {
            return;
        }
        boolean z16 = i17 == 0;
        m2.j("MicroMsg.FaceUploadVideoService", "bind video errType: %d, errCode: %d, errMsg: %s, requestType: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var instanceof x) {
            j1.d().s(1197, this);
            j(((x) n1Var).f284887f, z16);
        }
        if (n1Var instanceof c0) {
            j1.d().s(21081, this);
            j(((c0) n1Var).f284829f, z16);
        }
        if (n1Var instanceof d0) {
            j1.d().s(12106, this);
            j(((d0) n1Var).f284833h, z16);
        }
    }
}
