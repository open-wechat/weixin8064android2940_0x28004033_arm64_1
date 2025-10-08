package sy3;

import android.content.ContentValues;
import androidx.lifecycle.c1;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.ab;
import gl.na;
import java.io.IOException;
import java.nio.charset.Charset;
import js0.d8;
import js0.g8;
import pw3.u0;
import rd5.t0;
import rg0.j1;
import wq4.e74;
import wq4.j14;
import wq4.q84;
import wq4.r84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f359595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f359596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f359597f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f359598g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f359599h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f359600i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ s f359601m;

    public g(h hVar, String str, SnsInfo snsInfo, String str2, String str3, String str4, s sVar) {
        this.f359595d = hVar;
        this.f359596e = str;
        this.f359597f = snsInfo;
        this.f359598g = str2;
        this.f359599h = str3;
        this.f359600i = str4;
        this.f359601m = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sr4.a aVarFa;
        float f16;
        s84 s84Var;
        boolean z16;
        int iC;
        c1 c1VarA;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
        h hVar = this.f359595d;
        SnsMethodCalculate.markStartTimeMs("access$getExtInfo$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        e74 e74Var = hVar.f359604a;
        SnsMethodCalculate.markEndTimeMs("access$getExtInfo$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        boolean z17 = e74Var.f398000p;
        m2.j("MicroMsg.BackgroundVideoFakeUploader", "commitFakeVideo >> " + Thread.currentThread().getName() + ", isMediaFromMaasSdk=" + z17, null);
        if (z17) {
            aVarFa = ((g8) ((zj0.o0) bv4.n0.c(zj0.o0.class))).fa(this.f359596e);
        } else {
            aVarFa = ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).fa(this.f359596e);
        }
        if (aVarFa == null) {
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "workType is error", null);
            ((t0) t0.f344539d).B(new a(this.f359601m, aVarFa, this.f359596e));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
            return;
        }
        int i17 = aVarFa.f358396a;
        if (i17 == 4007) {
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "result is done " + this.f359596e, null);
            ((t0) t0.f344539d).B(new b(this.f359601m, aVarFa, this.f359596e));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
            return;
        }
        if (i17 == 4008) {
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "result is done error", null);
            ((t0) t0.f344539d).B(new c(this.f359601m, aVarFa, this.f359596e));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
            return;
        }
        h hVar2 = this.f359595d;
        SnsInfo snsInfo = this.f359597f;
        String videoPath = this.f359598g;
        String thumbPath = this.f359599h;
        String desc = this.f359600i;
        String workId = this.f359596e;
        hVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(workId, "workId");
        kk3.d0 d0VarA = kk3.e0.f290924a.a(videoPath);
        if (d0VarA != null) {
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "addSightObjectByPath commit video_info:" + d0VarA, null);
            f16 = ((float) d0VarA.f290914c) / 1000.0f;
        } else {
            f16 = 0.0f;
        }
        if (f16 <= 0.01f) {
            if (z17) {
                sr4.a aVarFa2 = ((g8) ((zj0.o0) bv4.n0.c(zj0.o0.class))).fa(workId);
                if (aVarFa2 != null) {
                    i16 = aVarFa2.f358403h;
                    f16 = i16 / 1000.0f;
                }
            } else {
                sr4.a aVarFa3 = ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).fa(workId);
                if (aVarFa3 != null) {
                    i16 = aVarFa3.f358403h;
                    f16 = i16 / 1000.0f;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l4.ma());
        Charset charset = wk5.c.f393260a;
        byte[] bytes = videoPath.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        SnsMethodCalculate.markStartTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        w6.v(w6.s(string));
        SnsMethodCalculate.markEndTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        long jD = w6.d(videoPath, string, false);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(l4.ma());
        byte[] bytes2 = thumbPath.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        sb7.append(rj.k.g(bytes2));
        String string2 = sb7.toString();
        w6.c(thumbPath, string2);
        m2.j("MicroMsg.BackgroundVideoFakeUploader", "addSightObjectByPath: copyVideoResult " + jD + ", video copy from " + videoPath + " t0 " + string + "; thumb copy from " + thumbPath + " to " + string2, null);
        SnsMethodCalculate.markStartTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        q84 q84VarE = tv0.y.e();
        q84VarE.f408099d = "";
        m2.j("MicroMsg.BackgroundVideoFakeUploader", "mediaType %d  videopath %s sightmd5 %s,cdnUrl %s,cdnThumbUrl %s", 6, string, "", "", "");
        q84VarE.f408100e = 6;
        u0 u0Var = new u0(string, 6);
        u0Var.f331578n = "";
        l4.mc().v2(u0Var, string, string2, "", "");
        if (u0Var.f331572h <= 0 || u0Var.f331571g <= 0 || u0Var.f331573i <= 0) {
            s84Var = null;
        } else {
            s84Var = new s84();
            s84Var.f409682e = u0Var.f331572h;
            s84Var.f409681d = u0Var.f331571g;
            s84Var.f409683f = u0Var.f331573i;
        }
        q84VarE.f408099d = "Locall_path" + u0Var.f331570f;
        q84VarE.f408109p = s84Var;
        q84VarE.f408116s = u0Var.f331570f;
        SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
        q84VarE.f408100e = 8;
        q84VarE.f408101f = desc;
        if (x8.K0(q84VarE.f408108o)) {
            q84VarE.f408108o = desc;
        }
        q84VarE.R = f16;
        q84VarE.f408110p0 = workId;
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarE.f408116s;
        r84 postInfo = snsInfo.getPostInfo();
        postInfo.f408859h.add(j14Var);
        try {
            com.tencent.mm.protobuf.f from = new TimeLineObject().parseFrom(snsInfo.field_content);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.TimeLineObject");
            TimeLineObject timeLineObject = (TimeLineObject) from;
            timeLineObject.ContentObj.f408750h.add(q84VarE);
            snsInfo.setTimeLine(timeLineObject);
            snsInfo.setPostBuf(postInfo.toByteArray());
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "commit mediaId: " + q84VarE.f408116s + ", " + q84VarE.f408099d + ", " + q84VarE.f408101f, null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
            z16 = true;
        } catch (Exception unused) {
            m2.j("MicroMsg.BackgroundVideoFakeUploader", "fake error", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
            z16 = false;
        }
        if (!z16) {
            ((t0) t0.f344539d).B(new d(this.f359601m));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
            return;
        }
        a2 a2VarIc = l4.ic();
        SnsInfo snsInfo2 = this.f359597f;
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("insertAndNotify", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("insertAndNotify", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            iC = -1;
        } else {
            iC = (int) a2VarIc.f156212d.c(na.TABLE_NAME, "", snsInfo2.convertTo());
            m2.j("MicroMsg.SnsInfoStorage", "SnsInfo Insert result " + iC, null);
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).V3(iC, kt4.b.f294020c);
            SnsMethodCalculate.markEndTimeMs("insertAndNotify", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        int size = this.f359597f.getTimeLine().ContentObj.f408750h.size();
        int createTime = this.f359597f.getCreateTime();
        m2.j("MicroMsg.BackgroundVideoFakeUploader", "commit size: " + size + ", " + iC + ", " + createTime, null);
        l4.gc().G0(iC);
        StringBuilder sb8 = new StringBuilder("commitFakeVideo >> localId: ");
        sb8.append(iC);
        m2.j("MicroMsg.BackgroundVideoFakeUploader", sb8.toString(), null);
        try {
            h hVar3 = this.f359595d;
            SnsMethodCalculate.markStartTimeMs("access$getExtInfo$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
            e74 e74Var2 = hVar3.f359604a;
            SnsMethodCalculate.markEndTimeMs("access$getExtInfo$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader");
            byte[] byteArray = e74Var2.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            if (z17) {
                zj0.o0 o0Var = (zj0.o0) bv4.n0.c(zj0.o0.class);
                String workTagId = this.f359596e;
                com.tencent.mm.plugin.sns.statistics.p0 p0Var = com.tencent.mm.plugin.sns.statistics.p0.f155223a;
                SnsMethodCalculate.markStartTimeMs("getCurrentSessionId", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                String str = com.tencent.mm.plugin.sns.statistics.p0.f155224b;
                SnsMethodCalculate.markEndTimeMs("getCurrentSessionId", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                g8 g8Var = (g8) o0Var;
                g8Var.getClass();
                kotlin.jvm.internal.o.g(workTagId, "workTagId");
                m2.j(g8Var.f283510d, "updateWorkToPublish >> workTagId: " + workTagId + ", workType: 4006, snsLocalId: " + iC + ", postSessionId: " + str + ", snsCreateTime: " + createTime, null);
                ts0.d dVar = ts0.d.f366763a;
                ab abVarD = dVar.d(workTagId);
                if (abVarD == null) {
                    m2.e(g8Var.f283510d, "updateWorkToPublish get info is null ".concat(workTagId), null);
                } else {
                    int i18 = abVarD.field_work_type;
                    m2.j(g8Var.f283510d, "updateWorkToPublish >> lastWorkType >> " + i18, null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ht4.i0 i0VarA = dVar.a();
                    lt4.i0 i0Var = ab.f248292y;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("work_type", Integer.valueOf(WearableStatusCodes.DUPLICATE_CAPABILITY));
                    contentValues.put("sns_local_id", Integer.valueOf(iC));
                    contentValues.put("sns_ext_info", byteArray);
                    contentValues.put("confirm_publish_video_time_stamp", Long.valueOf(jCurrentTimeMillis));
                    contentValues.put("post_session_id", str);
                    contentValues.put("sns_create_time", Integer.valueOf(createTime));
                    lt4.h0 h0VarJ = ab.f248293z.j(workTagId);
                    lt4.c1 c1VarJ = ab.f248292y.j(contentValues);
                    c1VarJ.f300459c = h0VarJ;
                    m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "updateWorkToPublish >> workType: 4006, snsLocalId: " + iC + ", workTagId: " + workTagId + ", confirmPublishTimeStamp: " + jCurrentTimeMillis + ", snsCreateTime: " + createTime + ", result: " + c1VarJ.a().f(i0VarA), null);
                    ((t0) t0.f344539d).B(new d8(workTagId, i18, WearableStatusCodes.DUPLICATE_CAPABILITY));
                }
            } else {
                rr4.f fVar = (rr4.f) bv4.n0.c(rr4.f.class);
                String workTagId2 = this.f359596e;
                com.tencent.mm.plugin.sns.statistics.p0 p0Var2 = com.tencent.mm.plugin.sns.statistics.p0.f155223a;
                SnsMethodCalculate.markStartTimeMs("getCurrentSessionId", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                String str2 = com.tencent.mm.plugin.sns.statistics.p0.f155224b;
                SnsMethodCalculate.markEndTimeMs("getCurrentSessionId", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                oc4.x xVar = (oc4.x) fVar;
                xVar.getClass();
                kotlin.jvm.internal.o.g(workTagId2, "workTagId");
                m2.j(xVar.f317919d, "updateWorkToPublish >> workTagId: " + workTagId2 + ", workType: 4006, snsLocalId: " + iC + ", postSessionId: " + str2 + ", snsCreateTime: " + createTime, null);
                rc4.e eVar = rc4.e.f344350a;
                gl.p0 p0VarD = eVar.d(workTagId2);
                if (p0VarD == null) {
                    m2.e(xVar.f317919d, "updateWorkToPublish get info is null ".concat(workTagId2), null);
                } else {
                    int i19 = p0VarD.field_work_type;
                    m2.j(xVar.f317919d, "updateWorkToPublish >> lastWorkType >> " + i19, null);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ht4.i0 i0VarA2 = eVar.a();
                    lt4.i0 i0Var2 = gl.p0.R;
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("work_type", Integer.valueOf(WearableStatusCodes.DUPLICATE_CAPABILITY));
                    contentValues2.put("sns_local_id", Integer.valueOf(iC));
                    contentValues2.put("sns_ext_info", byteArray);
                    contentValues2.put("confirm_publish_video_time_stamp", Long.valueOf(jCurrentTimeMillis2));
                    contentValues2.put("post_session_id", str2);
                    contentValues2.put("sns_create_time", Integer.valueOf(createTime));
                    lt4.h0 h0VarJ2 = gl.p0.S.j(workTagId2);
                    lt4.c1 c1VarJ2 = gl.p0.R.j(contentValues2);
                    c1VarJ2.f300459c = h0VarJ2;
                    m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "updateWorkToPublish >> workType: 4006, snsLocalId: " + iC + ", workTagId: " + workTagId2 + ", confirmPublishTimeStamp: " + jCurrentTimeMillis2 + ", snsCreateTime: " + createTime + ", result: " + c1VarJ2.a().f(i0VarA2), null);
                    ((t0) t0.f344539d).B(new oc4.u(workTagId2, i19, WearableStatusCodes.DUPLICATE_CAPABILITY));
                }
            }
            ((t0) t0.f344539d).B(new f(this.f359601m, iC));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
        } catch (IOException unused2) {
            m2.e("MicroMsg.BackgroundVideoFakeUploader", "parse byte error", null);
            ((t0) t0.f344539d).B(new e(this.f359601m));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1");
        }
    }
}
