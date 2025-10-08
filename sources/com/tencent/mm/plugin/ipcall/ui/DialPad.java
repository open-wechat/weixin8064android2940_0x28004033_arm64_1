package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public class DialPad extends RelativeLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: i */
    public static final String[] f134051i = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#"};

    /* renamed from: m */
    public static final String[] f134052m = {"", "ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ", "", "+", ""};

    /* renamed from: d */
    public boolean f134053d;

    /* renamed from: e */
    public final Map f134054e;

    /* renamed from: f */
    public final Map f134055f;

    /* renamed from: g */
    public final Map f134056g;

    /* renamed from: h */
    public b f134057h;

    public DialPad(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f134053d = false;
        this.f134054e = new HashMap();
        this.f134055f = new HashMap();
        HashMap map = new HashMap();
        this.f134056g = map;
        LayoutInflater.from(getContext()).inflate(R.layout.a46, this);
        float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.a30);
        float dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.a32);
        float dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.a31);
        String[] strArr = f134051i;
        String str = strArr[0];
        String[] strArr2 = f134052m;
        a(R.id.cyl, str, strArr2[0], dimensionPixelSize);
        a(R.id.cyr, strArr[1], strArr2[1], dimensionPixelSize);
        a(R.id.cyq, strArr[2], strArr2[2], dimensionPixelSize);
        a(R.id.cyj, strArr[3], strArr2[3], dimensionPixelSize);
        a(R.id.cyi, strArr[4], strArr2[4], dimensionPixelSize);
        a(R.id.cyo, strArr[5], strArr2[5], dimensionPixelSize);
        a(R.id.cym, strArr[6], strArr2[6], dimensionPixelSize);
        a(R.id.cyh, strArr[7], strArr2[7], dimensionPixelSize);
        a(R.id.cyk, strArr[8], strArr2[8], dimensionPixelSize);
        a(R.id.cyp, strArr[9], strArr2[9], dimensionPixelSize3);
        a(R.id.cys, strArr[10], strArr2[10], dimensionPixelSize);
        a(R.id.cyn, strArr[11], strArr2[11], dimensionPixelSize2);
        map.put(Integer.valueOf(R.id.d1q), findViewById(R.id.d1q));
        map.put(Integer.valueOf(R.id.d1w), findViewById(R.id.d1w));
        map.put(Integer.valueOf(R.id.d1u), findViewById(R.id.d1u));
        map.put(Integer.valueOf(R.id.d1k), findViewById(R.id.d1k));
        map.put(Integer.valueOf(R.id.d1j), findViewById(R.id.d1j));
        for (View view : map.values()) {
            if (this.f134053d) {
                view.setBackgroundDrawable(getResources().getDrawable(R.color.a8h));
            } else {
                view.setBackgroundDrawable(getResources().getDrawable(R.color.jx));
            }
        }
        setClipToPadding(false);
        setClipChildren(false);
    }

    public final void a(int i16, String str, String str2, float f16) {
        DialNumberButton dialNumberButton = (DialNumberButton) findViewById(i16);
        dialNumberButton.getClass();
        if (!x8.K0(str) && str.length() == 1) {
            dialNumberButton.f134049d.setText(str);
        }
        if (!x8.K0(str2) || "1".equals(str)) {
            dialNumberButton.f134050e.setText(str2);
            dialNumberButton.f134050e.setVisibility(0);
        } else {
            dialNumberButton.f134050e.setVisibility(8);
        }
        dialNumberButton.f134049d.setTextSize(0, f16);
        dialNumberButton.setOnClickListener(this);
        dialNumberButton.setOnLongClickListener(this);
        dialNumberButton.setInTalkUIMode(this.f134053d);
        this.f134054e.put(Integer.valueOf(i16), dialNumberButton);
        this.f134055f.put(str, dialNumberButton);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c5  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/ipcall/ui/DialPad"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.util.Map r0 = r6.f134054e
            int r1 = r7.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto Ld0
            java.util.Map r0 = r6.f134054e
            int r7 = r7.getId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r7 = r0.get(r7)
            com.tencent.mm.plugin.ipcall.ui.DialNumberButton r7 = (com.tencent.mm.plugin.ipcall.ui.DialNumberButton) r7
            java.lang.String r0 = r7.getNumberText()
            java.lang.String r7 = r7.getOtherText()
            com.tencent.mm.plugin.ipcall.model.r r1 = com.tencent.mm.plugin.ipcall.model.r.fa()
            od4.c r1 = r1.f134044r
            if (r1 != 0) goto L5c
            com.tencent.mm.plugin.ipcall.model.r r1 = com.tencent.mm.plugin.ipcall.model.r.fa()
            od4.c r2 = new od4.c
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2.<init>(r3)
            r1.f134044r = r2
        L5c:
            com.tencent.mm.plugin.ipcall.model.r r1 = com.tencent.mm.plugin.ipcall.model.r.fa()
            od4.c r1 = r1.f134044r
            r1.getClass()
            r2 = -1
            if (r0 == 0) goto L84
            java.lang.String r3 = ""
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L71
            goto L84
        L71:
            java.util.HashMap r3 = od4.c.f318772c
            boolean r4 = r3.containsKey(r0)
            if (r4 == 0) goto L84
            java.lang.Object r3 = r3.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L85
        L84:
            r3 = r2
        L85:
            if (r3 != r2) goto L88
            goto Lc1
        L88:
            android.content.Context r2 = od4.c.f318773d
            android.content.ContentResolver r2 = r2.getContentResolver()
            java.lang.String r4 = "dtmf_tone"
            r5 = 1
            int r2 = android.provider.Settings.System.getInt(r2, r4, r5)
            if (r2 != r5) goto L99
            r2 = r5
            goto L9a
        L99:
            r2 = 0
        L9a:
            if (r2 != 0) goto L9d
            goto Lc1
        L9d:
            mf1.h r2 = nf1.f.aa()
            android.media.AudioManager r2 = r2.c()
            int r2 = r2.getRingerMode()
            if (r2 == 0) goto Lc1
            if (r2 != r5) goto Lae
            goto Lc1
        Lae:
            java.lang.Object r2 = r1.f318774a
            monitor-enter(r2)
            android.media.ToneGenerator r1 = r1.f318775b     // Catch: java.lang.Throwable -> Lbe
            if (r1 != 0) goto Lb7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lbe
            goto Lc1
        Lb7:
            r4 = 250(0xfa, float:3.5E-43)
            r1.startTone(r3, r4)     // Catch: java.lang.Throwable -> Lbe
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lbe
            goto Lc1
        Lbe:
            r7 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lbe
            throw r7
        Lc1:
            com.tencent.mm.plugin.ipcall.ui.b r1 = r6.f134057h
            if (r1 == 0) goto Ld0
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r2 != 0) goto Lcc
            goto Lcd
        Lcc:
            r0 = r7
        Lcd:
            r1.a(r0)
        Ld0:
            java.lang.String r7 = "com/tencent/mm/plugin/ipcall/ui/DialPad"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r7, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.ui.DialPad.onClick(android.view.View):void");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPad", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Map map = this.f134054e;
        if (!((HashMap) map).containsKey(Integer.valueOf(view.getId()))) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/ipcall/ui/DialPad", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        DialNumberButton dialNumberButton = (DialNumberButton) ((HashMap) map).get(Integer.valueOf(view.getId()));
        String numberText = dialNumberButton.getNumberText();
        String otherText = dialNumberButton.getOtherText();
        b bVar = this.f134057h;
        if (bVar != null) {
            if (x8.K0(numberText)) {
                numberText = otherText;
            }
            bVar.b(numberText);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/ipcall/ui/DialPad", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DialPad", "onViewAdded, class: %s", view.getClass().getSimpleName());
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DialPad", "onViewRemoved, class: %s", view.getClass().getSimpleName());
    }

    public void setDialButtonClickListener(b bVar) {
        this.f134057h = bVar;
    }

    public void setTalkUIMode(boolean z16) {
        this.f134053d = z16;
        Iterator it = ((HashMap) this.f134054e).values().iterator();
        while (it.hasNext()) {
            ((DialNumberButton) it.next()).setInTalkUIMode(z16);
        }
        for (View view : ((HashMap) this.f134056g).values()) {
            if (this.f134053d) {
                view.setBackgroundDrawable(getResources().getDrawable(R.color.a8h));
            } else {
                view.setBackgroundDrawable(getResources().getDrawable(R.color.jx));
            }
        }
    }
}
