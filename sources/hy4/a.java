package hy4;

import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f265706d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Pattern.compile("^[\\u0001-\\u00b7\\u4E00-\\u9FA5\\ue001-\\ue537\\u2005-\\u2027\\u3001-\\u3011\\uff01-\\uffe5\\u2100-\\u2900[\\ud83c\\udc00-\\ud83c\\udfff]|[\\ud83d\\udc00-\\ud83d\\udfff]]+$");
    }
}
