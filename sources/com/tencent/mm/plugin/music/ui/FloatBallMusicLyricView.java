package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.ui.view.MarqueeLyricView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class FloatBallMusicLyricView extends LinearLayout {

    /* renamed from: i */
    public static final /* synthetic */ int f141849i = 0;

    /* renamed from: d */
    public TextView f141850d;

    /* renamed from: e */
    public MarqueeLyricView f141851e;

    /* renamed from: f */
    public ia3.a f141852f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.music.player.base.k f141853g;

    /* renamed from: h */
    public final IListener f141854h;

    /* renamed from: com.tencent.mm.plugin.music.ui.FloatBallMusicLyricView$3 */
    public class AnonymousClass3 extends IListener<MusicPlayerEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
            if (musicPlayerEvent.f51857g.f213155a != 6) {
                return false;
            }
            x3.h(new c(this, musicPlayerEvent));
            return false;
        }
    }

    public FloatBallMusicLyricView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setMusicLyric(String str) {
        m2.j("MicroMsg.FloatBallMusicLyricView", "setMusicLyric: %s", str);
        if (this.f141851e != null) {
            ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
            this.f141852f = aVarZ;
            if (aVarZ == null) {
                this.f141851e.setVisibility(8);
                return;
            }
            if (!x8.K0(aVarZ.field_songHAlbumUrl)) {
                this.f141851e.setVisibility(8);
                return;
            }
            this.f141851e.setVisibility(8);
            ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).E(this.f141852f, false, false);
        }
    }

    private void setMusicTitle(String str) {
        TextView textView = this.f141850d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setMusicWrapper(iv0.r rVar) {
        setMusicTitle(rVar.f272610g);
        setMusicLyric(rVar.f272617q);
    }

    public FloatBallMusicLyricView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f141852f = null;
        a aVar = new a(this);
        this.f141853g = aVar;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);
        this.f141854h = anonymousClass3;
        ad.b(context).inflate(R.layout.bao, (ViewGroup) this, true);
        this.f141850d = (TextView) findViewById(R.id.k04);
        this.f141851e = (MarqueeLyricView) findViewById(R.id.jza);
        anonymousClass3.alive();
        LinkedList linkedList = ((ja3.b) ca3.t.g().a()).f278928j;
        if (linkedList.contains(aVar)) {
            return;
        }
        linkedList.add(aVar);
    }
}
