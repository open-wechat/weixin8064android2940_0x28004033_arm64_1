package com.tencent.mm.plugin.music.model.player;

import android.text.TextUtils;
import com.tencent.mm.plugin.music.player.base.d;
import com.tencent.mm.plugin.music.player.base.j;
import com.tencent.mm.sdk.platformtools.m2;
import eo.b0;
import eo.d0;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public class WechatMusicLoadLibrary implements j {
    private static final String TAG = "MicroMsg.Music.WechatMusicLoadLibrary";

    @Override // com.tencent.mm.plugin.music.player.base.j
    public boolean checkLoaded(String str) {
        return d0.d(str);
    }

    @Override // com.tencent.mm.plugin.music.player.base.j
    public String findLibPath(String str) {
        m2.j(TAG, "findLibPath %s", str);
        if (!((HashSet) d.f141838d).contains(str)) {
            return d0.g(str);
        }
        Set set = d0.f222277a;
        return d0.h(str, b0.f222274a);
    }

    @Override // com.tencent.mm.plugin.music.player.base.j
    public boolean load(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e(TAG, "LoadLibrary lib_name is null", null);
            return false;
        }
        if (d0.d(str)) {
            return true;
        }
        m2.j(TAG, "load library %s", str);
        boolean zContains = ((HashSet) d.f141838d).contains(str);
        String strH = zContains ? d0.h(str, b0.f222274a) : d0.g(str);
        if (TextUtils.isEmpty(strH)) {
            m2.e(TAG, "LoadLibrary can't find the lib %s so", str);
            return false;
        }
        m2.j(TAG, "LoadLibrary find and load the lib %s so", strH);
        if (zContains) {
            d0.o(str);
        } else {
            d0.n(str);
        }
        return true;
    }
}
