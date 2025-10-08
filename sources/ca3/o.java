package ca3;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.URL;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class o implements e {

    /* renamed from: a, reason: collision with root package name */
    public g f21319a;

    /* renamed from: b, reason: collision with root package name */
    public iv0.r f21320b;

    @Override // ca3.e
    public void a() {
        pa3.b bVarK = t.k();
        bVarK.getClass();
        m2.j("MicroMsg.Music.MusicAudioFocusHelper", "abandonFocus", null);
        AudioManager audioManager = bVarK.f326164a;
        if (audioManager == null) {
            return;
        }
        audioManager.abandonAudioFocus(bVarK.f326165b);
    }

    @Override // ca3.e
    public void b(iv0.r rVar) {
    }

    @Override // ca3.e
    public String c(String str) {
        return str;
    }

    @Override // ca3.e
    public boolean d(iv0.r rVar) {
        this.f21320b = rVar;
        return true;
    }

    @Override // ca3.e
    public boolean f(int i16) {
        return true;
    }

    @Override // ca3.e
    public void g(iv0.r rVar) {
    }

    @Override // ca3.e
    public void h(iv0.r rVar) {
        this.f21320b = rVar;
    }

    @Override // ca3.e
    public void i(iv0.r rVar) {
    }

    @Override // ca3.e
    public void init() {
    }

    @Override // ca3.e
    public void j(iv0.r rVar) {
    }

    @Override // ca3.e
    public void k(iv0.r rVar) {
    }

    @Override // ca3.e
    public iv0.r l(iv0.r rVar) {
        return rVar;
    }

    @Override // ca3.e
    public void m(iv0.r rVar) {
    }

    @Override // ca3.e
    public void n(iv0.r rVar) {
    }

    @Override // ca3.e
    public void o(iv0.r rVar) {
        iv0.r rVar2 = this.f21320b;
        if (rVar2 == null || !rVar2.a(rVar)) {
            this.f21320b = rVar;
            return;
        }
        iv0.r rVar3 = this.f21320b;
        rVar3.getClass();
        rVar3.f272610g = rVar.f272610g;
        rVar3.f272611h = rVar.f272611h;
        rVar3.f272612i = rVar.f272612i;
        rVar3.f272613m = rVar.f272613m;
        rVar3.f272617q = rVar.f272617q;
        rVar3.f272618r = rVar.f272618r;
        rVar3.f272619s = rVar.f272619s;
        rVar3.f272624x = rVar.f272624x;
        rVar3.f272620t = rVar.f272620t;
        rVar3.D = rVar.D;
        rVar3.F = rVar.F;
        rVar3.K = rVar.K;
        rVar3.L = rVar.L;
        rVar3.f272619s = rVar.f272619s;
        rVar3.S = rVar.R;
        rVar3.S = rVar.S;
        rVar3.C = rVar.C;
        rVar3.E = rVar.E;
        rVar3.I = rVar.I;
        rVar3.H = rVar.H;
        rVar3.G = rVar.G;
        rVar3.T = rVar.T;
        rVar3.U = rVar.U;
        rVar3.V = rVar.V;
        rVar3.M = rVar.M;
    }

    @Override // ca3.e
    public iv0.r p() {
        return this.f21320b;
    }

    @Override // ca3.e
    public void q(iv0.r rVar) {
    }

    @Override // ca3.e
    public void r(iv0.r rVar) {
    }

    @Override // ca3.e
    public boolean requestFocus() {
        pa3.b bVarK = t.k();
        AudioManager audioManager = bVarK.f326164a;
        if (audioManager == null) {
            return false;
        }
        int iRequestAudioFocus = audioManager.requestAudioFocus(bVarK.f326165b, 3, 2);
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(iRequestAudioFocus == 1);
        m2.j("MicroMsg.Music.MusicAudioFocusHelper", "request audio focus %b", objArr);
        return iRequestAudioFocus == 1;
    }

    @Override // ca3.e
    public void s(iv0.r rVar, int i16) {
    }

    @Override // ca3.e
    public iv0.r t(List list, int i16) {
        if (list == null || list.size() == 0 || i16 >= list.size()) {
            m2.j("MicroMsg.Music.MusicBaseLogic", "music wrapper list error", null);
            return null;
        }
        this.f21320b = (iv0.r) list.get(i16);
        m2.j("MicroMsg.Music.MusicBaseLogic", "startPlayNewMusicList:%d", Integer.valueOf(i16));
        return this.f21320b;
    }

    @Override // ca3.e
    public void u(List list, boolean z16) {
    }

    @Override // ca3.e
    public iv0.r v(iv0.r rVar) {
        return rVar;
    }

    @Override // ca3.e
    public URL w(String str) {
        return new URL(str);
    }

    @Override // ca3.e
    public boolean x(int i16) {
        return false;
    }
}
