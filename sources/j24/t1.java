package j24;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.util.Set;

/* loaded from: classes4.dex */
public final class t1 implements dm.j {
    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        boolean z17;
        boolean z18 = true;
        if (gVar != null && gVar.field_retCode == -21112) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", hashCode() + " onPreload, mediaId:" + str + ", video source change!", null);
            u1.a(u1.f276415a, str);
            return 0;
        }
        if (fVar != null && fVar.field_toltalLength > 0) {
            z14.h hVar = (z14.h) u1.f276420f.get(str);
            Set set = u1.f276422h;
            boolean zM = ph5.n0.M(set, str);
            int i17 = (int) ((fVar.field_finishedLength / fVar.field_toltalLength) * 100);
            Integer num = (Integer) u1.f276421g.get(str);
            int iIntValue = num != null ? num.intValue() : 0;
            String str2 = hashCode() + " onPreload, mediaId:" + str + ", startRet:" + i16 + ", preloadOffset:" + fVar.field_finishedLength + ", totalLength: " + fVar.field_toltalLength + " desiredPreloadPercent:" + iIntValue + ", preloadPercent:" + i17 + " isFinish:" + zM;
            if (iIntValue <= 0 || i17 < iIntValue) {
                z17 = false;
            } else {
                str2 = str2 + " exceed:true ";
                z17 = true;
            }
            if (hVar != null) {
                e24.o oVarB = v14.k0.f377867a.b(hVar);
                oVarB.field_cacheSize = (int) fVar.field_finishedLength;
                oVarB.field_totalSize = (int) fVar.field_toltalLength;
                v14.v vVar = v14.w.f377876t;
                vVar.k().O0(oVarB);
                e24.f fVarX0 = vVar.g().x0(hVar.f441078d);
                long j16 = fVarX0.field_syncId;
                long j17 = hVar.f441076b;
                if (j16 == j17 && fVarX0.isValid()) {
                    String Id = hVar.f441080f.f413917d;
                    kotlin.jvm.internal.o.f(Id, "Id");
                    int i18 = oVarB.field_cacheSize;
                    if (j17 == fVarX0.field_syncId) {
                        fVarX0.field_preloadStoryId = j17;
                        fVarX0.field_preloadMediaId = Id;
                        fVarX0.field_preLoadResource = i18;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        str2 = str2 + " * ext pre update * ";
                        e24.g gVarG = vVar.g();
                        if (gVarG.m1((int) fVarX0.systemRowid, fVarX0) >= 0) {
                            gVarG.doNotify("notify_story_preload", 3, fVarX0);
                        }
                    }
                }
                if (z17 && str != null) {
                    set.add(str);
                }
                str2 = str2 + "update cacheSize done";
            }
            m2.j("MicroMsg.StoryVideoPreloadMgr", str2 + ", currentSpeed:" + CdnLogic.getRecentAverageSpeed(2), null);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
