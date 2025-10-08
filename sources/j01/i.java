package j01;

import com.tencent.mm.R;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class i {

    /* renamed from: f, reason: collision with root package name */
    public static final i f275272f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f275273g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f275274h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f275275i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ i[] f275276m;

    /* renamed from: d, reason: collision with root package name */
    public final int f275277d;

    /* renamed from: e, reason: collision with root package name */
    public final int f275278e;

    static {
        i iVar = new i("SafeCenter", 0, TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, R.string.l8m);
        f275272f = iVar;
        i iVar2 = new i("HelpCenter", 1, 5002, R.string.l8j);
        f275273g = iVar2;
        i iVar3 = new i("Feedback", 2, 5004, R.string.lsd);
        f275274h = iVar3;
        i iVar4 = new i("Register", 3, 5005, R.string.nyf);
        f275275i = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f275276m = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17, int i18) {
        this.f275277d = i17;
        this.f275278e = i18;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f275276m.clone();
    }
}
