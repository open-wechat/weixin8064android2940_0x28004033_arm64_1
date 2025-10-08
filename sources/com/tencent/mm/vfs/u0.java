package com.tencent.mm.vfs;

import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class u0 extends b1 {

    /* renamed from: l, reason: collision with root package name */
    public final Pattern f199877l;

    public u0(String str, int i16, int i17, String str2) {
        super(str, i16, i17, str2);
        this.f199877l = Pattern.compile("^\\$\\{data\\}/app_xwalk_[\\-0-9]*$");
    }

    @Override // com.tencent.mm.vfs.b1
    public boolean a(a1 a1Var) {
        return a1Var.f199452b == 7 && this.f199877l.matcher(a1Var.f199454d).matches();
    }
}
