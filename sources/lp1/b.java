package lp1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f299031d;

    static {
        b[] bVarArr = {new b("MomentsTogetherHistoryBrowsing", 0), new b("SnsUserBehaviourInfo", 1), new b("MomentsTogetherTailActionFeed", 2), new b("MomentsTogetherTailActionTimeline", 3)};
        f299031d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f299031d.clone();
    }
}
