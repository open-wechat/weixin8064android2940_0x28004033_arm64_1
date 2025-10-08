package b94;

import android.os.Looper;
import com.tencent.mm.autogen.events.TingCategoryChangeEvent;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.pigeon.ting.TingPreloadMiniProgramType;
import dl.vy;
import dz0.a7;
import gf5.jx;
import gf5.kb0;
import gf5.wa0;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class q4 {

    /* renamed from: a, reason: collision with root package name */
    public static jt.u0 f13490a;

    public static final void a(byte[] tingBypassBuffer, boolean z16, di5.l lVar) {
        kotlin.jvm.internal.o.g(tingBypassBuffer, "tingBypassBuffer");
        com.tencent.mm.protobuf.g gVarH = ah0.b0.h(tingBypassBuffer);
        if (gVarH != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.w.f286066e.v(gVarH, z16, new m4(lVar));
        }
    }

    public static final void b(String[] listenId, boolean z16, di5.l lVar) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
        ArrayList arrayList = new ArrayList();
        for (String str : listenId) {
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.field_id = str;
            multiTaskInfo.field_type = z16 ? 23 : 24;
            if (((com.tencent.mm.plugin.multitask.p1) l0Var).sa(multiTaskInfo)) {
                arrayList.add(str);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "containsInStar check " + arrayList.size(), null);
        if (lVar != null) {
            lVar.invoke(arrayList.toArray(new String[0]));
        }
    }

    public static final void c(di5.l lVar) {
        ((a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        int iW0 = a20.f118939a.W0();
        if (lVar != null) {
            lVar.invoke(Long.valueOf(iW0 == 2 ? 2L : 3L));
        }
    }

    public static final void d(String sourceId, di5.l lVar) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        if (lVar != null) {
            ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
            lVar.invoke(Boolean.valueOf(((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().w6(sourceId) != null));
        }
    }

    public static final void e(byte[] itemData, long j16, di5.a aVar) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        kb0 from = new kb0().parseFrom(itemData);
        v2[] v2VarArr = v2.f13528d;
        long j17 = 0;
        z74.a aVar2 = z74.b.f442414b;
        if (j16 == j17) {
            kotlin.jvm.internal.o.d(from);
            aVar2.b(from, 13);
            return;
        }
        v2[] v2VarArr2 = v2.f13528d;
        if (j16 == 1) {
            kotlin.jvm.internal.o.d(from);
            aVar2.b(from, 14);
        }
    }

    public static final void f(long j16, String paramsJson, di5.a aVar) {
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        Map mapE = paramsJson.length() > 0 ? zs4.b.e(new JSONObject(paramsJson), o4.f13483d) : null;
        oh5.g gVar = f74.f4.f226688a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEventHelper", "onTingCommonEvent event: " + j16, null);
        oh5.g gVar2 = f74.f4.f226688a;
        int i16 = (int) j16;
        if (((Map) ((oh5.n) gVar2).getValue()).containsKey(Integer.valueOf(i16))) {
            TingCategoryChangeEvent tingCategoryChangeEvent = new TingCategoryChangeEvent();
            Integer num = (Integer) ((Map) ((oh5.n) gVar2).getValue()).get(Integer.valueOf(i16));
            int iIntValue = num != null ? num.intValue() : 0;
            vy vyVar = tingCategoryChangeEvent.f52232g;
            vyVar.f214417a = iIntValue;
            if (mapE != null) {
                try {
                    Object obj = mapE.get("categoryItem");
                    if (obj instanceof byte[]) {
                        vyVar.f214420d = new jx().parseFrom((byte[]) obj);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingEventHelper", "onCategoryEvent exp=" + e16, null);
                }
                Object obj2 = mapE.get("isLike");
                if (obj2 instanceof Boolean) {
                    vyVar.f214418b = ((Boolean) obj2).booleanValue();
                }
                Object obj3 = mapE.get("isPublic");
                if (obj3 instanceof Boolean) {
                    vyVar.f214419c = ((Boolean) obj3).booleanValue();
                }
            }
            tingCategoryChangeEvent.b(Looper.getMainLooper());
        }
    }

    public static final void g(long j16, long j17, di5.a aVar) {
        c94.l lVar = c94.l.f21068a;
        int i16 = (int) j16;
        if (TingPreloadMiniProgramType.NATIVE_MINI_PROGRAM.ordinal() == i16) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ze(r5.R);
        } else if (TingPreloadMiniProgramType.MINI_PROGRAM.ordinal() == i16) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ng(r5.R);
        } else if (TingPreloadMiniProgramType.MINI_GAME.ordinal() == i16) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).p7(r5.R);
        }
    }

    public static final void h(String localFilePath, di5.l lVar) {
        kotlin.jvm.internal.o.g(localFilePath, "localFilePath");
        if (localFilePath.length() == 0) {
            if (lVar != null) {
                wa0 wa0Var = new wa0();
                wa0Var.f245782d = 99991;
                wa0Var.f245785g[1] = true;
                byte[] byteArray = wa0Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                lVar.invoke(byteArray);
                return;
            }
            return;
        }
        p4 p4Var = new p4(lVar);
        if (localFilePath.length() == 0) {
            p4Var.a(-1, false, "", null);
            return;
        }
        sa0.b bVar = new sa0.b(p4Var);
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = "task_TingAudioUploader";
        lVar2.f214949f = bVar;
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        lVar2.field_mediaId = com.tencent.mm.sdk.platformtools.z2.b(localFilePath.getBytes());
        lVar2.field_fullpath = localFilePath;
        lVar2.field_talker = "";
        lVar2.field_needStorage = true;
        lVar2.field_fileType = 20305;
        lVar2.field_appType = 252;
        lVar2.W = 8;
        lVar2.field_bzScene = 2;
        lVar2.A = 600;
        lVar2.B = 1200;
        lVar2.field_priority = 2;
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar2);
    }
}
