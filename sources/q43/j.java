package q43;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f333072d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f333073e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f333074f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f333075g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f333076h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f333077i;

    /* renamed from: m, reason: collision with root package name */
    public static final j f333078m;

    /* renamed from: n, reason: collision with root package name */
    public static final j f333079n;

    /* renamed from: o, reason: collision with root package name */
    public static final j f333080o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ j[] f333081p;

    static {
        j jVar = new j(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        j jVar2 = new j("THUMB_READY", 1);
        j jVar3 = new j("DOWNLOAD_ING", 2);
        f333072d = jVar3;
        j jVar4 = new j("DOWNLOAD_SUCCESS", 3);
        f333073e = jVar4;
        j jVar5 = new j("DOWNLOAD_FAILED", 4);
        f333074f = jVar5;
        j jVar6 = new j("TRANSLATED", 5);
        f333075g = jVar6;
        j jVar7 = new j("DL_ING_PROGRESS", 6);
        j jVar8 = new j("DL_ING", 7);
        j jVar9 = new j("DL_ING_HD", 8);
        j jVar10 = new j("DL_SUCCESS", 9);
        j jVar11 = new j("DL_FAIL", 10);
        j jVar12 = new j("DL_IS_CLEANED", 11);
        f333076h = jVar12;
        j jVar13 = new j("DL_IS_CLEANED_HAS_BACKUP", 12);
        f333077i = jVar13;
        j jVar14 = new j("DL_IS_CLEANED_HAS_HD_BACKUP", 13);
        f333078m = jVar14;
        j jVar15 = new j("DL_IS_SPAM", 14);
        f333079n = jVar15;
        j jVar16 = new j("UNKNOWN", 15);
        f333080o = jVar16;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16};
        f333081p = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f333081p.clone();
    }
}
