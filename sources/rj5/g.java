package rj5;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class g extends pj5.a {

    /* renamed from: g, reason: collision with root package name */
    public static final g f346667g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f346668h;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f346669f;

    static {
        g gVar = new g(1, 9, 0);
        f346667g = gVar;
        int i16 = gVar.f327797c;
        int i17 = gVar.f327796b;
        f346668h = (i17 == 1 && i16 == 9) ? new g(2, 0, 0) : new g(i17, i16 + 1, 0);
        new g(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int[] versionArray, boolean z16) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        o.g(versionArray, "versionArray");
        this.f346669f = z16;
    }

    public final boolean b(g metadataVersionFromLanguageVersion) {
        o.g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        g gVar = f346667g;
        int i16 = this.f327797c;
        int i17 = this.f327796b;
        if (i17 == 2 && i16 == 0 && gVar.f327796b == 1 && gVar.f327797c == 8) {
            return true;
        }
        if (!this.f346669f) {
            gVar = f346668h;
        }
        gVar.getClass();
        boolean z16 = false;
        int i18 = metadataVersionFromLanguageVersion.f327796b;
        int i19 = gVar.f327796b;
        if (i19 > i18 || (i19 >= i18 && gVar.f327797c > metadataVersionFromLanguageVersion.f327797c)) {
            metadataVersionFromLanguageVersion = gVar;
        }
        if ((i17 == 1 && i16 == 0) || i17 == 0) {
            return false;
        }
        int i26 = metadataVersionFromLanguageVersion.f327796b;
        if (i17 > i26 || (i17 >= i26 && i16 > metadataVersionFromLanguageVersion.f327797c)) {
            z16 = true;
        }
        return !z16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(int... numbers) {
        this(numbers, false);
        o.g(numbers, "numbers");
    }
}
