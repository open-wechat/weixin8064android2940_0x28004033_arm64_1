package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f307504d;

    /* renamed from: e, reason: collision with root package name */
    public String f307505e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f307506f = 0;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdCanvasParams");
        String str = "AdCanvasParams{isCompatible=" + this.f307504d + "isDirectDownload" + this.f307506f + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdCanvasParams");
        return str;
    }
}
