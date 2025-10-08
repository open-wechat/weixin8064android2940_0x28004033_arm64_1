package rv3;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class f0 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final kotlinx.coroutines.q0 G;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final GradientDrawable E;
    public float F;

    /* renamed from: o, reason: collision with root package name */
    public final View f350066o;

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f350067p;

    /* renamed from: q, reason: collision with root package name */
    public final int f350068q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f350069r;

    /* renamed from: s, reason: collision with root package name */
    public final mt3.a1 f350070s;

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f350071t;

    /* renamed from: u, reason: collision with root package name */
    public View f350072u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f350073v;

    /* renamed from: w, reason: collision with root package name */
    public h0 f350074w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f350075x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f350076y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f350077z;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        G = new d0(kotlinx.coroutines.p0.f293213d);
    }

    public f0(String str, androidx.lifecycle.y yVar, View view, ViewGroup viewGroup, int i16, boolean z16, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar) {
        super(str, yVar, view);
        this.f350066o = view;
        this.f350067p = viewGroup;
        this.f350068q = i16;
        this.f350069r = z16;
        this.f350070s = a1Var;
        this.f350071t = iVar;
        this.f350075x = oh5.h.a(new v(this));
        this.f350076y = oh5.h.a(new u(this));
        this.f350077z = oh5.h.a(new w(this));
        this.A = oh5.h.a(new s(this));
        this.B = oh5.h.a(new t(this));
        this.C = oh5.h.a(new r(this));
        oh5.g gVarA = oh5.h.a(new o(this));
        this.D = gVarA;
        oh5.g gVarA2 = oh5.h.a(new e0(this));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        SnsMethodCalculate.markStartTimeMs("getBackgroundColor", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        Integer num = (Integer) ((oh5.n) gVarA).getValue();
        SnsMethodCalculate.markEndTimeMs("getBackgroundColor", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        SnsMethodCalculate.markStartTimeMs("getStrokeColor", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        Integer num2 = (Integer) ((oh5.n) gVarA2).getValue();
        SnsMethodCalculate.markEndTimeMs("getStrokeColor", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        if (num2 != null) {
            gradientDrawable.setStroke(is4.a.b(view != null ? view.getContext() : null, 1), num2.intValue());
        }
        this.E = gradientDrawable;
    }

    public static final /* synthetic */ View x(f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdHotDiscussedBar$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        View view = f0Var.f350072u;
        SnsMethodCalculate.markEndTimeMs("access$getMAdHotDiscussedBar$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        return view;
    }

    public final TextView A() {
        SnsMethodCalculate.markStartTimeMs("getMLabelTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        TextView textView = (TextView) ((oh5.n) this.f350076y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLabelTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        return textView;
    }

    public final TextView B() {
        SnsMethodCalculate.markStartTimeMs("getMTitleTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        TextView textView = (TextView) ((oh5.n) this.f350077z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMTitleTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0388 A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0392 A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0398 A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03ac A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03b6 A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03bc A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c2 A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03fd A[Catch: all -> 0x04f4, TryCatch #2 {all -> 0x04f4, blocks: (B:212:0x0379, B:214:0x0388, B:216:0x038e, B:218:0x0392, B:221:0x0398, B:222:0x03a6, B:224:0x03ac, B:226:0x03b2, B:228:0x03b6, B:231:0x03bc, B:232:0x03be, B:234:0x03c2, B:236:0x03f2, B:240:0x03fd, B:248:0x0412, B:249:0x0418, B:251:0x0423), top: B:343:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x044f A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0455 A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04ad A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04c3 A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04cd A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04d3 A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04dc A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04e6 A[Catch: all -> 0x04f2, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04ec A[Catch: all -> 0x04f2, TRY_LEAVE, TryCatch #1 {all -> 0x04f2, blocks: (B:253:0x0434, B:255:0x0442, B:257:0x0448, B:262:0x0455, B:266:0x0460, B:270:0x046c, B:274:0x0477, B:278:0x0483, B:284:0x0493, B:286:0x0499, B:288:0x049f, B:290:0x04a3, B:293:0x04a9, B:295:0x04af, B:297:0x04c3, B:299:0x04c9, B:301:0x04cd, B:304:0x04d3, B:305:0x04d8, B:307:0x04dc, B:309:0x04e2, B:311:0x04e6, B:314:0x04ec, B:281:0x048a, B:277:0x047e, B:273:0x0473, B:269:0x0467, B:265:0x045c, B:294:0x04ad, B:260:0x044f), top: B:341:0x0434 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a1  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 1388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.f0.d(java.lang.Object, boolean):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        super.u((SnsInfo) obj);
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdBarContainerHelper");
        ViewGroup viewGroup = this.f350067p;
        bv3.y0.c(viewGroup);
        bv3.y0.o(viewGroup, false);
        m2.j("AdBarContainerHelper", "resetUI", null);
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdBarContainerHelper");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
    }

    public final TextView y() {
        SnsMethodCalculate.markStartTimeMs("getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        TextView textView = (TextView) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        return textView;
    }

    public final FrameLayout z() {
        SnsMethodCalculate.markStartTimeMs("getMHeadImageListContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getMHeadImageListContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        return frameLayout;
    }
}
