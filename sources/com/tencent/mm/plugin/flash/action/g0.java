package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import hu0.i1;
import hu0.j1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f128941d;

    /* renamed from: e */
    public int f128942e;

    /* renamed from: f */
    public final /* synthetic */ j0 f128943f;

    /* renamed from: g */
    public final /* synthetic */ String f128944g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f128943f = j0Var;
        this.f128944g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f128943f, this.f128944g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v19 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        dm.l lVar;
        boolean z16;
        j0 j0Var;
        Object obj2;
        Object[] objArr;
        Object objQe;
        ?? r66;
        String str2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128942e;
        String str3 = this.f128944g;
        j0 j0Var2 = this.f128943f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zK0 = x8.K0(j0Var2.f128953f);
            jq2.q qVar = j0Var2.f128951d;
            if (zK0 || !w6.k(j0Var2.f128953f)) {
                m2.e("MicroMsg.FaceFlashActionRecordUIC", "cdn upload filePath is empty", null);
                j0.B3(j0Var2, "", "", str3);
                qVar.getClass();
                m2.j("MicroMsg.FaceFlashRecordManagerForPay", "cancelRecord", null);
                oz1.s.e().d();
            } else {
                str = "MicroMsg.FaceFlashActionRecordUIC";
                if (w6.l(j0Var2.f128953f) <= j0Var2.f128957m) {
                    String str4 = j0Var2.f128953f;
                    lVar = new dm.l();
                    lVar.f214947d = "task_FaceUploadVideoForPaySafetyService";
                    lVar.field_mediaId = com.tencent.mm.plugin.facedetect.model.s0.f(str4);
                    lVar.field_fullpath = str4;
                    lVar.field_thumbpath = "";
                    lVar.field_fileType = 5;
                    lVar.field_talker = "";
                    lVar.field_priority = 2;
                    lVar.field_needStorage = false;
                    lVar.field_isStreamMedia = false;
                    lVar.field_appType = 0;
                    lVar.field_bzScene = 0;
                    lVar.field_largesvideo = 0;
                    bv4.m mVarC = bv4.n0.c(xv.x.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    this.f128941d = lVar;
                    this.f128942e = 1;
                    z16 = true;
                    j0Var = j0Var2;
                    obj2 = "";
                    objArr = null;
                    objQe = xv.x.qe((xv.x) mVarC, lVar, 0L, null, this, 6, null);
                    if (objQe == aVar) {
                        return aVar;
                    }
                } else {
                    m2.e(str, "file size too big, cancel upload", null);
                    j0.B3(j0Var2, "", "", str3);
                    qVar.getClass();
                    m2.j("MicroMsg.FaceFlashRecordManagerForPay", "cancelRecord", null);
                    oz1.s.e().d();
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dm.l lVar2 = (dm.l) this.f128941d;
        ResultKt.throwOnFailure(obj);
        j0Var = j0Var2;
        obj2 = "";
        z16 = true;
        str = "MicroMsg.FaceFlashActionRecordUIC";
        lVar = lVar2;
        objArr = null;
        objQe = obj;
        j1 j1Var = (j1) objQe;
        if (j1Var != null) {
            z16 = false;
        }
        if (z16 || j1Var.f264993a != i1.f264969h) {
            String str5 = str;
            StringBuilder sb6 = new StringBuilder("[doUploadFailResult] cdn upload failed, mediaId: ");
            sb6.append(lVar.field_mediaId);
            sb6.append(", ret\uff1a");
            sb6.append(j1Var != null ? new Integer(j1Var.f264995c) : objArr);
            sb6.append(", action: ");
            sb6.append(j1Var != null ? j1Var.f264993a : objArr);
            m2.e(str5, sb6.toString(), objArr);
            r66 = obj2;
            str2 = r66;
        } else {
            dm.g gVar = j1Var.f264998f;
            Object obj3 = gVar != null ? gVar.field_fileId : objArr;
            r66 = obj3 == null ? obj2 : obj3;
            ?? r76 = gVar != null ? gVar.field_aesKey : objArr;
            if (r76 == 0) {
                r76 = obj2;
            }
            m2.j(str, "[doUploadFailResult] cdn upload success, mediaId:" + lVar.field_mediaId + ", fileId: " + r66 + ", aesKey: " + r76, objArr);
            str2 = r76;
        }
        j0.B3(j0Var, r66, str2, str3);
        j0Var.f128951d.getClass();
        m2.j("MicroMsg.FaceFlashRecordManagerForPay", "cancelRecord", objArr);
        oz1.s.e().d();
        return oh5.f0.f319900a;
    }
}
