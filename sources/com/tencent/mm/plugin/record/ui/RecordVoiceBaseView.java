package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oh3.a3;
import oh3.z2;

/* loaded from: classes7.dex */
public class RecordVoiceBaseView extends TextView implements z2, r75.a0 {

    /* renamed from: d */
    public boolean f146110d;

    /* renamed from: e */
    public AlphaAnimation f146111e;

    /* renamed from: f */
    public AnimationDrawable f146112f;

    /* renamed from: g */
    public final Context f146113g;

    /* renamed from: h */
    public a3 f146114h;

    /* renamed from: i */
    public int f146115i;

    /* renamed from: m */
    public String f146116m;

    /* renamed from: n */
    public int f146117n;

    public RecordVoiceBaseView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f146110d = false;
        this.f146115i = -1;
        this.f146116m = "";
        this.f146113g = context;
        b();
    }

    public static void a(RecordVoiceBaseView recordVoiceBaseView) {
        if (!recordVoiceBaseView.f146114h.b(recordVoiceBaseView.f146116m, recordVoiceBaseView.f146117n)) {
            co.a.makeText(recordVoiceBaseView.getContext(), R.string.ce1, 1).show();
        } else {
            if (recordVoiceBaseView.f146110d) {
                return;
            }
            recordVoiceBaseView.f146110d = true;
            recordVoiceBaseView.setCompoundDrawablesWithIntrinsicBounds(recordVoiceBaseView.f146112f, (Drawable) null, (Drawable) null, (Drawable) null);
            recordVoiceBaseView.f146112f.stop();
            recordVoiceBaseView.f146112f.start();
        }
    }

    public final void b() throws Resources.NotFoundException {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        this.f146111e = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f146111e.setRepeatCount(-1);
        this.f146111e.setRepeatMode(2);
        this.f146112f = new s05.a();
        Drawable drawable = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f1);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f146112f.addFrame(drawable, 300);
        Drawable drawable2 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f2);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f146112f.addFrame(drawable2, 300);
        Drawable drawable3 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.f146112f.addFrame(drawable3, 300);
        this.f146112f.setOneShot(false);
        this.f146112f.setVisible(true, true);
    }

    public void c() {
        AlphaAnimation alphaAnimation = this.f146111e;
        if (alphaAnimation != null && alphaAnimation.isInitialized()) {
            setAnimation(null);
        }
        this.f146110d = false;
        setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.raw.chatfrom_voice_playing_new), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f146112f.stop();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(new g2(this));
    }

    public void setVoiceHelper(a3 a3Var) {
        this.f146114h = a3Var;
        List list = a3Var.f319626o;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this == ((z2) it.next())) {
                return;
            }
        }
        ((LinkedList) list).add(this);
    }

    public RecordVoiceBaseView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f146110d = false;
        this.f146115i = -1;
        this.f146116m = "";
        this.f146113g = context;
        b();
    }
}
