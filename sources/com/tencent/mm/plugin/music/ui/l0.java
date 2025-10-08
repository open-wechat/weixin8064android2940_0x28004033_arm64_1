package com.tencent.mm.plugin.music.ui;

import android.content.Intent;
import da3.j2;
import java.lang.reflect.InvocationTargetException;
import tw4.c1;

/* loaded from: classes9.dex */
public class l0 implements c1 {

    /* renamed from: a */
    public final /* synthetic */ iv0.r f141947a;

    /* renamed from: b */
    public final /* synthetic */ MusicMainUI f141948b;

    public l0(MusicMainUI musicMainUI, iv0.r rVar) {
        this.f141948b = musicMainUI;
        this.f141947a = rVar;
    }

    @Override // tw4.c1
    public void l(int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MusicMainUI musicMainUI = this.f141948b;
        if (i16 == 0) {
            int i17 = j2.f209474a;
            Intent intent = new Intent();
            intent.putExtra("mutil_select_is_ret", false);
            intent.putExtra("scene_from", 6);
            oq4.l.v(musicMainUI, ".ui.transmit.SelectConversationUI", intent, 1);
            ha3.c.g(musicMainUI.f141896s);
            ha3.c.e(2);
            return;
        }
        iv0.r rVar = this.f141947a;
        if (i16 == 1) {
            j2.c(rVar, musicMainUI);
            ha3.c.h(musicMainUI.f141896s);
            ha3.c.e(1);
        } else if (i16 == 2) {
            j2.a(rVar, musicMainUI);
            ha3.c.e(3);
        } else {
            if (i16 != 3) {
                return;
            }
            j2.b(rVar, musicMainUI);
            ha3.c.e(4);
        }
    }
}
