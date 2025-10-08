package com.tencent.mm.sdk.platformtools;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class s2 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f182481a;

    /* renamed from: b, reason: collision with root package name */
    public final u2 f182482b = new u2(256);

    /* renamed from: c, reason: collision with root package name */
    public final h8 f182483c;

    static {
        Pattern.compile(((char) ("\u2346[0-9]+@".charAt(0) ^ '\udcba')) + "[0-9]+@");
    }

    public s2(String str) {
        try {
            this.f182481a = str.getBytes(rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
            this.f182481a = str.getBytes();
        }
        this.f182483c = new h8(str);
    }
}
