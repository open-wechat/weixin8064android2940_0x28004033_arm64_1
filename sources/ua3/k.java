package ua3;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i72;
import xa3.f0;
import xa3.z;
import zh1.h0;

/* loaded from: classes9.dex */
public final class k extends h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.h0, zh1.a0
    public void M0(BallInfo ballInfo) {
        f0 f0Var = f0.f421891a;
        StringBuilder sb6 = new StringBuilder("onMusicStart, songName:");
        i72 i72Var = f0.f421899i;
        sb6.append(i72Var != null ? i72Var.getString(0) : null);
        sb6.append(", singer:");
        i72 i72Var2 = f0.f421899i;
        sb6.append(i72Var2 != null ? i72Var2.getString(1) : null);
        m2.j("MicroMsg.Mv.MvChattingDataManger", sb6.toString(), null);
        f0.f421908r = 1;
        StringBuilder sb7 = new StringBuilder("onMusicStart, songName:");
        i72 i72Var3 = z.f422010c;
        sb7.append(i72Var3 != null ? i72Var3.getString(0) : null);
        sb7.append(", singer:");
        i72 i72Var4 = z.f422010c;
        sb7.append(i72Var4 != null ? i72Var4.getString(1) : null);
        m2.j("MicroMsg.Mv.MusicMvDataManager", sb7.toString(), null);
        z.f422011d = 1;
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        f0 f0Var = f0.f421891a;
        StringBuilder sb6 = new StringBuilder("onMusicStop, songName:");
        i72 i72Var = f0.f421899i;
        sb6.append(i72Var != null ? i72Var.getString(0) : null);
        sb6.append(", singer:");
        i72 i72Var2 = f0.f421899i;
        sb6.append(i72Var2 != null ? i72Var2.getString(1) : null);
        m2.j("MicroMsg.Mv.MvChattingDataManger", sb6.toString(), null);
        f0.f421908r = 2;
        if (!f0.f421909s) {
            f0Var.b();
        }
        StringBuilder sb7 = new StringBuilder("onMusicStop, songName:");
        i72 i72Var3 = z.f422010c;
        sb7.append(i72Var3 != null ? i72Var3.getString(0) : null);
        sb7.append(", singer:");
        i72 i72Var4 = z.f422010c;
        sb7.append(i72Var4 != null ? i72Var4.getString(1) : null);
        m2.j("MicroMsg.Mv.MusicMvDataManager", sb7.toString(), null);
        z.f422011d = 2;
        if (z.f422012e) {
            return;
        }
        StringBuilder sb8 = new StringBuilder("onSessionEnd, songName:");
        i72 i72Var5 = z.f422010c;
        sb8.append(i72Var5 != null ? i72Var5.getString(0) : null);
        sb8.append(", singer:");
        i72 i72Var6 = z.f422010c;
        sb8.append(i72Var6 != null ? i72Var6.getString(1) : null);
        m2.j("MicroMsg.Mv.MusicMvDataManager", sb8.toString(), null);
        z.f422008a = true;
        z.f422014g = 0L;
        z.f422015h = 0L;
    }
}
