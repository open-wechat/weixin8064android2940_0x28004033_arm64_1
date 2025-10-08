package com.tencent.mm.plugin.wenote.ui.nativenote.voiceview;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import bm4.c;
import bm4.d;
import bm4.e;
import bm4.f;
import bm4.g;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import r75.a0;

/* loaded from: classes13.dex */
public class NoteVoiceView extends FrameLayout implements c, a0 {

    /* renamed from: d */
    public ViewGroup f178074d;

    /* renamed from: e */
    public TextView f178075e;

    /* renamed from: f */
    public ImageButton f178076f;

    /* renamed from: g */
    public TextView f178077g;

    /* renamed from: h */
    public TextView f178078h;

    /* renamed from: i */
    public View f178079i;

    /* renamed from: m */
    public int f178080m;

    /* renamed from: n */
    public String f178081n;

    /* renamed from: o */
    public int f178082o;

    /* renamed from: p */
    public d f178083p;

    /* renamed from: q */
    public g f178084q;

    public NoteVoiceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f178081n = "";
        LayoutInflater.from(context).inflate(R.layout.c8e, (ViewGroup) this, true);
    }

    public static void e(NoteVoiceView noteVoiceView) {
        if (!noteVoiceView.f178083p.f(noteVoiceView.f178081n, noteVoiceView.f178082o)) {
            a.makeText(noteVoiceView.getContext(), R.string.ce1, 1).show();
            return;
        }
        noteVoiceView.f178075e.setKeepScreenOn(true);
        g gVar = noteVoiceView.f178084q;
        gVar.f17018a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f17023f.f178080m);
        gVar.f17018a = false;
        NoteVoiceView noteVoiceView2 = gVar.f17023f;
        noteVoiceView2.f178076f.setImageResource(R.raw.voicepost_pauseicon);
        noteVoiceView2.f178076f.setContentDescription(noteVoiceView2.getContext().getResources().getString(R.string.x5));
        gVar.sendEmptyMessage(4096);
    }

    @Override // bm4.c
    public void a() {
        m2.j("MicroMsg.NoteVoiceView", "onNotifyPausePlay !!", null);
        f();
    }

    @Override // bm4.c
    public void b(String str) {
        m2.j("MicroMsg.NoteVoiceView", "onNotifyResumePlay !!", null);
    }

    @Override // bm4.c
    public void c() {
        g gVar = this.f178084q;
        gVar.f17018a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f17023f.f178080m);
        this.f178075e.setKeepScreenOn(false);
    }

    @Override // bm4.c
    public void d(String str) {
        if (this.f178081n.equals(str)) {
            return;
        }
        g gVar = this.f178084q;
        gVar.f17018a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f17023f.f178080m);
        this.f178075e.setKeepScreenOn(false);
    }

    public final void f() {
        g gVar = this.f178084q;
        gVar.f17018a = true;
        gVar.removeMessages(4096);
        NoteVoiceView noteVoiceView = gVar.f17023f;
        noteVoiceView.f178076f.setImageResource(R.raw.voicepost_beginicon);
        noteVoiceView.f178076f.setContentDescription(noteVoiceView.getContext().getResources().getString(R.string.xf) + noteVoiceView.getContext().getResources().getString(R.string.h_i));
        this.f178075e.setKeepScreenOn(false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.NoteVoiceView", "on configuration changed, is paused ? %B", Boolean.valueOf(this.f178084q.f17018a));
        g gVar = this.f178084q;
        if (gVar.f17018a) {
            gVar.postDelayed(new e(this), 128L);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f178074d = (ViewGroup) findViewById(R.id.p62);
        this.f178077g = (TextView) findViewById(R.id.p60);
        this.f178078h = (TextView) findViewById(R.id.p64);
        this.f178075e = (TextView) findViewById(R.id.p61);
        this.f178076f = (ImageButton) findViewById(R.id.p5z);
        this.f178079i = findViewById(R.id.p7e);
        this.f178084q = new g(this, null);
        this.f178076f.setOnClickListener(new f(this));
    }

    public void setVoiceHelper(d dVar) {
        this.f178083p = dVar;
        dVar.b(this);
    }

    public NoteVoiceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f178081n = "";
        LayoutInflater.from(context).inflate(R.layout.c8e, (ViewGroup) this, true);
    }
}
