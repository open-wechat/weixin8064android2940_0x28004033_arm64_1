package com.tencent.mm.plugin.music.ui;

import da3.j2;
import tw4.c1;

/* loaded from: classes9.dex */
public class k0 implements c1 {

    /* renamed from: a */
    public final /* synthetic */ String f141943a;

    /* renamed from: b */
    public final /* synthetic */ String f141944b;

    /* renamed from: c */
    public final /* synthetic */ int f141945c;

    public k0(MusicMainUI musicMainUI, String str, String str2, int i16) {
        this.f141943a = str;
        this.f141944b = str2;
        this.f141945c = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        j2.g(this.f141943a, this.f141944b, this.f141945c);
    }
}
