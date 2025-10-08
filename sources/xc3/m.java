package xc3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class m implements View.OnTouchListener, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f422349d = {false};

    /* renamed from: e, reason: collision with root package name */
    public final boolean f422350e;

    /* renamed from: f, reason: collision with root package name */
    public final int f422351f;

    /* renamed from: g, reason: collision with root package name */
    public final String f422352g;

    /* renamed from: h, reason: collision with root package name */
    public final String f422353h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f422354i;

    public m(View view, String str, String str2) {
        this.f422350e = false;
        this.f422351f = -1;
        this.f422352g = "";
        this.f422353h = "";
        this.f422354i = true;
        if (str.equals("ce_open_lm")) {
            r.INSTANCE.Va();
        }
        this.f422354i = true;
        this.f422351f = -1;
        this.f422352g = str;
        this.f422353h = str2;
        if (view != null) {
            view.setOnTouchListener(this);
            this.f422350e = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = this.f422352g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
        } catch (Throwable th6) {
            m2.e("MicroMsg.SCH", "SCH onClick failed:" + th6, null);
        }
        if (!this.f422354i) {
            ie0.a.h(this, "com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean[] zArr = this.f422349d;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            int i16 = this.f422351f;
            String strA = i16 > 0 ? l.a(i16) : "";
            r rVar = r.INSTANCE;
            rVar.ia(str, this.f422353h, strA);
            MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535);
            if (this.f422350e) {
                rVar.Fg(str, motionEventObtain, false);
            } else {
                rVar.r2(str, motionEventObtain);
            }
            rVar.G9(str);
            motionEventObtain.recycle();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[Catch: all -> 0x0061, TRY_ENTER, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x001f, B:7:0x0031, B:16:0x0045, B:17:0x004c, B:19:0x0054, B:21:0x005b), top: B:27:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x001f, B:7:0x0031, B:16:0x0045, B:17:0x004c, B:19:0x0054, B:21:0x005b), top: B:27:0x001f }] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r9)
            r4.add(r10)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r8
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r9 = 0
            boolean r0 = r8.f422354i     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L31
            java.lang.String r3 = "com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper"
            java.lang.String r4 = "android/view/View$OnTouchListener"
            java.lang.String r5 = "onTouch"
            java.lang.String r6 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r1 = 0
            r2 = r8
            ie0.a.i(r1, r2, r3, r4, r5, r6)
            return r9
        L31:
            int r0 = r10.getAction()     // Catch: java.lang.Throwable -> L61
            xc3.r r1 = xc3.r.INSTANCE
            r2 = 1
            java.lang.String r3 = r8.f422352g
            if (r0 == 0) goto L4c
            if (r0 == r2) goto L45
            r4 = 5
            if (r0 == r4) goto L4c
            r2 = 6
            if (r0 == r2) goto L45
            goto L76
        L45:
            r1.r2(r3, r10)     // Catch: java.lang.Throwable -> L61
            r1.G9(r3)     // Catch: java.lang.Throwable -> L61
            goto L76
        L4c:
            boolean[] r10 = r8.f422349d     // Catch: java.lang.Throwable -> L61
            r10[r9] = r2     // Catch: java.lang.Throwable -> L61
            int r10 = r8.f422351f     // Catch: java.lang.Throwable -> L61
            if (r10 <= 0) goto L59
            java.lang.String r10 = xc3.l.a(r10)     // Catch: java.lang.Throwable -> L61
            goto L5b
        L59:
            java.lang.String r10 = ""
        L5b:
            java.lang.String r0 = r8.f422353h     // Catch: java.lang.Throwable -> L61
            r1.ia(r3, r0, r10)     // Catch: java.lang.Throwable -> L61
            goto L76
        L61:
            r10 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SCH onTouch failed: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.SCH"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r10, r0)
        L76:
            java.lang.String r4 = "com/tencent/mm/plugin/normsg/api/NormsgSmartClickHelper"
            java.lang.String r5 = "android/view/View$OnTouchListener"
            java.lang.String r6 = "onTouch"
            java.lang.String r7 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r2 = 0
            r3 = r8
            ie0.a.i(r2, r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: xc3.m.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
