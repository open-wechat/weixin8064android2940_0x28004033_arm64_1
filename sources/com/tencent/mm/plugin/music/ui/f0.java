package com.tencent.mm.plugin.music.ui;

import android.view.View;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.ui.MusicMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import da3.o2;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicPlayerEvent f141920d;

    /* renamed from: e */
    public final /* synthetic */ MusicMainUI.AnonymousClass4 f141921e;

    public f0(MusicMainUI.AnonymousClass4 anonymousClass4, MusicPlayerEvent musicPlayerEvent) {
        this.f141921e = anonymousClass4;
        this.f141920d = musicPlayerEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = MusicMainUI.this.f141891n;
        String str = this.f141920d.f51857g.f213157c;
        Iterator it = wVar.f142034m.entrySet().iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            v vVar = (v) ((View) ((Map.Entry) it.next()).getValue()).getTag();
            if (vVar.f141973a.field_musicId.equals(str)) {
                vVar.c(o2.da().x0(str), true);
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        m2.j("MicroMsg.Music.MusicMainAdapter", "holder song id is not exist, do refresh all", null);
        wVar.notifyDataSetChanged();
    }
}
