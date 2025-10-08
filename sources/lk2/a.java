package lk2;

import com.tencent.mm.plugin.finder.live.widget.bj;
import com.tencent.mm.plugin.finder.live.widget.cj;
import com.tencent.mm.plugin.finder.live.widget.ej;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import kk2.k;
import kk2.x;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import l23.a0;
import l23.b0;
import l23.e;
import oh5.n;
import ph5.n0;

/* loaded from: classes3.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "notifyAnimationStatus";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        HashSet hashSetO0;
        o.g(data, "data");
        int iOptInt = data.optInt("status", 0);
        String strOptString = data.optString("viewId", "");
        if (iOptInt != 0) {
            o.d(strOptString);
            if (!(strOptString.length() == 0)) {
                e eVar = this.f295323a;
                o.d(eVar);
                x xVar = ((k) eVar).f290863d;
                xVar.getClass();
                m2.j("MagicRewardFeatureService", "notify status changed: " + iOptInt + " for view " + strOptString, null);
                Object obj = ((ConcurrentMap) ((n) xVar.f290886h).getValue()).get(strOptString);
                MagicRewardView magicRewardView = obj instanceof MagicRewardView ? (MagicRewardView) obj : null;
                if (magicRewardView != null) {
                    synchronized (magicRewardView.f118047m) {
                        hashSetO0 = n0.O0(magicRewardView.f118047m);
                    }
                    if (iOptInt == 1) {
                        Iterator it = hashSetO0.iterator();
                        while (it.hasNext()) {
                            cj cjVar = (cj) ((mk2.a) it.next());
                            cjVar.getClass();
                            m2.j("FinderLiveGiftPlayMagicRewardWidget", "onAnimationStart", null);
                            zs4.b.g(new bj(cjVar.f111444b));
                        }
                    } else if (iOptInt == 2) {
                        Iterator it5 = hashSetO0.iterator();
                        while (it5.hasNext()) {
                            cj cjVar2 = (cj) ((mk2.a) it5.next());
                            cjVar2.getClass();
                            m2.j("FinderLiveGiftPlayMagicRewardWidget", "onAnimationEnd", null);
                            if (!cjVar2.f111443a) {
                                cjVar2.f111443a = true;
                                ej ejVar = cjVar2.f111444b;
                                ejVar.f111704c = false;
                                MagicRewardView magicRewardView2 = ejVar.f111703b;
                                if (magicRewardView2 != null) {
                                    magicRewardView2.setVisibility(8);
                                }
                                MagicRewardView magicRewardView3 = ejVar.f111703b;
                                if (magicRewardView3 != null) {
                                    magicRewardView3.g(cjVar2);
                                }
                                Result.Companion companion = Result.INSTANCE;
                                ((r) cjVar2.f111445c).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                            }
                        }
                    } else if (iOptInt == 3) {
                        Iterator it6 = hashSetO0.iterator();
                        while (it6.hasNext()) {
                            cj cjVar3 = (cj) ((mk2.a) it6.next());
                            cjVar3.getClass();
                            m2.j("FinderLiveGiftPlayMagicRewardWidget", "onAnimationCancel", null);
                            if (!cjVar3.f111443a) {
                                cjVar3.f111443a = true;
                                ej ejVar2 = cjVar3.f111444b;
                                ejVar2.f111704c = false;
                                MagicRewardView magicRewardView4 = ejVar2.f111703b;
                                if (magicRewardView4 != null) {
                                    magicRewardView4.setVisibility(8);
                                }
                                MagicRewardView magicRewardView5 = ejVar2.f111703b;
                                if (magicRewardView5 != null) {
                                    magicRewardView5.g(cjVar3);
                                }
                                Result.Companion companion2 = Result.INSTANCE;
                                ((r) cjVar3.f111445c).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                            }
                        }
                    } else if (iOptInt == 4) {
                        Iterator it7 = hashSetO0.iterator();
                        while (it7.hasNext()) {
                            ((cj) ((mk2.a) it7.next())).getClass();
                            m2.j("FinderLiveGiftPlayMagicRewardWidget", "onAnimationRepeat", null);
                        }
                    } else if (iOptInt != 5) {
                        m2.e("MagicRewardView", "unknown event: " + iOptInt, null);
                    } else {
                        Iterator it8 = hashSetO0.iterator();
                        while (it8.hasNext()) {
                            cj cjVar4 = (cj) ((mk2.a) it8.next());
                            cjVar4.getClass();
                            m2.j("FinderLiveGiftPlayMagicRewardWidget", "onAnimationTimeout", null);
                            if (!cjVar4.f111443a) {
                                cjVar4.f111443a = true;
                                ej ejVar3 = cjVar4.f111444b;
                                ejVar3.f111704c = false;
                                MagicRewardView magicRewardView6 = ejVar3.f111703b;
                                if (magicRewardView6 != null) {
                                    magicRewardView6.setVisibility(8);
                                }
                                MagicRewardView magicRewardView7 = ejVar3.f111703b;
                                if (magicRewardView7 != null) {
                                    magicRewardView7.g(cjVar4);
                                }
                                Result.Companion companion3 = Result.INSTANCE;
                                ((r) cjVar4.f111445c).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                            }
                        }
                    }
                }
                r().invoke(k());
                return;
            }
        }
        m2.e("MRJsApiNotifyAnimationStatus", "notifyAnimationStatus with " + data, null);
        r().invoke(i(l23.x.f295370d));
    }
}
