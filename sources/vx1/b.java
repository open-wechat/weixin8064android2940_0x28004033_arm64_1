package vx1;

import com.tencent.mm.autogen.mmdata.rpt.FinderUITimeStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderUITimeStruct f387072d;

    public b(FinderUITimeStruct finderUITimeStruct) {
        this.f387072d = finderUITimeStruct;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderUITimeStruct finderUITimeStruct = this.f387072d;
        finderUITimeStruct.k();
        m2.j("HABBYGE-MALI.HellFinderReport", "report[19943]: sessionId=" + finderUITimeStruct.f55102d + ", page=" + finderUITimeStruct.f55103e + ", enterTimeMs=" + finderUITimeStruct.f55105g + ", exitTimeMs=" + finderUITimeStruct.f55106h + ", stayTimeMs=" + finderUITimeStruct.f55104f + ", sid=" + finderUITimeStruct.f55108j + ", reportType=" + finderUITimeStruct.f55109k + ", contextId=" + finderUITimeStruct.f55107i + ", finderContextId=" + finderUITimeStruct.f55110l + ", extraInfo=" + finderUITimeStruct.f55111m + ",  enterSourceInfo=" + finderUITimeStruct.f55112n + ", enterType=" + finderUITimeStruct.f55114p + ", lastSessionEnterType=" + finderUITimeStruct.f55115q + ", sdkEnterMethod=" + finderUITimeStruct.f55116r, null);
    }
}
