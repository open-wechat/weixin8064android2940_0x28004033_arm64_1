package com.tencent.mm.plugin.finder.live.widget;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v6 f112173d;

    /* renamed from: e */
    public final /* synthetic */ od2.o1 f112174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(v6 v6Var, od2.o1 o1Var) {
        super(2);
        this.f112173d = v6Var;
        this.f112174e = o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        qb2.ee musicItem = (qb2.ee) obj2;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.f434015q1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "7");
        jSONObject.put("music_name", musicItem.f334311a);
        jSONObject.put("clear_hot_value", musicItem.f334312b);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        v6 v6Var = this.f112173d;
        Integer num = (Integer) ((zd2.e6) v6Var.H.a(zd2.e6.class)).f443751f.f334878a.getValue();
        if (num == null) {
            num = -1;
        }
        int iIntValue2 = num.intValue();
        od2.o1 o1Var = this.f112174e;
        com.tencent.mm.sdk.platformtools.m2.j(o1Var.f318420f, "itemClickListener curPlayPos:" + iIntValue2 + " newPos:" + iIntValue + " singSongName:" + musicItem.f334311a, null);
        k72.f fVar = v6Var.I;
        fVar.getClass();
        qb2.s sVar = ((zd2.e6) fVar.business(zd2.e6.class)).f443751f;
        sVar.getClass();
        try {
            qb2.ee eeVarC = sVar.c();
            ArrayList arrayList = sVar.f334879b;
            Object obj3 = arrayList.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            qb2.ee eeVar = (qb2.ee) obj3;
            boolean zB = kotlin.jvm.internal.o.b(eeVar.f334311a, musicItem.f334311a);
            androidx.lifecycle.j0 j0Var = sVar.f334878a;
            if (zB) {
                eeVar.f334313c = 4;
                eeVar.f334312b = 0L;
                if (eeVarC != null) {
                    eeVarC.f334313c = 3;
                }
                if (eeVarC != null) {
                    eeVarC.f334316f = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", eeVar.f334311a + ", MUSIC_PLAY}", null);
                j0Var.postValue(Integer.valueOf(iIntValue));
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "playsongItem item:" + musicItem + " songList size:" + arrayList.size() + ", pos:" + iIntValue + ", newsongItem:" + eeVar + ", curPlayPos:" + j0Var, null);
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveAnchorMusicData playsongItem");
        }
        jd2.d.a(jd2.d.f279352a, fVar.B3(), musicItem.f334311a, 1, ((zd2.x0) fVar.business(zd2.x0.class)).f444313m, ((zd2.x0) fVar.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.v0) fVar.business(zd2.v0.class)).f444185n, null, 64, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicSingSongController", "playMusic " + musicItem + ", forcePlay:true, stack:" + new com.tencent.mm.sdk.platformtools.c4(), null);
        o1Var.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
