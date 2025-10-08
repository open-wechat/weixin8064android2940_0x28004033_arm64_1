package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hu0.c3;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/* loaded from: classes9.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f66404a;

    /* renamed from: b, reason: collision with root package name */
    public final String f66405b;

    /* renamed from: c, reason: collision with root package name */
    public final long f66406c;

    /* renamed from: d, reason: collision with root package name */
    public final dm.j f66407d;

    public p0(String imgPath, rt.i0 iImgUploadCallback) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        kotlin.jvm.internal.o.g(iImgUploadCallback, "iImgUploadCallback");
        this.f66407d = new o0(iImgUploadCallback, this);
        this.f66406c = System.currentTimeMillis();
        this.f66404a = imgPath;
        Random random = new Random();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(random.nextInt());
        String str = "kidsupload";
        String str2 = null;
        if (!x8.K0("kidsupload")) {
            int i16 = 0;
            while (true) {
                if (i16 >= 10) {
                    break;
                }
                char cCharAt = "kidsupload".charAt(i16);
                if (!x8.y0(cCharAt) && !x8.O0(cCharAt)) {
                    str = null;
                    break;
                }
                i16++;
            }
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "prefix is null", null);
        } else if (jCurrentTimeMillis <= 0) {
            m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "createTime <= 0", null);
        } else {
            byte[] bytes = this.f66404a.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            StringBuilder sb6 = new StringBuilder("akidsupload_");
            kotlin.jvm.internal.o.d(strG);
            String strSubstring = strG.substring(0, 16);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            sb6.append(strSubstring);
            sb6.append('_');
            sb6.append(jCurrentTimeMillis);
            String string = sb6.toString();
            if (x8.K0(strValueOf)) {
                str2 = string;
            } else {
                str2 = string + '_' + strValueOf;
            }
        }
        str2 = str2 == null ? "" : str2;
        this.f66405b = str2;
        m2.j("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "KidsWatchHeadImageUploader imgPath:%s mediaId:%s", imgPath, str2);
    }

    public boolean a() {
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_KidsWatchHeadImageUpload";
        lVar.f214949f = this.f66407d;
        String str = this.f66405b;
        lVar.field_mediaId = str;
        lVar.field_fullpath = this.f66404a;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 1;
        lVar.field_bzScene = 0;
        lVar.f214951h = 5;
        lVar.field_trysafecdn = true;
        lVar.field_enable_hitcheck = false;
        if (c3.Ma().c(lVar)) {
            return true;
        }
        m2.e("MicroMsg.KidsWatch.KidsWatchHeadImageUploader", "cdntra addSendTask failed. mediaId:%s", str);
        return false;
    }
}
