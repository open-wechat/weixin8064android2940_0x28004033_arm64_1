package com.tencent.mm.plugin.luckymoney.story;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m implements View.OnTouchListener {

    /* renamed from: d */
    public float f137201d;

    /* renamed from: e */
    public float f137202e;

    /* renamed from: f */
    public long f137203f;

    /* renamed from: g */
    public boolean f137204g = false;

    /* renamed from: h */
    public final /* synthetic */ w f137205h;

    public m(w wVar) {
        this.f137205h = wVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        w wVar = this.f137205h;
        if (actionMasked == 0) {
            EnvelopeAppBarLayout envelopeAppBarLayout = wVar.f137234d;
            int i16 = EnvelopeAppBarLayout.Y1;
            envelopeAppBarLayout.g();
        }
        if (wVar.f137234d.G1) {
            if (motionEvent.getActionMasked() == 0) {
                Rect rect = new Rect();
                wVar.f137234d.K.getGlobalVisibleRect(rect);
                if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    this.f137201d = motionEvent.getRawX();
                    this.f137202e = motionEvent.getRawY();
                    boolean z16 = x8.f182599a;
                    this.f137203f = SystemClock.elapsedRealtime();
                    this.f137204g = true;
                } else {
                    this.f137204g = false;
                }
            } else if (motionEvent.getActionMasked() == 1 && this.f137204g) {
                long j16 = this.f137203f;
                boolean z17 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - j16 < 500) {
                    Rect rect2 = new Rect();
                    wVar.f137234d.K.getGlobalVisibleRect(rect2);
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    if (Math.abs(rawX - this.f137201d) <= 20.0f && Math.abs(rawY - this.f137202e) <= 20.0f && rect2.contains(rawX, rawY)) {
                        m2.j("MicroMsg.EnvelopeAppBarLayout", "click collapse view", null);
                        EnvelopeAppBarLayout envelopeAppBarLayout2 = wVar.f137234d;
                        envelopeAppBarLayout2.O1 = true;
                        envelopeAppBarLayout2.postDelayed(new l(this), 30L);
                    }
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
