package jq;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rg0.j1;

/* loaded from: classes10.dex */
public final class k0 implements b1 {

    /* renamed from: q */
    public static final z f281943q = new z(null);

    /* renamed from: r */
    public static final e0 f281944r = new w();

    /* renamed from: s */
    public static final e0 f281945s = new v();

    /* renamed from: t */
    public static final oh5.g f281946t = oh5.h.a(y.f282017d);

    /* renamed from: u */
    public static final oh5.g f281947u = oh5.h.a(x.f282013d);

    /* renamed from: a */
    public final d0 f281948a;

    /* renamed from: b */
    public final c0 f281949b;

    /* renamed from: d */
    public int f281951d;

    /* renamed from: f */
    public int f281953f;

    /* renamed from: g */
    public int f281954g;

    /* renamed from: h */
    public boolean f281955h;

    /* renamed from: i */
    public boolean f281956i;

    /* renamed from: m */
    public int f281960m;

    /* renamed from: c */
    public String f281950c = "MicroMsg.EmojiSyncLoader";

    /* renamed from: e */
    public int f281952e = -1;

    /* renamed from: j */
    public final List f281957j = Collections.synchronizedList(new LinkedList());

    /* renamed from: k */
    public final LinkedList f281958k = new LinkedList();

    /* renamed from: l */
    public final a1 f281959l = new a1(3);

    /* renamed from: n */
    public final h0 f281961n = new h0(this);

    /* renamed from: o */
    public final Boolean[] f281962o = {Boolean.FALSE};

    /* renamed from: p */
    public final Byte[] f281963p = new Byte[0];

    public k0(d0 d0Var, c0 c0Var, kotlin.jvm.internal.i iVar) {
        this.f281948a = d0Var;
        this.f281949b = c0Var;
    }

    @Override // jq.b1
    public int a() {
        if (this.f281956i) {
            return Integer.MAX_VALUE;
        }
        return this.f281952e;
    }

    @Override // jq.b1
    public void b(boolean z16) {
        if (a3.q()) {
            if (j1.a()) {
                ah0.v.K("EmojiSyncLoader_checkSyncEmoji", true, new g0(this, z16));
            } else {
                m2.s(this.f281950c, "checkSyncEmoji(%s): account was not ready, ignore rest logic.", Boolean.valueOf(z16));
            }
        }
    }

    @Override // jq.b1
    public void c() {
        synchronized (this.f281963p) {
            m2.j(this.f281950c, "loadMore: " + this.f281955h + ", " + this.f281956i, null);
            boolean z16 = false;
            if (this.f281956i) {
                this.f281955h = false;
            } else if (!this.f281955h) {
                z16 = true;
            }
            if (z16) {
                c0 c0Var = this.f281949b;
                int i16 = this.f281953f;
                ((a0) c0Var).getClass();
                this.f281953f = i16 + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_sync_more_count, 120);
                h();
            }
        }
    }

    @Override // jq.b1
    public void d(e0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new j0(this, callback));
    }

    @Override // jq.b1
    public void destroy() {
        if (this.f281962o[0].booleanValue()) {
            synchronized (this.f281962o) {
                if (this.f281962o[0].booleanValue()) {
                    synchronized (this.f281963p) {
                        try {
                            a1 a1Var = this.f281959l;
                            a1Var.f281909a.clear();
                            for (Map.Entry entry : a1Var.f281910b.entrySet()) {
                            }
                            this.f281959l.f281911c = null;
                        } finally {
                        }
                    }
                    this.f281962o[0] = Boolean.FALSE;
                }
            }
        }
    }

    @Override // jq.b1
    public boolean e() {
        return !this.f281956i;
    }

    @Override // jq.b1
    public void f(e0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new i0(this, callback));
    }

    @Override // jq.b1
    public int g() {
        if (this.f281956i) {
            return Integer.MAX_VALUE;
        }
        return this.f281953f;
    }

    public final void h() {
        List listA = this.f281948a.a();
        this.f281954g = listA.size();
        int iMin = Math.min(this.f281953f, listA.size());
        this.f281953f = iMin;
        if (this.f281951d > iMin) {
            this.f281951d = iMin;
        }
        int i16 = this.f281951d;
        if (iMin > i16) {
            this.f281955h = true;
        }
        if (!this.f281955h && iMin == this.f281954g) {
            this.f281956i = true;
        }
        this.f281952e = i16;
        m2.j(this.f281950c, "startInternal: " + this.f281951d + ", " + this.f281953f + ", " + this.f281954g + ", " + this.f281952e + ", " + this.f281955h + ", " + this.f281956i, null);
        List listSubList = listA.subList(this.f281951d, this.f281953f);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listSubList, 10));
        int i17 = 0;
        for (Object obj : listSubList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            EmojiInfo emojiInfo = (EmojiInfo) obj;
            this.f281957j.add(emojiInfo.getMd5());
            arrayList.add(new u0(emojiInfo, i17 + this.f281951d));
            i17 = i18;
        }
        a1 a1Var = this.f281959l;
        a1Var.getClass();
        ah0.v.V(new z0(a1Var, arrayList));
    }

    @Override // jq.b1
    public void init() {
        if (this.f281962o[0].booleanValue()) {
            return;
        }
        synchronized (this.f281962o) {
            if (!this.f281962o[0].booleanValue()) {
                synchronized (this.f281963p) {
                    this.f281959l.f281911c = this.f281961n;
                    this.f281953f = ((a0) this.f281949b).a();
                }
                b(false);
                this.f281962o[0] = Boolean.TRUE;
            }
        }
    }
}
