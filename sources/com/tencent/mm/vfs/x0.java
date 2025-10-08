package com.tencent.mm.vfs;

import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class x0 extends b1 {

    /* renamed from: l, reason: collision with root package name */
    public final Pattern f199916l;

    public x0(String str, int i16, int i17, String str2) {
        super(str, i16, i17, str2);
        this.f199916l = Pattern.compile("^\\$\\{dataCache\\}/(?:hws_)?webview_com[_.]tencent[_.]mm(?:_[a-zA-Z0-9_]+)?$");
    }

    @Override // com.tencent.mm.vfs.b1
    public boolean a(a1 a1Var) {
        return a1Var.f199452b == 7 && this.f199916l.matcher(a1Var.f199454d).matches();
    }
}
