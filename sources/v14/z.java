package v14;

import com.tencent.mm.autogen.mmdata.rpt.StorySnsPlayInfoReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f377896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f377897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f377898f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16, long j17, ArrayList arrayList) {
        super(0);
        this.f377896d = j16;
        this.f377897e = j17;
        this.f377898f = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        StorySnsPlayInfoReportStruct storySnsPlayInfoReportStruct;
        long j16;
        ah0.c cVar = new ah0.c("reportWaitPlayList");
        StorySnsPlayInfoReportStruct storySnsPlayInfoReportStruct2 = new StorySnsPlayInfoReportStruct();
        long j17 = this.f377896d;
        storySnsPlayInfoReportStruct2.f58052d = j17;
        long j18 = this.f377897e;
        storySnsPlayInfoReportStruct2.f58053e = j18;
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        StringBuilder sb8 = new StringBuilder();
        Iterator it = this.f377898f.iterator();
        int i16 = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            kotlin.jvm.internal.o.d(str);
            Iterator it5 = it;
            long j19 = j18;
            long j26 = w.f377876t.g().x0(str).field_syncId;
            int length = String.valueOf(j26).length();
            ah0.c cVar2 = cVar;
            if (sb6.length() + length < 1000) {
                sb6.append(j26);
                sb6.append("|");
            } else if (sb7.length() + length < 1000) {
                sb7.append(j26);
                sb7.append("|");
            } else if (sb8.length() + length < 1000) {
                sb8.append(j26);
                sb8.append("|");
            } else {
                storySnsPlayInfoReportStruct2.f58054f = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList", sb6.substring(0, sb6.length()).toString(), true);
                storySnsPlayInfoReportStruct2.f58057i = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList1", sb7.substring(0, sb7.length()).toString(), true);
                storySnsPlayInfoReportStruct2.f58058j = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList2", sb8.substring(0, sb8.length()).toString(), true);
                storySnsPlayInfoReportStruct2.f58056h = i16;
                m2.j("MicroMsg.StoryExtInfoStorageLogic", "split reportWaitPlayList " + j17 + ' ' + i16 + ' ' + storySnsPlayInfoReportStruct2.f58054f.length() + ' ' + storySnsPlayInfoReportStruct2.f58054f + storySnsPlayInfoReportStruct2.f58057i.length() + ' ' + storySnsPlayInfoReportStruct2.f58057i + storySnsPlayInfoReportStruct2.f58058j.length() + ' ' + storySnsPlayInfoReportStruct2.f58058j, null);
                storySnsPlayInfoReportStruct2.k();
                storySnsPlayInfoReportStruct = new StorySnsPlayInfoReportStruct();
                storySnsPlayInfoReportStruct.f58052d = j17;
                j16 = j19;
                storySnsPlayInfoReportStruct.f58053e = j16;
                i16++;
                wk5.e0.d(sb6);
                wk5.e0.d(sb7);
                wk5.e0.d(sb8);
                j18 = j16;
                cVar = cVar2;
                it = it5;
                storySnsPlayInfoReportStruct2 = storySnsPlayInfoReportStruct;
            }
            storySnsPlayInfoReportStruct = storySnsPlayInfoReportStruct2;
            j16 = j19;
            j18 = j16;
            cVar = cVar2;
            it = it5;
            storySnsPlayInfoReportStruct2 = storySnsPlayInfoReportStruct;
        }
        storySnsPlayInfoReportStruct2.f58054f = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList", sb6.substring(0, sb6.length()).toString(), true);
        storySnsPlayInfoReportStruct2.f58057i = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList1", sb7.substring(0, sb7.length()).toString(), true);
        storySnsPlayInfoReportStruct2.f58058j = storySnsPlayInfoReportStruct2.b("WaitPlayVideoList2", sb8.substring(0, sb8.length()).toString(), true);
        storySnsPlayInfoReportStruct2.f58056h = i16;
        m2.j("MicroMsg.StoryExtInfoStorageLogic", "final reportWaitPlayList " + j17 + ' ' + i16 + ' ' + storySnsPlayInfoReportStruct2.f58054f.length() + ' ' + storySnsPlayInfoReportStruct2.f58054f + storySnsPlayInfoReportStruct2.f58057i.length() + ' ' + storySnsPlayInfoReportStruct2.f58057i + storySnsPlayInfoReportStruct2.f58058j.length() + ' ' + storySnsPlayInfoReportStruct2.f58058j, null);
        storySnsPlayInfoReportStruct2.k();
        new StorySnsPlayInfoReportStruct();
        cVar.a();
        return oh5.f0.f319900a;
    }
}
