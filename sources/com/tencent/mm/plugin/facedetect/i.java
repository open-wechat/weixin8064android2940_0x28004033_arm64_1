package com.tencent.mm.plugin.facedetect;

import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String[] f94405d;

    /* renamed from: e */
    public final /* synthetic */ String f94406e;

    /* renamed from: f */
    public final /* synthetic */ String[] f94407f;

    /* renamed from: g */
    public final /* synthetic */ String[] f94408g;

    /* renamed from: h */
    public final /* synthetic */ j f94409h;

    public i(j jVar, String[] strArr, String str, String[] strArr2, String[] strArr3) {
        this.f94409h = jVar;
        this.f94405d = strArr;
        this.f94406e = str;
        this.f94407f = strArr2;
        this.f94408g = strArr3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        j jVar;
        String[] strArr = this.f94405d;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            str = this.f94406e;
            jVar = this.f94409h;
            if (i16 >= length) {
                break;
            }
            String str2 = strArr[i16];
            j.b(jVar, str + str2, "face_detect/" + ("detector/" + str2));
            i16++;
        }
        for (String str3 : this.f94407f) {
            j.b(jVar, str + str3, "face_detect/" + ("ufa/" + str3));
        }
        for (String str4 : this.f94408g) {
            j.b(jVar, str + str4, "face_detect/" + ("poseest/" + str4));
        }
        String strG = s0.g();
        String strConcat = s0.h().concat("/ufat.bin");
        boolean zB = up4.a.b(strG);
        boolean zB2 = up4.a.b(strConcat);
        m2.j("MicroMsg.TaskInitFace", "detectmodel: %s, exist: %b, alignModel: %s, exist: %b", strG, Boolean.valueOf(zB), strConcat, Boolean.valueOf(zB2));
        if (zB) {
            jVar.d(strG, "face_detect/ufdmtcc.bin");
        } else {
            m2.j("MicroMsg.TaskInitFace", "copy detect model file", null);
            j.c(a3.f181960a, "face_detect/ufdmtcc.bin", strG);
        }
        if (zB2) {
            jVar.d(strConcat, "face_detect/ufat.bin");
        } else {
            m2.j("MicroMsg.TaskInitFace", "copy alignment model file", null);
            j.c(a3.f181960a, "face_detect/ufat.bin", strConcat);
        }
    }
}
