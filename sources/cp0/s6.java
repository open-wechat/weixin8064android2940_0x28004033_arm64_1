package cp0;

import org.webrtc.PeerConnectionFactory;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class s6 {

    /* renamed from: d, reason: collision with root package name */
    public static final r6 f205032d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s6[] f205033e;

    static {
        s6[] s6VarArr = {new s6(PeerConnectionFactory.TRIAL_ENABLED, 0, 1.0f), new s6("Disabled", 1, 0.3f)};
        f205033e = s6VarArr;
        wh5.b.a(s6VarArr);
        f205032d = new r6(null);
    }

    public s6(String str, int i16, float f16) {
    }

    public static s6 valueOf(String str) {
        return (s6) Enum.valueOf(s6.class, str);
    }

    public static s6[] values() {
        return (s6[]) f205033e.clone();
    }
}
