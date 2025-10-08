package bk2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class u1 extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: s */
    public static final o1 f16793s = new o1(null);

    /* renamed from: p */
    public final List f16794p;

    /* renamed from: q */
    public ek2.a0 f16795q;

    /* renamed from: r */
    public q2 f16796r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ViewGroup root, List list, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16794p = list;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x018c, code lost:
    
        if ((!r1.isEmpty()) != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x01cd, code lost:
    
        if ((!r1.isEmpty()) != false) goto L223;
     */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0214 A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0256 A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0268 A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x027a A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x028c A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x029e A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x02ae A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:247:0x020c, B:249:0x0214, B:251:0x0218, B:253:0x021c, B:254:0x021f, B:256:0x0256, B:258:0x025e, B:260:0x0268, B:262:0x0270, B:264:0x027a, B:266:0x0282, B:268:0x028c, B:270:0x0294, B:272:0x029e, B:274:0x02a6, B:276:0x02ae, B:278:0x02b6), top: B:322:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s1() {
        /*
            Method dump skipped, instructions count: 907
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bk2.u1.s1():void");
    }

    public final boolean t1() {
        ek2.a0 a0Var = this.f16795q;
        if (a0Var != null) {
            return a0Var.f221889a.isPlaying();
        }
        return false;
    }

    public final void u1(Integer num, boolean z16) {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        StringBuilder sb6 = new StringBuilder("replay_step3:playVideo,player:");
        ek2.a0 a0Var = this.f16795q;
        sb6.append(a0Var != null ? a0Var.hashCode() : 0);
        sb6.append(",offset:");
        sb6.append(num);
        sb6.append(",fromFloat:");
        sb6.append(z16);
        sb6.append(", isPlaying:");
        sb6.append(t1());
        sb6.append('!');
        m2.j("FinderLiveReplayerPlugin", sb6.toString(), null);
        if (!z16) {
            ek2.a0 a0Var2 = this.f16795q;
            if (a0Var2 != null) {
                a0Var2.e(num);
                return;
            }
            return;
        }
        s1();
        ek2.a0 a0Var3 = this.f16795q;
        if (a0Var3 == null || (finderLiveThumbPlayerProxy = a0Var3.f221889a) == null) {
            return;
        }
        finderLiveThumbPlayerProxy.postDelayed(new t1(finderLiveThumbPlayerProxy, this), 100L);
    }

    public final void v1(double d16, boolean z16) {
        ek2.a0 a0Var = this.f16795q;
        if (a0Var != null) {
            StringBuilder sb6 = new StringBuilder("seekVideo ");
            sb6.append(a0Var.hashCode());
            sb6.append(" playerView:");
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = a0Var.f221889a;
            sb6.append(finderLiveThumbPlayerProxy.hashCode());
            sb6.append(" afterSeekPlay:");
            sb6.append(z16);
            m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
            finderLiveThumbPlayerProxy.a(d16, z16);
            if (z16) {
                finderLiveThumbPlayerProxy.play();
            }
        }
    }

    public final void w1() {
        ek2.a0 a0Var = this.f16795q;
        if (a0Var != null) {
            a0Var.i();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        s1 s1Var = new s1(this);
        if (kotlin.jvm.internal.o.b(((dk2.j) P0(dk2.j.class)).f212122h.getValue(), Boolean.TRUE)) {
            s1Var.invoke();
            q2 q2Var = this.f16796r;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
        }
        ((dk2.j) P0(dk2.j.class)).f212122h.observe(this, new q1(s1Var, this));
        this.f16796r = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r1(s1Var, null), 3, null);
    }
}
