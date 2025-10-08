package com.tencent.mm.plugin.finder.live.plugin;

import wq4.bg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class qg0 implements rb2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rg0 f107985a;

    public qg0(rg0 rg0Var) {
        this.f107985a = rg0Var;
    }

    @Override // rb2.d0
    public void a(int i16, int i17, String str, bg1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        rg0 rg0Var = this.f107985a;
        ah0.v.V(new pg0(rg0Var, resp));
        String str2 = rg0Var.f108099p;
        StringBuilder sb6 = new StringBuilder("errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        sb6.append(", musicInfo.song_id:");
        su1 su1Var = rg0Var.f108105v;
        sb6.append(su1Var != null ? qb2.q.e(su1Var) : null);
        sb6.append(" musicInfo.song_name:");
        su1 su1Var2 = rg0Var.f108105v;
        sb6.append(su1Var2 != null ? su1Var2.getString(1) : null);
        sb6.append(" musicInfo.singer_name:");
        su1 su1Var3 = rg0Var.f108105v;
        sb6.append(su1Var3 != null ? su1Var3.getString(2) : null);
        sb6.append(" musicInfo.album_name:");
        su1 su1Var4 = rg0Var.f108105v;
        sb6.append(su1Var4 != null ? su1Var4.getString(3) : null);
        sb6.append(" musicInfo.genreTv:");
        su1 su1Var5 = rg0Var.f108105v;
        sb6.append(su1Var5 != null ? su1Var5.getString(5) : null);
        sb6.append(" musicInfo.public_time:");
        su1 su1Var6 = rg0Var.f108105v;
        sb6.append(su1Var6 != null ? su1Var6.getString(8) : null);
        sb6.append(" musicInfo.album_pic_url:");
        su1 su1Var7 = rg0Var.f108105v;
        sb6.append(su1Var7 != null ? su1Var7.getString(4) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
    }
}
