package vt4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import dq.u0;
import gq.m0;
import gq.r0;
import gq.s0;
import gq.t0;
import gq.x0;
import gq.y;
import gq.y0;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class a extends y implements m0 {

    /* renamed from: g, reason: collision with root package name */
    public boolean f386133g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386134h;

    /* renamed from: i, reason: collision with root package name */
    public int f386135i;

    public a() {
        super(null, 1, null);
        this.f386134h = true;
    }

    public void C(IEmojiInfo emojiInfo) {
        o.g(emojiInfo, "emojiInfo");
        v(0, new dq.g(emojiInfo, 100, null, 0, 12, null));
    }

    public void F(IEmojiInfo emojiInfo) {
        o.g(emojiInfo, "emojiInfo");
        v(0, new dq.g(emojiInfo, 107, null, 0, 12, null));
    }

    @Override // gq.y, androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (w(i16) == null) {
            return 100;
        }
        if (w(i16) instanceof dq.g) {
            u0 u0VarW = w(i16);
            o.e(u0VarW, "null cannot be cast to non-null type com.tencent.mm.emoji.model.panel.EmojiItem");
            return ((dq.g) u0VarW).f215332c;
        }
        u0 u0VarW2 = w(i16);
        o.d(u0VarW2);
        return u0VarW2.f215402a;
    }

    @Override // gq.y, androidx.recyclerview.widget.c2
    /* renamed from: x */
    public void onBindViewHolder(r0 holder, int i16) {
        o.g(holder, "holder");
        if (getItemViewType(i16) == 100) {
            ((gq.u0) holder).f255269f = this.f386133g;
        }
        if (getItemViewType(i16) == 103) {
            ((x0) holder).f255287f = this.f386134h;
        }
        if (getItemViewType(i16) == 102) {
            ((x0) holder).f255287f = this.f386134h;
        }
        if (i16 > this.f386135i) {
            this.f386135i = i16;
        }
        super.onBindViewHolder(holder, i16);
    }

    @Override // gq.y, androidx.recyclerview.widget.c2
    /* renamed from: y */
    public r0 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        switch (i16) {
            case 100:
                View viewInflate = layoutInflaterFrom.inflate(R.layout.cny, parent, false);
                o.d(viewInflate);
                return new gq.u0(viewInflate, this.f386133g, this.f255293f);
            case 101:
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.cnv, parent, false);
                o.d(viewInflate2);
                return new s0(viewInflate2, null);
            case 102:
            default:
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.cnw, parent, false);
                o.d(viewInflate3);
                return new x0(viewInflate3, this.f386134h, this.f255293f);
            case 103:
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.cnx, parent, false);
                o.d(viewInflate4);
                return new x0(viewInflate4, this.f386134h, this.f255293f);
            case 104:
                View viewInflate5 = layoutInflaterFrom.inflate(R.layout.cnt, parent, false);
                o.d(viewInflate5);
                return new s0(viewInflate5, null);
            case 105:
                View viewInflate6 = layoutInflaterFrom.inflate(R.layout.cnu, parent, false);
                o.d(viewInflate6);
                return new t0(viewInflate6, R.id.iln);
            case 106:
                View viewInflate7 = layoutInflaterFrom.inflate(R.layout.cnu, parent, false);
                o.d(viewInflate7);
                return new t0(viewInflate7, R.id.m1x);
            case 107:
                View viewInflate8 = layoutInflaterFrom.inflate(R.layout.cnz, parent, false);
                o.d(viewInflate8);
                return new y0(viewInflate8);
            case 108:
                View viewInflate9 = layoutInflaterFrom.inflate(R.layout.cnu, parent, false);
                o.d(viewInflate9);
                return new t0(viewInflate9, R.id.tsj);
        }
    }
}
