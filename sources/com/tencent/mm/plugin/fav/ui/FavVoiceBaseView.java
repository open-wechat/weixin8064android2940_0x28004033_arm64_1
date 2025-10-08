package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class FavVoiceBaseView extends LinearLayout implements zz.a0, r75.a0 {

    /* renamed from: n */
    public static final /* synthetic */ int f94881n = 0;

    /* renamed from: d */
    public ViewGroup f94882d;

    /* renamed from: e */
    public TextView f94883e;

    /* renamed from: f */
    public ImageButton f94884f;

    /* renamed from: g */
    public TextView f94885g;

    /* renamed from: h */
    public final String f94886h;

    /* renamed from: i */
    public vz1.a3 f94887i;

    /* renamed from: m */
    public da f94888m;

    public FavVoiceBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94886h = "";
    }

    public static void b(FavVoiceBaseView favVoiceBaseView) {
        if (!favVoiceBaseView.f94887i.e(favVoiceBaseView.f94886h, 0)) {
            co.a.makeText(favVoiceBaseView.getContext(), R.string.ce1, 1).show();
        } else {
            favVoiceBaseView.f94883e.setKeepScreenOn(true);
            favVoiceBaseView.f94888m.b();
        }
    }

    @Override // zz.a0
    public void a(String str, int i16) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(this.f94886h)) {
            this.f94883e.setKeepScreenOn(true);
            this.f94888m.b();
        } else {
            this.f94888m.d();
            this.f94883e.setKeepScreenOn(false);
        }
    }

    public boolean c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVoiceBaseView", "pause play", null);
        boolean zD = this.f94887i.d();
        da daVar = this.f94888m;
        daVar.f95009a = true;
        daVar.removeMessages(4096);
        FavVoiceBaseView favVoiceBaseView = daVar.f95014f;
        favVoiceBaseView.f94884f.setImageResource(R.raw.voicepost_beginicon);
        favVoiceBaseView.f94884f.setContentDescription(favVoiceBaseView.getContext().getResources().getString(R.string.xf));
        this.f94883e.setKeepScreenOn(false);
        return zD;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVoiceBaseView", "on configuration changed, is paused ? %B", Boolean.valueOf(this.f94888m.f95009a));
        da daVar = this.f94888m;
        if (daVar.f95009a) {
            daVar.postDelayed(new ba(this), 128L);
        }
    }

    @Override // zz.a0
    public void onFinish() {
        this.f94887i.f();
        this.f94888m.d();
        this.f94883e.setKeepScreenOn(false);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f94882d = (ViewGroup) findViewById(R.id.p62);
        this.f94885g = (TextView) findViewById(R.id.p60);
        this.f94883e = (TextView) findViewById(R.id.p61);
        this.f94884f = (ImageButton) findViewById(R.id.p5z);
        this.f94888m = new da(this, null);
        this.f94884f.setOnClickListener(new ca(this));
    }

    @Override // zz.a0
    public void onPause() {
        c();
    }

    public void setVoiceHelper(vz1.a3 a3Var) {
        this.f94887i = a3Var;
        List list = a3Var.f387293o;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this == ((zz.a0) it.next())) {
                return;
            }
        }
        ((LinkedList) list).add(this);
    }
}
