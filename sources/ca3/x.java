package ca3;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import da3.o2;
import dl.fk;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f21334d;

    public x(z zVar, v vVar) {
        this.f21334d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        z zVar = this.f21334d;
        zVar.f21348n = true;
        iv0.r rVarP = zVar.p();
        ArrayList arrayList = new ArrayList();
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "musicWrapper.MusicType:%d", Integer.valueOf(rVarP.f272607d));
        int i16 = rVarP.f272607d;
        if (i16 == 1) {
            MusicActionEvent musicActionEvent = new MusicActionEvent();
            musicActionEvent.f51854g.f212806a = -5;
            musicActionEvent.e();
            list = musicActionEvent.f51855h.f212934c;
        } else if (i16 == 4) {
            MusicActionEvent musicActionEvent2 = new MusicActionEvent();
            musicActionEvent2.f51854g.f212806a = -4;
            musicActionEvent2.e();
            list = musicActionEvent2.f51855h.f212934c;
        } else if (i16 == 6) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            favoriteOperationEvent.f51591g.f212390a = 18;
            favoriteOperationEvent.e();
            list = favoriteOperationEvent.f51592h.f212479h;
        } else if (i16 != 8) {
            list = null;
        } else {
            MusicActionEvent musicActionEvent3 = new MusicActionEvent();
            fk fkVar = musicActionEvent3.f51854g;
            fkVar.f212806a = -6;
            fkVar.f212807b = rVarP;
            musicActionEvent3.e();
            list = musicActionEvent3.f51855h.f212934c;
        }
        if (list != null) {
            for (int i17 = 0; i17 < list.size(); i17++) {
                iv0.r rVar = (iv0.r) list.get(i17);
                if (rVar == null) {
                    m2.e("MicroMsg.Music.MusicWechatPrivateLogic", "wrapper is null, continue", null);
                } else {
                    o2.da().R0(rVar);
                    arrayList.add(pa3.c.a(rVar));
                }
            }
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "GetMusicWrapperListTask run time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        zVar.f21348n = false;
        y yVar = new y(zVar, null);
        yVar.f21335d = arrayList;
        x3.h(yVar);
    }
}
