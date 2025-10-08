package es2;

import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f223647a = Pattern.compile(";");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f223648b = Pattern.compile(" ");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f223649c = Pattern.compile("\u200b");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f223650d = Pattern.compile("\u200c");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f223651e = Pattern.compile("\u200d");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f223652f = Pattern.compile("\\s+");

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f223653g = Pattern.compile(",");

    static {
        Pattern.compile("[A-Za-z]+");
    }
}
