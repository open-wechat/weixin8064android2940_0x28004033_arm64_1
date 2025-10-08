package av3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f9639d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f9640e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f9641f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f9642g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f9643h;

    static {
        b bVar = new b("START", 0);
        f9639d = bVar;
        b bVar2 = new b("PLAYING", 1);
        f9640e = bVar2;
        b bVar3 = new b("PAUSE", 2);
        f9641f = bVar3;
        b bVar4 = new b("COMPLETED", 3);
        f9642g = bVar4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        f9643h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        b bVar = (b) Enum.valueOf(b.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        return bVar;
    }

    public static b[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        b[] bVarArr = (b[]) f9643h.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.video.online.AdVideoCallbackListener$VideoEvent");
        return bVarArr;
    }
}
