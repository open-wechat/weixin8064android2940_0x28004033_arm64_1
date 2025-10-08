package ap3;

import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.ShareRoomHistoryStatStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import r53.t3;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w implements t3 {
    public void aa(int i16) {
        cp3.a.a().f205215g = i16;
        cp3.a aVarA = cp3.a.a();
        long j16 = aVarA.f205210b;
        ShareRoomHistoryStatStruct shareRoomHistoryStatStruct = aVarA.f205209a;
        shareRoomHistoryStatStruct.f57447l = j16;
        shareRoomHistoryStatStruct.f57448m = aVarA.f205211c;
        long j17 = 0;
        shareRoomHistoryStatStruct.f57449n = j17;
        shareRoomHistoryStatStruct.f57450o = j17;
        shareRoomHistoryStatStruct.f57451p = j17;
        shareRoomHistoryStatStruct.f57452q = aVarA.f205212d;
        shareRoomHistoryStatStruct.f57453r = aVarA.f205213e;
        shareRoomHistoryStatStruct.f57456u = aVarA.f205215g;
        shareRoomHistoryStatStruct.f57457v = aVarA.f205216h;
        shareRoomHistoryStatStruct.f57459x = aVarA.f205220l;
        shareRoomHistoryStatStruct.f57460y = aVarA.f205221m;
        shareRoomHistoryStatStruct.A = aVarA.f205217i;
        shareRoomHistoryStatStruct.B = aVarA.f205218j;
        shareRoomHistoryStatStruct.C = aVarA.f205219k;
        shareRoomHistoryStatStruct.n();
        shareRoomHistoryStatStruct.k();
    }

    public void da(String str, long j16, String str2) {
        ep3.a aVar = new ep3.a();
        aVar.field_historyId = str;
        aVar.field_msgId = j16;
        aVar.field_talker = str2;
        boolean zInsert = ((zo3.e) n0.c(zo3.e.class)).aa().insert(aVar);
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(j16);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        objArr[2] = Boolean.valueOf(zInsert);
        m2.j("MicroMsg.selectRecord.SelectRecordService", "saveHistoryIdToMsgIf msgId:%s historyId:%s result:%s", objArr);
    }
}
