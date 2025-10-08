package nx2;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ao0;
import wq4.eg4;

/* loaded from: classes6.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final HandOffFile a(BallInfo ballInfo) {
        long j16;
        long j17;
        long j18;
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        String strG = ballInfo.g("handoff#fullPath", "");
        String strG2 = ballInfo.g("handoff#fileType", "");
        String strG3 = ballInfo.g("handoff#title", "");
        String strG4 = ballInfo.g("handoff#md5", "");
        synchronized (ballInfo) {
            j16 = ballInfo.i("handoff#size") ? ballInfo.G.getLong("handoff#size", 0L) : 0L;
        }
        int iF = ballInfo.f("handoff#source", 0);
        String strG5 = ballInfo.g("handoff#svrId", "");
        String strG6 = ballInfo.g("handoff#extId", "");
        String strG7 = ballInfo.g("handoff#cdnURL", "");
        String strG8 = ballInfo.g("handoff#aesKey", "");
        String strG9 = ballInfo.g("handoff#authKey", "");
        int iF2 = ballInfo.f("handoff#fileStatus", 0);
        String strG10 = ballInfo.g("handoff#appId", "");
        int iF3 = ballInfo.f("handoff#sdkVersion", 0);
        String strG11 = ballInfo.g("handoff#KmediaId", "");
        synchronized (ballInfo) {
            if (ballInfo.i("handoff#KUploadedSize")) {
                j17 = j16;
                j18 = ballInfo.G.getLong("handoff#KUploadedSize", 0L);
            } else {
                j17 = j16;
                j18 = 0;
            }
        }
        String strG12 = ballInfo.g("handoff#from", "");
        String strG13 = ballInfo.g("handoff#to", "");
        String strG14 = ballInfo.g("handoff#key", "");
        kotlin.jvm.internal.o.d(strG);
        kotlin.jvm.internal.o.d(strG2);
        kotlin.jvm.internal.o.d(strG3);
        kotlin.jvm.internal.o.d(strG4);
        kotlin.jvm.internal.o.d(strG5);
        kotlin.jvm.internal.o.d(strG6);
        kotlin.jvm.internal.o.d(strG7);
        kotlin.jvm.internal.o.d(strG8);
        kotlin.jvm.internal.o.d(strG9);
        kotlin.jvm.internal.o.d(strG10);
        kotlin.jvm.internal.o.d(strG11);
        kotlin.jvm.internal.o.d(strG12);
        kotlin.jvm.internal.o.d(strG13);
        kotlin.jvm.internal.o.d(strG14);
        return new HandOffFile(strG, strG2, strG3, strG4, j17, iF, strG5, strG6, strG7, strG8, strG9, iF2, strG10, iF3, strG11, j18, 2, strG12, strG13, strG14);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.handoff.model.HandOffFile b(wq4.zk0 r28, java.lang.String r29, com.tencent.mm.storage.i8 r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 192
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nx2.d.b(wq4.zk0, java.lang.String, com.tencent.mm.storage.i8, java.lang.String):com.tencent.mm.plugin.handoff.model.HandOffFile");
    }

    public final HandOffFile c(MultiTaskInfo multiTaskInfo) {
        if (multiTaskInfo == null) {
            return null;
        }
        eg4 eg4VarE0 = multiTaskInfo.E0();
        ao0 ao0Var = new ao0();
        ao0Var.parseFrom(multiTaskInfo.field_data);
        String string = ao0Var.getString(1);
        boolean z16 = x8.f182599a;
        String str = string == null ? "" : string;
        String string2 = ao0Var.getString(2);
        String str2 = string2 == null ? "" : string2;
        String string3 = eg4VarE0.getString(1);
        String str3 = string3 == null ? "" : string3;
        String string4 = ao0Var.getString(15);
        String str4 = string4 == null ? "" : string4;
        long j16 = ao0Var.getLong(29);
        int integer = ao0Var.getInteger(16);
        String string5 = ao0Var.getString(17);
        String str5 = string5 == null ? "" : string5;
        String string6 = ao0Var.getString(18);
        String str6 = string6 == null ? "" : string6;
        String string7 = ao0Var.getString(19);
        String str7 = string7 == null ? "" : string7;
        String string8 = ao0Var.getString(20);
        String str8 = string8 == null ? "" : string8;
        String string9 = ao0Var.getString(21);
        String str9 = string9 == null ? "" : string9;
        int integer2 = ao0Var.getInteger(22);
        String string10 = ao0Var.getString(23);
        String str10 = string10 == null ? "" : string10;
        int integer3 = ao0Var.getInteger(24);
        String string11 = ao0Var.getString(25);
        String str11 = string11 == null ? "" : string11;
        long j17 = ao0Var.getLong(26);
        String string12 = ao0Var.getString(27);
        String str12 = string12 == null ? "" : string12;
        String string13 = ao0Var.getString(28);
        String str13 = string13 == null ? "" : string13;
        String str14 = multiTaskInfo.field_id;
        return new HandOffFile(str, str2, str3, str4, j16, integer, str5, str6, str7, str8, str9, integer2, str10, integer3, str11, j17, 2, str12, str13, str14 == null ? "" : str14);
    }
}
