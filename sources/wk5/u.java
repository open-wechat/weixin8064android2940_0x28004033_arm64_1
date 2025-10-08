package wk5;

import java.util.regex.Matcher;

/* loaded from: classes6.dex */
public abstract class u {
    public static final m a(Matcher matcher, int i16, CharSequence charSequence) {
        if (matcher.find(i16)) {
            return new q(matcher, charSequence);
        }
        return null;
    }
}
