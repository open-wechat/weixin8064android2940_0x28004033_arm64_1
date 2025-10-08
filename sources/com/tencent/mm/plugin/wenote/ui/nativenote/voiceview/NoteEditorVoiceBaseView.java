package com.tencent.mm.plugin.wenote.ui.nativenote.voiceview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import bm4.c;
import bm4.d;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import r75.a0;

/* loaded from: classes13.dex */
public class NoteEditorVoiceBaseView extends TextView implements c, a0 {

    /* renamed from: d */
    public boolean f178067d;

    /* renamed from: e */
    public AlphaAnimation f178068e;

    /* renamed from: f */
    public AnimationDrawable f178069f;

    /* renamed from: g */
    public final Context f178070g;

    /* renamed from: h */
    public String f178071h;

    /* renamed from: i */
    public int f178072i;

    /* renamed from: m */
    public d f178073m;

    public NoteEditorVoiceBaseView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f178067d = false;
        this.f178071h = "";
        this.f178070g = context;
        f();
    }

    public static void e(NoteEditorVoiceBaseView noteEditorVoiceBaseView) {
        if (!noteEditorVoiceBaseView.f178073m.f(noteEditorVoiceBaseView.f178071h, noteEditorVoiceBaseView.f178072i)) {
            a.makeText(noteEditorVoiceBaseView.getContext(), R.string.ce1, 1).show();
        } else {
            if (noteEditorVoiceBaseView.f178067d) {
                return;
            }
            noteEditorVoiceBaseView.f178067d = true;
            noteEditorVoiceBaseView.setCompoundDrawablesWithIntrinsicBounds(noteEditorVoiceBaseView.f178069f, (Drawable) null, (Drawable) null, (Drawable) null);
            noteEditorVoiceBaseView.f178069f.stop();
            noteEditorVoiceBaseView.f178069f.start();
        }
    }

    @Override // bm4.c
    public void a() {
    }

    @Override // bm4.c
    public void b(String str) {
    }

    @Override // bm4.c
    public void c() {
        g();
    }

    @Override // bm4.c
    public void d(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(this.f178071h)) {
            return;
        }
        g();
    }

    public final void f() throws Resources.NotFoundException {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        this.f178068e = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f178068e.setRepeatCount(-1);
        this.f178068e.setRepeatMode(2);
        this.f178069f = new s05.a();
        Drawable drawable = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f1);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f178069f.addFrame(drawable, 300);
        Drawable drawable2 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f2);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f178069f.addFrame(drawable2, 300);
        Drawable drawable3 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.f178069f.addFrame(drawable3, 300);
        this.f178069f.setOneShot(false);
        this.f178069f.setVisible(true, true);
    }

    public void g() {
        AlphaAnimation alphaAnimation = this.f178068e;
        if (alphaAnimation != null && alphaAnimation.isInitialized()) {
            setAnimation(null);
        }
        this.f178067d = false;
        setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.raw.chatfrom_voice_playing_new), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f178069f.stop();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(new bm4.a(this));
    }

    public void setVoiceHelper(d dVar) {
        this.f178073m = dVar;
        dVar.b(this);
    }

    public NoteEditorVoiceBaseView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f178067d = false;
        this.f178071h = "";
        this.f178070g = context;
        f();
    }
}
