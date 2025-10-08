package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;

/* loaded from: classes12.dex */
public class c extends b {

    /* renamed from: d, reason: collision with root package name */
    public static c f6201d;

    /* renamed from: c, reason: collision with root package name */
    public BreakIterator f6202c;

    public c(Locale locale, kotlin.jvm.internal.i iVar) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance(locale);
        kotlin.jvm.internal.o.f(characterInstance, "getCharacterInstance(locale)");
        this.f6202c = characterInstance;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i16) {
        int length = d().length();
        if (length <= 0 || i16 >= length) {
            return null;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        do {
            BreakIterator breakIterator = this.f6202c;
            if (breakIterator == null) {
                kotlin.jvm.internal.o.o("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i16)) {
                BreakIterator breakIterator2 = this.f6202c;
                if (breakIterator2 == null) {
                    kotlin.jvm.internal.o.o("impl");
                    throw null;
                }
                int iFollowing = breakIterator2.following(i16);
                if (iFollowing == -1) {
                    return null;
                }
                return c(i16, iFollowing);
            }
            BreakIterator breakIterator3 = this.f6202c;
            if (breakIterator3 == null) {
                kotlin.jvm.internal.o.o("impl");
                throw null;
            }
            i16 = breakIterator3.following(i16);
        } while (i16 != -1);
        return null;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i16) {
        int length = d().length();
        if (length <= 0 || i16 <= 0) {
            return null;
        }
        if (i16 > length) {
            i16 = length;
        }
        do {
            BreakIterator breakIterator = this.f6202c;
            if (breakIterator == null) {
                kotlin.jvm.internal.o.o("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i16)) {
                BreakIterator breakIterator2 = this.f6202c;
                if (breakIterator2 == null) {
                    kotlin.jvm.internal.o.o("impl");
                    throw null;
                }
                int iPreceding = breakIterator2.preceding(i16);
                if (iPreceding == -1) {
                    return null;
                }
                return c(iPreceding, i16);
            }
            BreakIterator breakIterator3 = this.f6202c;
            if (breakIterator3 == null) {
                kotlin.jvm.internal.o.o("impl");
                throw null;
            }
            i16 = breakIterator3.preceding(i16);
        } while (i16 != -1);
        return null;
    }

    public void e(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f6194a = text;
        BreakIterator breakIterator = this.f6202c;
        if (breakIterator != null) {
            breakIterator.setText(text);
        } else {
            kotlin.jvm.internal.o.o("impl");
            throw null;
        }
    }
}
