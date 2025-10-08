package vz1;

import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class p2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f387421d;

    /* renamed from: e */
    public final /* synthetic */ s2 f387422e;

    public p2(s2 s2Var, String str) {
        this.f387422e = s2Var;
        this.f387421d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        this.f387422e.b(this.f387421d);
    }
}
