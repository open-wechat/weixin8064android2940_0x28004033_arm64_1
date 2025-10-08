package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public class e5 implements j65.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f199595d;

    public e5(g5 g5Var, boolean z16) {
        this.f199595d = z16;
    }

    @Override // j65.j
    public Object d(Object obj) {
        String str = (String) obj;
        if (this.f199595d && ".ref".equals(str)) {
            return null;
        }
        return str.charAt(str.length() + (-1)) != '\u2316' ? str : str.substring(0, str.length() - 1);
    }
}
