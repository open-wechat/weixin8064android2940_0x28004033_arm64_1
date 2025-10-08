package j20;

import com.eclipsesource.mmv8.Platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final i f276131e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f276132f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f276133g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f276134h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f276135i;

    /* renamed from: m, reason: collision with root package name */
    public static final j f276136m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ j[] f276137n;

    /* renamed from: d, reason: collision with root package name */
    public final int f276138d;

    static {
        j jVar = new j("GameLiveState_NotInited", 0, 0);
        f276132f = jVar;
        j jVar2 = new j("GameLiveState_PrePare", 1, 1);
        f276133g = jVar2;
        j jVar3 = new j("GameLiveState_LivingForeGround", 2, 2);
        f276134h = jVar3;
        j jVar4 = new j("GameLiveState_LivingBackGround", 3, 3);
        f276135i = jVar4;
        j jVar5 = new j("GameLiveState_Destroy", 4, 4);
        f276136m = jVar5;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5};
        f276137n = jVarArr;
        wh5.b.a(jVarArr);
        f276131e = new i(null);
    }

    public j(String str, int i16, int i17) {
        this.f276138d = i17;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f276137n.clone();
    }

    public final String h() {
        int i16 = this.f276138d;
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? Platform.UNKNOWN : "GameLiveState_Destroy" : "GameLiveState_LivingBackGround" : "GameLiveState_LivingForeGround" : "GameLiveState_PrePare" : "GameLiveState_NotInited";
    }
}
