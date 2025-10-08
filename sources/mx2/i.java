package mx2;

import bv4.m;
import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.List;

/* loaded from: classes6.dex */
public interface i extends m {
    boolean B1(BallInfo ballInfo, boolean z16);

    void B9(HandOff handOff);

    void D9(HandOff handOff);

    void F5(HandOff handOff);

    void Ga(HandOff handOff);

    void J6(HandOff handOff);

    void O7(String str);

    boolean P9(String str, long j16);

    void Pd(HandOff handOff);

    HandOff Rf(String str);

    void Ue(MultiTaskInfo multiTaskInfo);

    void X5();

    void af(String str);

    void ba(MultiTaskInfo multiTaskInfo);

    void be(HandOff handOff);

    void cc(List list);

    boolean e8(String str, com.tencent.mm.pluginsdk.model.app.d dVar);

    void ea(String str);

    void ed(BallInfo ballInfo);

    void gh(String str, String str2);

    void hf(String str, String str2, String str3);

    void ih(GetOnLineInfoInfoResult getOnLineInfoInfoResult);

    HandOff j1();

    void j8(HandOff handOff);

    HandOff ka(String str);

    void n6(HandOff handOff);

    void o8(List list);

    boolean of();

    void qb(HandOff handOff);

    void s9(String str);

    void x6(String str, String str2, int i16, String str3);

    void x7();
}
