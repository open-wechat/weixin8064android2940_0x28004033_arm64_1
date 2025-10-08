package com.tencent.mm.plugin.component.editor.widget.voiceview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import r75.a0;
import zp1.c;
import zp1.d;

/* loaded from: classes13.dex */
public class EditorVoiceBaseView extends TextView implements c, a0 {

    /* renamed from: d */
    public boolean f91221d;

    /* renamed from: e */
    public AlphaAnimation f91222e;

    /* renamed from: f */
    public AnimationDrawable f91223f;

    /* renamed from: g */
    public final Context f91224g;

    /* renamed from: h */
    public final String f91225h;

    public EditorVoiceBaseView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f91221d = false;
        this.f91225h = "";
        this.f91224g = context;
        f();
    }

    public static void e(EditorVoiceBaseView editorVoiceBaseView) {
        editorVoiceBaseView.getClass();
        if (!d.b().d(editorVoiceBaseView.f91225h, 0)) {
            a.makeText(editorVoiceBaseView.getContext(), R.string.ce1, 1).show();
        } else {
            if (editorVoiceBaseView.f91221d) {
                return;
            }
            editorVoiceBaseView.f91221d = true;
            editorVoiceBaseView.setCompoundDrawablesWithIntrinsicBounds(editorVoiceBaseView.f91223f, (Drawable) null, (Drawable) null, (Drawable) null);
            editorVoiceBaseView.f91223f.stop();
            editorVoiceBaseView.f91223f.start();
        }
    }

    @Override // zp1.c
    public void a() {
    }

    @Override // zp1.c
    public void b(String str) {
    }

    @Override // zp1.c
    public void c() {
        g();
    }

    @Override // zp1.c
    public void d(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(this.f91225h)) {
            return;
        }
        g();
    }

    public final void f() throws Resources.NotFoundException {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        this.f91222e = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f91222e.setRepeatCount(-1);
        this.f91222e.setRepeatMode(2);
        this.f91223f = new s05.a();
        Drawable drawable = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f1);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f91223f.addFrame(drawable, 300);
        Drawable drawable2 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f2);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f91223f.addFrame(drawable2, 300);
        Drawable drawable3 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.f91223f.addFrame(drawable3, 300);
        this.f91223f.setOneShot(false);
        this.f91223f.setVisible(true, true);
    }

    public void g() {
        AlphaAnimation alphaAnimation = this.f91222e;
        if (alphaAnimation != null && alphaAnimation.isInitialized()) {
            setAnimation(null);
        }
        this.f91221d = false;
        setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.raw.chatfrom_voice_playing_new), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f91223f.stop();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(new zp1.a(this));
    }

    public EditorVoiceBaseView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f91221d = false;
        this.f91225h = "";
        this.f91224g = context;
        f();
    }
}
