package tb;

import java.util.Map;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public abstract class c0 implements sb.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f362901d;

    static {
        final String str = "VALUE";
        final int i16 = 1;
        f362901d = new c0(str, i16) { // from class: tb.b0
            @Override // sb.a
            public final /* bridge */ /* synthetic */ Object apply(Object obj) {
                return ((Map.Entry) obj).getValue();
            }
        };
    }

    public c0(String str, int i16, byte b16) {
    }
}
