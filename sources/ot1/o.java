package ot1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class o extends m {

    /* renamed from: p, reason: collision with root package name */
    public int f322285p;

    /* renamed from: q, reason: collision with root package name */
    public int f322286q;

    /* renamed from: r, reason: collision with root package name */
    public int f322287r;

    public o(Context context, String str) {
        super(context, str);
        this.f322285p = 0;
        this.f322286q = 0;
        this.f322287r = 0;
    }

    @Override // ot1.m, pt1.b
    public int c() {
        return this.f322287r;
    }

    @Override // ot1.m, pt1.b
    public int f() {
        return this.f322285p;
    }

    @Override // pt1.b, android.widget.Adapter
    public int getCount() {
        return super.getCount();
    }

    @Override // pt1.b, android.widget.Adapter
    public Object getItem(int i16) {
        return super.getItem(i16);
    }

    @Override // pt1.b
    /* renamed from: h */
    public pt1.i getItem(int i16) {
        return super.getItem(i16);
    }

    @Override // ot1.m, pt1.b
    public View j(int i16, View view, ViewGroup viewGroup) {
        l lVar = (l) view.getTag();
        int i17 = this.f322285p;
        Context context = this.f330587d;
        if (i17 <= 0) {
            int i18 = this.f322286q;
            if (i18 > 0) {
                if (i16 == 0) {
                    lVar.f322245u.setVisibility(0);
                    lVar.f322245u.setText(context.getString(R.string.bz6));
                } else if (i16 == i17 + i18) {
                    lVar.f322245u.setVisibility(0);
                    if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92198f)) {
                        lVar.f322245u.setText(com.tencent.mm.plugin.emoji.model.o.a().f92198f);
                    } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
                        lVar.f322245u.setText(R.string.bz5);
                    } else {
                        lVar.f322245u.setText(context.getString(R.string.bye));
                    }
                } else {
                    lVar.f322245u.setVisibility(8);
                }
            } else if (i16 == 0) {
                lVar.f322245u.setVisibility(0);
                if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92198f)) {
                    lVar.f322245u.setText(com.tencent.mm.plugin.emoji.model.o.a().f92198f);
                } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
                    lVar.f322245u.setText(R.string.bz5);
                } else {
                    lVar.f322245u.setText(context.getString(R.string.bye));
                }
            } else {
                lVar.f322245u.setVisibility(8);
            }
        } else if (i16 == 0) {
            lVar.f322245u.setVisibility(0);
            lVar.f322245u.setText(context.getString(R.string.byt));
        } else {
            int i19 = this.f322286q;
            if (i19 > 0 && i16 == i17) {
                lVar.f322245u.setVisibility(0);
                lVar.f322245u.setText(context.getString(R.string.bz6));
            } else if (i16 == i17 + i19) {
                lVar.f322245u.setVisibility(0);
                if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92198f)) {
                    lVar.f322245u.setText(com.tencent.mm.plugin.emoji.model.o.a().f92198f);
                } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
                    lVar.f322245u.setText(R.string.bz5);
                } else {
                    lVar.f322245u.setText(context.getString(R.string.bye));
                }
            } else {
                lVar.f322245u.setVisibility(8);
            }
        }
        FrameLayout frameLayout = lVar.f322246v;
        if (frameLayout != null) {
            frameLayout.postDelayed(new n(this, lVar), 100L);
        }
        super.j(i16, view, viewGroup);
        return view;
    }

    @Override // ot1.m, pt1.b
    public int k() {
        return this.f322286q;
    }

    @Override // ot1.m, pt1.b
    public void o(int i16) {
        this.f322287r = i16;
    }

    @Override // ot1.m, pt1.b
    public void p(int i16) {
        this.f322285p = i16;
    }

    @Override // ot1.m, pt1.b
    public void q(int i16) {
        this.f322286q = i16;
    }
}
