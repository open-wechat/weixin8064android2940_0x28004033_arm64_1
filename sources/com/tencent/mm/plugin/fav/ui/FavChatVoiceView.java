package com.tencent.mm.plugin.fav.ui;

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

/* loaded from: classes13.dex */
public class FavChatVoiceView extends TextView implements zz.a0, r75.a0 {

    /* renamed from: d */
    public boolean f94759d;

    /* renamed from: e */
    public AlphaAnimation f94760e;

    /* renamed from: f */
    public AnimationDrawable f94761f;

    /* renamed from: g */
    public final Context f94762g;

    /* renamed from: h */
    public String f94763h;

    /* renamed from: i */
    public int f94764i;

    /* renamed from: m */
    public vz1.a3 f94765m;

    public FavChatVoiceView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f94759d = false;
        this.f94763h = "";
        this.f94762g = context;
        c();
    }

    public static void b(FavChatVoiceView favChatVoiceView) {
        if (!favChatVoiceView.f94765m.e(favChatVoiceView.f94763h, favChatVoiceView.f94764i)) {
            co.a.makeText(favChatVoiceView.getContext(), R.string.ce1, 1).show();
        } else {
            if (favChatVoiceView.f94759d) {
                return;
            }
            favChatVoiceView.f94759d = true;
            favChatVoiceView.setCompoundDrawablesWithIntrinsicBounds(favChatVoiceView.f94761f, (Drawable) null, (Drawable) null, (Drawable) null);
            favChatVoiceView.f94761f.stop();
            favChatVoiceView.f94761f.start();
        }
    }

    @Override // zz.a0
    public void a(String str, int i16) {
        if (this.f94763h.equals(str)) {
            return;
        }
        d();
    }

    public final void c() throws Resources.NotFoundException {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        this.f94760e = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f94760e.setRepeatCount(-1);
        this.f94760e.setRepeatMode(2);
        this.f94761f = new s05.a();
        Drawable drawable = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f1);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f94761f.addFrame(drawable, 300);
        Drawable drawable2 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f2);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f94761f.addFrame(drawable2, 300);
        Drawable drawable3 = getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.f94761f.addFrame(drawable3, 300);
        this.f94761f.setOneShot(false);
        this.f94761f.setVisible(true, true);
    }

    public void d() {
        AlphaAnimation alphaAnimation = this.f94760e;
        if (alphaAnimation != null && alphaAnimation.isInitialized()) {
            setAnimation(null);
        }
        this.f94759d = false;
        setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.raw.chatfrom_voice_playing_new), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f94761f.stop();
        this.f94765m.f();
    }

    @Override // zz.a0
    public void onFinish() {
        d();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(new r0(this));
    }

    @Override // zz.a0
    public void onPause() {
        d();
    }

    public void setVoiceHelper(vz1.a3 a3Var) {
        this.f94765m = a3Var;
        List list = a3Var.f387293o;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this == ((zz.a0) it.next())) {
                return;
            }
        }
        ((LinkedList) list).add(this);
    }

    public FavChatVoiceView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f94759d = false;
        this.f94763h = "";
        this.f94762g = context;
        c();
    }
}
