package eo3;

import android.animation.AnimatorSet;
import android.content.Context;
import com.tencent.mm.plugin.scanner.model.ScanPoint;
import com.tencent.mm.plugin.scanner.model.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes13.dex */
public abstract class b implements g {

    /* renamed from: o, reason: collision with root package name */
    public static final ArrayList f222484o = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Context f222485d;

    /* renamed from: e, reason: collision with root package name */
    public final f f222486e;

    /* renamed from: f, reason: collision with root package name */
    public long f222487f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f222488g;

    /* renamed from: h, reason: collision with root package name */
    public int f222489h;

    /* renamed from: i, reason: collision with root package name */
    public int f222490i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f222491m;

    /* renamed from: n, reason: collision with root package name */
    public final a f222492n;

    public b(Context context, f scanAnimationDotsView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scanAnimationDotsView, "scanAnimationDotsView");
        this.f222485d = context;
        this.f222486e = scanAnimationDotsView;
        this.f222487f = 700L;
        this.f222488g = new HashSet();
        this.f222492n = new a(this);
    }

    @Override // eo3.f
    public void a() {
    }

    public void b(x1 pointsResult) {
        e kVar;
        kotlin.jvm.internal.o.g(pointsResult, "pointsResult");
        long j16 = this.f222487f;
        Context context = this.f222485d;
        kotlin.jvm.internal.o.g(context, "context");
        f scanAnimationDotsView = this.f222486e;
        kotlin.jvm.internal.o.g(scanAnimationDotsView, "scanAnimationDotsView");
        ArrayList arrayList = f222484o;
        arrayList.size();
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                kVar = (e) it.next();
                if (!((k) kVar).f222522m) {
                    break;
                }
            } else {
                kVar = null;
                break;
            }
        }
        if (kVar != null) {
            ((k) kVar).f222523n = j16;
        } else if (arrayList.size() < 10) {
            kVar = new k(context, scanAnimationDotsView);
            arrayList.add(kVar);
            ((k) kVar).f222523n = j16;
        } else {
            m2.e("MicroMsg.BaseScanDotsAnimationController", "recycledViewList exceed max size: %d", Integer.valueOf(arrayList.size()));
            kVar = null;
        }
        if (kVar != null) {
            ScanPoint[] scanPointArr = pointsResult.f149759a;
            if (scanPointArr != null) {
                kotlin.jvm.internal.o.d(scanPointArr);
                int i16 = pointsResult.f149760b;
                k kVar2 = (k) kVar;
                kVar2.f222518i = i16;
                for (int i17 = 0; i17 < i16; i17++) {
                    ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                    ArrayList arrayList2 = kVar2.f222519j;
                    ScanPoint scanPoint2 = (ScanPoint) n0.Y(arrayList2, i17);
                    if (scanPoint2 == null) {
                        scanPoint2 = new ScanPoint();
                        arrayList2.add(scanPoint2);
                    }
                    scanPoint2.setXFactor(scanPoint != null ? scanPoint.getXFactor() : 0.0f);
                    scanPoint2.setYFactor(scanPoint != null ? scanPoint.getYFactor() : 0.0f);
                    scanPoint2.setX(0.0f);
                    scanPoint2.setY(0.0f);
                }
            }
            k kVar3 = (k) kVar;
            kVar3.a(this.f222489h, this.f222490i, true);
            a listener = this.f222492n;
            kotlin.jvm.internal.o.g(listener, "listener");
            kVar3.f222517h = listener;
            AnimatorSet animatorSet = new AnimatorSet();
            kVar3.f222515f = animatorSet;
            animatorSet.setDuration(kVar3.f222523n);
            animatorSet.removeAllListeners();
            animatorSet.addListener(kVar3.f222516g);
            animatorSet.playTogether(kVar3.f222512c, kVar3.f222513d);
            animatorSet.start();
        } else {
            kVar = null;
        }
        if (kVar == null) {
            m2.e("MicroMsg.BaseScanDotsAnimationController", "addAnimationDotsGroup group obtain failed and ignore", null);
            return;
        }
        HashSet hashSet = this.f222488g;
        hashSet.size();
        hashSet.add(kVar);
    }

    @Override // eo3.f
    public void stopAnimation() {
        this.f222491m = true;
        HashSet hashSet = this.f222488g;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AnimatorSet animatorSet = ((k) ((e) it.next())).f222515f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        }
        hashSet.clear();
        this.f222491m = false;
    }
}
