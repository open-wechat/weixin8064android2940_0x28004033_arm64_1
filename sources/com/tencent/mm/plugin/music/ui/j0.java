package com.tencent.mm.plugin.music.ui;

import android.content.Intent;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import da3.j2;
import java.lang.reflect.InvocationTargetException;
import tw4.c1;

/* loaded from: classes9.dex */
public class j0 implements c1 {

    /* renamed from: a */
    public final /* synthetic */ iv0.r f141937a;

    /* renamed from: b */
    public final /* synthetic */ String f141938b;

    /* renamed from: c */
    public final /* synthetic */ String f141939c;

    /* renamed from: d */
    public final /* synthetic */ int f141940d;

    /* renamed from: e */
    public final /* synthetic */ MusicMainUI f141941e;

    public j0(MusicMainUI musicMainUI, iv0.r rVar, String str, String str2, int i16) {
        this.f141941e = musicMainUI;
        this.f141937a = rVar;
        this.f141938b = str;
        this.f141939c = str2;
        this.f141940d = i16;
    }

    @Override // tw4.c1
    public void l(int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        iv0.r rVar = this.f141937a;
        MusicMainUI musicMainUI = this.f141941e;
        if (i16 == 0) {
            int i17 = j2.f209474a;
            Intent intent = new Intent();
            intent.putExtra("mutil_select_is_ret", false);
            intent.putExtra("scene_from", 6);
            oq4.l.v(musicMainUI, ".ui.transmit.SelectConversationUI", intent, 1);
            ha3.c.g(musicMainUI.f141896s);
            ha3.c.e(2);
            musicMainUI.K6(254, rVar, false);
            return;
        }
        if (i16 == 1) {
            j2.c(rVar, musicMainUI);
            ha3.c.h(musicMainUI.f141896s);
            ha3.c.e(1);
            musicMainUI.K6(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, rVar, false);
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            j2.g(this.f141938b, this.f141939c, this.f141940d);
            return;
        }
        j2.a(rVar, musicMainUI);
        ha3.c.e(3);
        int i18 = MusicMainUI.f141884J;
        musicMainUI.K6(255, rVar, false);
    }
}
