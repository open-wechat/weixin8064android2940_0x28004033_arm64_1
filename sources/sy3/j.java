package sy3;

import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import pw3.u0;
import wq4.e74;
import wq4.j14;
import wq4.q1;
import wq4.q84;
import wq4.r50;
import wq4.r84;
import wq4.s84;
import wq4.t84;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a */
    public SnsInfo f359610a;

    /* renamed from: b */
    public TimeLineObject f359611b;

    /* renamed from: c */
    public r84 f359612c;

    /* renamed from: e */
    public byte[] f359614e;

    /* renamed from: d */
    public int f359613d = -1;

    /* renamed from: f */
    public String f359615f = "";

    public static final /* synthetic */ String a(j jVar) {
        SnsMethodCalculate.markStartTimeMs("access$getFakeVideoLocalId$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        String str = jVar.f359615f;
        SnsMethodCalculate.markEndTimeMs("access$getFakeVideoLocalId$p", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        return str;
    }

    public final j b(String mixPath, String thumbPath) throws Throwable {
        float f16;
        s84 s84Var;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        kotlin.jvm.internal.o.g(mixPath, "mixPath");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        String strQ = w6.q(mixPath);
        m2.j("MicroMag.BackgroundVideoFinishUploader", "addSightObjectByPath >> mixPath: " + mixPath + ", sightMd5: " + strQ + ", thumbPath: " + thumbPath, null);
        TimeLineObject timeLineObject = this.f359611b;
        LinkedList linkedList = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? null : r50Var.f408750h;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.j("MicroMag.BackgroundVideoFinishUploader", "addSightObjectByPath >> mediaObj is error", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            return null;
        }
        Object obj = linkedList.get(0);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        q84 q84Var = (q84) obj;
        if (q84Var.f408100e != 8) {
            m2.j("MicroMag.BackgroundVideoFinishUploader", "mediaObj is upload", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            return null;
        }
        String Id = q84Var.f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        this.f359615f = Id;
        m2.j("MicroMag.BackgroundVideoFinishUploader", "mediaObj url: " + q84Var.f408102g + ", desc: " + q84Var.f408101f + ", thumb: " + q84Var.f408104i + ", id: " + q84Var.f408116s, null);
        kk3.d0 d0VarA = kk3.e0.f290924a.a(mixPath);
        if (d0VarA != null) {
            m2.j("MicroMag.BackgroundVideoFinishUploader", "addSightObjectByPath commit video_info:" + d0VarA, null);
            f16 = ((float) d0VarA.f290914c) / 1000.0f;
        } else {
            f16 = 0.0f;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l4.ma());
        Charset charset = wk5.c.f393260a;
        byte[] bytes = mixPath.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        SnsMethodCalculate.markStartTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        w6.v(w6.s(string));
        SnsMethodCalculate.markEndTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        w6.c(mixPath, string);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(l4.ma());
        byte[] bytes2 = thumbPath.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        sb7.append(rj.k.g(bytes2));
        String string2 = sb7.toString();
        w6.c(thumbPath, string2);
        kotlin.jvm.internal.o.d(strQ);
        SnsMethodCalculate.markStartTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        q84 q84VarE = tv0.y.e();
        q84VarE.f408099d = "";
        m2.j("MicroMag.BackgroundVideoFinishUploader", "mediaType %d  videopath %s sightmd5 %s,cdnUrl %s,cdnThumbUrl %s", 6, string, strQ, "", "");
        q84VarE.f408100e = 6;
        if (w6.l(string) <= 0) {
            SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            q84VarE = null;
        } else {
            u0 u0Var = new u0(string, 6);
            u0Var.f331578n = strQ;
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
            SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        }
        if (q84VarE == null) {
            m2.e("MicroMag.BackgroundVideoFinishUploader", "share img o.imagePath is null!", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            return null;
        }
        q84VarE.f408101f = q84Var.f408101f;
        if (x8.K0(q84VarE.f408108o)) {
            q84VarE.f408108o = q84Var.f408101f;
        }
        q84VarE.R = f16;
        TimeLineObject timeLineObject2 = this.f359611b;
        kotlin.jvm.internal.o.d(timeLineObject2);
        timeLineObject2.ContentObj.f408750h.clear();
        TimeLineObject timeLineObject3 = this.f359611b;
        kotlin.jvm.internal.o.d(timeLineObject3);
        timeLineObject3.ContentObj.f408750h.add(q84VarE);
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarE.f408116s;
        r84 r84Var = this.f359612c;
        kotlin.jvm.internal.o.d(r84Var);
        r84Var.f408859h.clear();
        r84 r84Var2 = this.f359612c;
        kotlin.jvm.internal.o.d(r84Var2);
        r84Var2.f408859h.add(j14Var);
        SnsInfo snsInfo = this.f359610a;
        kotlin.jvm.internal.o.d(snsInfo);
        TimeLineObject timeLineObject4 = this.f359611b;
        kotlin.jvm.internal.o.d(timeLineObject4);
        snsInfo.setTimeLine(timeLineObject4);
        try {
            SnsInfo snsInfo2 = this.f359610a;
            kotlin.jvm.internal.o.d(snsInfo2);
            r84 r84Var3 = this.f359612c;
            kotlin.jvm.internal.o.d(r84Var3);
            snsInfo2.setPostBuf(r84Var3.toByteArray());
            m2.j("MicroMag.BackgroundVideoFinishUploader", "finish >> " + q84VarE.f408116s, null);
            com.tencent.mm.plugin.sns.statistics.b0 b0Var = com.tencent.mm.plugin.sns.statistics.c0.f155083a;
            String thumbSize = String.valueOf(w6.l(string2));
            SnsMethodCalculate.markStartTimeMs("setMediaThumbSize", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            kotlin.jvm.internal.o.g(thumbSize, "thumbSize");
            lp1.g.f299044a.i("SnsPublishProcess", "thumbSizeList", thumbSize);
            SnsMethodCalculate.markEndTimeMs("setMediaThumbSize", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            l4.ic().Q4(this.f359613d, this.f359610a);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            return this;
        } catch (Exception unused) {
            m2.e("MicroMag.BackgroundVideoFinishUploader", "parse postinfo error", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
            return null;
        }
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        TimeLineObject timeLineObject = this.f359611b;
        kotlin.jvm.internal.o.d(timeLineObject);
        q1 q1Var = timeLineObject.actionInfo;
        r84 r84Var = this.f359612c;
        kotlin.jvm.internal.o.d(r84Var);
        Iterator it = r84Var.f408859h.iterator();
        String str = null;
        while (true) {
            int i16 = 1;
            if (!it.hasNext()) {
                break;
            }
            j14 j14Var = (j14) it.next();
            g2 g2VarJ1 = l4.mc().J1(j14Var.f402033d);
            try {
                com.tencent.mm.protobuf.f from = new t84().parseFrom(g2VarJ1.h());
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MediaUploadInfo");
                t84 t84Var = (t84) from;
                TimeLineObject timeLineObject2 = this.f359611b;
                kotlin.jvm.internal.o.d(timeLineObject2);
                if (timeLineObject2.AppInfo != null) {
                    TimeLineObject timeLineObject3 = this.f359611b;
                    kotlin.jvm.internal.o.d(timeLineObject3);
                    t84Var.f410570x = timeLineObject3.AppInfo.f397209d;
                }
                if ((q1Var != null ? q1Var.f407899m : null) != null && !x8.K0(q1Var.f407899m.f404578d)) {
                    t84Var.f410570x = q1Var.f407899m.f404578d;
                }
                com.tencent.mm.protobuf.f from2 = new e74().parseFrom(this.f359614e);
                if (from2 != null) {
                    ((e74) from2).f397993f = 0;
                }
                kotlin.jvm.internal.o.e(from2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MMSightExtInfo");
                t84Var.B = (e74) from2;
                TimeLineObject timeLineObject4 = this.f359611b;
                kotlin.jvm.internal.o.d(timeLineObject4);
                int i17 = timeLineObject4.ContentObj.f408747e;
                t84Var.f410571y = i17;
                if (i17 == 1 || i17 == 15) {
                    if (x8.K0(t84Var.f410570x)) {
                        e74 e74Var = t84Var.B;
                        if (e74Var != null && t84Var.f410571y == 15) {
                            if (!e74Var.f397992e) {
                                i16 = 2;
                            }
                            t84Var.C = i16;
                        }
                    } else {
                        t84Var.C = 5;
                    }
                }
                g2VarJ1.m(t84Var.toByteArray());
                l4.mc().X3(j14Var.f402033d, g2VarJ1);
                str = t84Var.f410569w;
            } catch (Exception unused) {
                m2.e("MicroMag.BackgroundVideoFinishUploader", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
                SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
                return false;
            }
        }
        Integer numValueOf = Integer.valueOf(this.f359613d);
        SnsInfo snsInfo = this.f359610a;
        kotlin.jvm.internal.o.d(snsInfo);
        m2.j("MicroMag.BackgroundVideoFinishUploader", "commit sns info ret %d, typeFlag %d sightMd5 %s", numValueOf, Integer.valueOf(snsInfo.getTypeFlag()), str);
        if (this.f359613d > 0) {
            SnsInfo snsInfo2 = this.f359610a;
            kotlin.jvm.internal.o.d(snsInfo2);
            if (snsInfo2.getTypeFlag() == 15) {
                String strJ = r2.j("sns_table_", this.f359613d);
                u2 u2Var = d7.f154375a;
                SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                d7.x(strJ, str, 0);
                SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            }
        }
        SnsMethodCalculate.markStartTimeMs("clearFakeVideo", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        m2.j("MicroMag.BackgroundVideoFinishUploader", "clearFakeVideo: " + this.f359615f, null);
        if (this.f359615f.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("clearFakeVideo", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        } else {
            kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new i(this, null), 2, null);
            SnsMethodCalculate.markEndTimeMs("clearFakeVideo", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        }
        l4.Vc().d();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        return true;
    }

    public final j d(int i16, byte[] extInfo) {
        SnsMethodCalculate.markStartTimeMs("setLocalSnsInfoId", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        j jVar = null;
        m2.j("MicroMag.BackgroundVideoFinishUploader", "setLocalSnsInfoId >> snsLocalId: " + i16, null);
        this.f359615f = "";
        SnsInfo snsInfoG1 = l4.ic().G1(i16);
        this.f359610a = snsInfoG1;
        this.f359611b = snsInfoG1 != null ? snsInfoG1.getTimeLine() : null;
        this.f359613d = i16;
        this.f359614e = extInfo;
        SnsInfo snsInfo = this.f359610a;
        r84 postInfo = snsInfo != null ? snsInfo.getPostInfo() : null;
        this.f359612c = postInfo;
        if (this.f359610a != null && this.f359611b != null && postInfo != null) {
            jVar = this;
        }
        SnsMethodCalculate.markEndTimeMs("setLocalSnsInfoId", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader");
        return jVar;
    }
}
