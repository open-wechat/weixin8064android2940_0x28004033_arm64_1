package com.tencent.mm.plugin.component.editor.widget.voiceview;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r75.a0;
import zp1.c;
import zp1.d;
import zp1.e;
import zp1.f;
import zp1.g;

/* loaded from: classes13.dex */
public class VoiceView extends FrameLayout implements c, a0 {

    /* renamed from: d */
    public ViewGroup f91226d;

    /* renamed from: e */
    public TextView f91227e;

    /* renamed from: f */
    public ImageButton f91228f;

    /* renamed from: g */
    public TextView f91229g;

    /* renamed from: h */
    public TextView f91230h;

    /* renamed from: i */
    public View f91231i;

    /* renamed from: m */
    public int f91232m;

    /* renamed from: n */
    public String f91233n;

    /* renamed from: o */
    public int f91234o;

    /* renamed from: p */
    public d f91235p;

    /* renamed from: q */
    public g f91236q;

    public VoiceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f91233n = "";
        LayoutInflater.from(context).inflate(R.layout.a5x, (ViewGroup) this, true);
    }

    public static void e(VoiceView voiceView) {
        if (!voiceView.f91235p.d(voiceView.f91233n, voiceView.f91234o)) {
            a.makeText(voiceView.getContext(), R.string.ce1, 1).show();
            return;
        }
        voiceView.f91227e.setKeepScreenOn(true);
        g gVar = voiceView.f91236q;
        gVar.f446671a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f446676f.f91232m);
        gVar.f446671a = false;
        VoiceView voiceView2 = gVar.f446676f;
        voiceView2.f91228f.setImageResource(R.raw.voicepost_pauseicon);
        voiceView2.f91228f.setContentDescription(voiceView2.getContext().getResources().getString(R.string.x5));
        gVar.sendEmptyMessage(4096);
    }

    @Override // zp1.c
    public void a() {
    }

    @Override // zp1.c
    public void b(String str) {
    }

    @Override // zp1.c
    public void c() {
        g gVar = this.f91236q;
        gVar.f446671a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f446676f.f91232m);
        this.f91227e.setKeepScreenOn(false);
    }

    @Override // zp1.c
    public void d(String str) {
        if (this.f91233n.equals(str)) {
            return;
        }
        g gVar = this.f91236q;
        gVar.f446671a = false;
        gVar.removeMessages(4096);
        gVar.b(gVar.f446676f.f91232m);
        this.f91227e.setKeepScreenOn(false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.NoteVoiceView", "on configuration changed, is paused ? %B", Boolean.valueOf(this.f91236q.f446671a));
        g gVar = this.f91236q;
        if (gVar.f446671a) {
            gVar.postDelayed(new e(this), 128L);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f91226d = (ViewGroup) findViewById(R.id.p62);
        this.f91229g = (TextView) findViewById(R.id.p60);
        this.f91230h = (TextView) findViewById(R.id.p64);
        this.f91227e = (TextView) findViewById(R.id.p61);
        this.f91228f = (ImageButton) findViewById(R.id.p5z);
        this.f91231i = findViewById(R.id.p7e);
        this.f91236q = new g(this, null);
        this.f91228f.setOnClickListener(new f(this));
    }

    public void setVoiceHelper(d dVar) {
        this.f91235p = dVar;
        List list = dVar.f446668p;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this == ((c) it.next())) {
                return;
            }
        }
        ((LinkedList) list).add(this);
    }

    public VoiceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f91233n = "";
        LayoutInflater.from(context).inflate(R.layout.a5x, (ViewGroup) this, true);
    }
}
