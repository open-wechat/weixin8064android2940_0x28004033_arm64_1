package hl0;

import android.app.ApplicationExitInfo;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f263109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(LinkedHashMap linkedHashMap, String str) {
        super(2);
        this.f263109d = linkedHashMap;
        this.f263110e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String proc = (String) obj;
        ApplicationExitInfo exitInfo = (ApplicationExitInfo) obj2;
        kotlin.jvm.internal.o.g(proc, "proc");
        kotlin.jvm.internal.o.g(exitInfo, "exitInfo");
        String strConcat = proc.concat("Pid");
        Integer numValueOf = Integer.valueOf(exitInfo.getPid());
        LinkedHashMap linkedHashMap = this.f263109d;
        linkedHashMap.put(strConcat, numValueOf);
        linkedHashMap.put(proc.concat("Reason"), Integer.valueOf(exitInfo.getReason()));
        linkedHashMap.put(proc.concat("SubReason"), this.f263110e);
        linkedHashMap.put(proc.concat("Status"), Integer.valueOf(exitInfo.getStatus()));
        String strConcat2 = proc.concat("Description");
        String description = exitInfo.getDescription();
        if (description == null) {
            description = "null";
        }
        linkedHashMap.put(strConcat2, description);
        linkedHashMap.put(proc.concat("Importance"), Integer.valueOf(exitInfo.getImportance()));
        long j16 = 1048576;
        linkedHashMap.put(proc.concat("Pss"), Long.valueOf((exitInfo.getPss() << 10) / j16));
        linkedHashMap.put(proc.concat("Rss"), Long.valueOf((exitInfo.getRss() << 10) / j16));
        linkedHashMap.put(proc.concat("TimeStamp"), Long.valueOf(exitInfo.getTimestamp()));
        linkedHashMap.put(proc.concat("ExitInfo"), exitInfo.toString());
        return oh5.f0.f319900a;
    }
}
