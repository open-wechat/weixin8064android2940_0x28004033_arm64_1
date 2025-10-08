package hk2;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostFlowStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import fk2.f3;
import fk2.k2;
import kotlin.jvm.internal.o;
import nt0.kc;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a */
    public static final b f262407a = new b();

    public static /* synthetic */ void d(b bVar, d dVar, FinderItem finderItem, int i16, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i16 = 0;
        }
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        bVar.a(dVar, finderItem, i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00be A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:107:0x0075, B:110:0x007e, B:113:0x0089, B:115:0x008f, B:117:0x0097, B:119:0x009d, B:122:0x00a8, B:124:0x00ae, B:125:0x00b2, B:136:0x0115, B:121:0x00a3, B:127:0x00be, B:129:0x00ca, B:132:0x00e6, B:134:0x00ee, B:135:0x010e), top: B:148:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(hk2.d r15, com.tencent.mm.plugin.finder.storage.FinderItem r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hk2.b.a(hk2.d, com.tencent.mm.plugin.finder.storage.FinderItem, int, int):void");
    }

    public final void b(String str, d dVar) {
        FinderFeedReportObject finderFeedReportObject;
        if (k2.f230403b == null) {
            k2.f230403b = new FinderFeedReportObject();
        }
        FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
        String flowId = finderFeedReportObject2 != null ? finderFeedReportObject2.getFlowId() : null;
        if ((flowId == null || flowId.length() == 0) && (finderFeedReportObject = k2.f230403b) != null) {
            finderFeedReportObject.setFlowId(kc.c() + '_' + k12.b.f285577e.A());
        }
        c(str, dVar, "", "", 0, 0, 0);
    }

    public final void c(String str, d dVar, String mediaInfoJson, String customInfoJson, int i16, int i17, int i18) {
        String str2;
        o.g(mediaInfoJson, "mediaInfoJson");
        o.g(customInfoJson, "customInfoJson");
        try {
            FinderPostFlowStruct finderPostFlowStruct = new FinderPostFlowStruct();
            finderPostFlowStruct.f54682d = 2;
            if (dVar == null || (str2 = dVar.f262427a) == null) {
                str2 = "";
            }
            finderPostFlowStruct.f54685g = finderPostFlowStruct.b("StageName", str2, true);
            finderPostFlowStruct.f54684f = dVar != null ? dVar.f262428b : 0;
            finderPostFlowStruct.f54686h = 1;
            if (str == null) {
                str = "";
            }
            finderPostFlowStruct.f54683e = finderPostFlowStruct.b("FlowId", str, true);
            finderPostFlowStruct.f54687i = dVar != null ? dVar.f262429c : 0;
            finderPostFlowStruct.f54688j = finderPostFlowStruct.b("MediaInfoJson", mediaInfoJson, true);
            finderPostFlowStruct.f54689k = finderPostFlowStruct.b("CustomInfoJson", customInfoJson, true);
            finderPostFlowStruct.f54690l = i16;
            finderPostFlowStruct.f54691m = i17;
            finderPostFlowStruct.f54692n = i18;
            finderPostFlowStruct.k();
            ((f3) n0.c(f3.class)).Dg(finderPostFlowStruct);
        } catch (Throwable unused) {
        }
    }
}
