package ot1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import wq4.gg0;

/* loaded from: classes10.dex */
public abstract class c {
    public final View A;

    /* renamed from: a */
    public View f322225a;

    /* renamed from: b */
    public int[] f322226b;

    /* renamed from: c */
    public pt1.i f322227c;

    /* renamed from: d */
    public int f322228d;

    /* renamed from: e */
    public View f322229e;

    /* renamed from: f */
    public ImageView f322230f;

    /* renamed from: g */
    public ImageView f322231g;

    /* renamed from: h */
    public TextView f322232h;

    /* renamed from: i */
    public View f322233i;

    /* renamed from: j */
    public TextView f322234j;

    /* renamed from: k */
    public TextView f322235k;

    /* renamed from: l */
    public ViewGroup f322236l;

    /* renamed from: m */
    public TextView f322237m;

    /* renamed from: n */
    public ProgressBar f322238n;

    /* renamed from: o */
    public WeButton f322239o;

    /* renamed from: p */
    public WeButton f322240p;

    /* renamed from: q */
    public WeButton f322241q;

    /* renamed from: r */
    public ImageView f322242r;

    /* renamed from: s */
    public View f322243s;

    /* renamed from: t */
    public ProgressBar f322244t;

    /* renamed from: u */
    public TextView f322245u;

    /* renamed from: v */
    public FrameLayout f322246v;

    /* renamed from: w */
    public View f322247w;

    /* renamed from: x */
    public ImageView f322248x;

    /* renamed from: y */
    public TextView f322249y;

    /* renamed from: z */
    public Context f322250z;

    public c(Context context, View view) {
        ImageView imageView;
        int i16;
        int i17;
        this.f322226b = new int[]{-1, -1};
        this.f322250z = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (view == null) {
            view = null;
            if (layoutInflaterFrom != null) {
                view = layoutInflaterFrom.inflate(R.layout.a6o, (ViewGroup) null);
            }
        }
        this.A = view;
        if (view != null) {
            this.f322225a = view;
            this.f322229e = view.findViewById(R.id.hhb);
            this.f322231g = (ImageView) this.f322225a.findViewById(R.id.hjm);
            this.f322230f = (ImageView) this.f322225a.findViewById(R.id.hhr);
            this.f322232h = (TextView) this.f322225a.findViewById(R.id.hiq);
            this.f322233i = this.f322225a.findViewById(R.id.his);
            this.f322234j = (TextView) this.f322225a.findViewById(R.id.hit);
            this.f322235k = (TextView) this.f322225a.findViewById(R.id.hhe);
            this.f322236l = (ViewGroup) this.f322225a.findViewById(R.id.hhy);
            this.f322237m = (TextView) this.f322225a.findViewById(R.id.hhx);
            this.f322238n = (ProgressBar) this.f322225a.findViewById(R.id.l53);
            this.f322239o = (WeButton) this.f322225a.findViewById(R.id.r9r);
            this.f322240p = (WeButton) this.f322225a.findViewById(R.id.r9s);
            this.f322241q = (WeButton) this.f322225a.findViewById(R.id.r9t);
            this.f322242r = (ImageView) this.f322225a.findViewById(R.id.hjh);
            this.f322243s = this.f322225a.findViewById(R.id.hj_);
            this.f322244t = (ProgressBar) this.f322225a.findViewById(R.id.hhl);
            this.f322245u = (TextView) this.f322225a.findViewById(R.id.hh_);
            this.f322246v = (FrameLayout) this.f322225a.findViewById(R.id.hib);
            this.f322247w = this.f322225a.findViewById(R.id.db3);
            this.f322248x = (ImageView) this.f322225a.findViewById(R.id.db4);
            this.f322249y = (TextView) this.f322225a.findViewById(R.id.db5);
        }
        b();
        int[] iArrC = c();
        if (iArrC != null && (imageView = this.f322230f) != null && iArrC.length == 2 && (i16 = iArrC[0]) >= 0 && (i17 = iArrC[1]) >= 0) {
            int[] iArr = this.f322226b;
            if (i16 != iArr[0] || i17 != iArr[1]) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = iArrC[0];
                layoutParams.height = iArrC[1];
                this.f322230f.setLayoutParams(layoutParams);
                this.f322226b = iArrC;
            }
        }
        int iD = d();
        View view2 = this.f322225a;
        if (view2 != null && iD >= 0 && -1 != iD) {
            view2.setMinimumHeight(iD);
            View view3 = this.f322229e;
            if (view3 != null) {
                view3.setMinimumHeight(iD);
            }
        }
        view.setTag(this);
    }

    public void a() {
        this.f322238n.setVisibility(8);
        View view = this.f322243s;
        if (view == null) {
            this.f322244t.setVisibility(4);
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/BaseEmojiItemHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/BaseEmojiItemHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f322239o.setText(R.string.byn);
        this.f322239o.setEnabled(true);
        i(true);
    }

    public abstract void b();

    public abstract int[] c();

    public abstract int d();

    public final String e() {
        gg0 gg0Var;
        pt1.i iVar = this.f322227c;
        if (iVar == null || (gg0Var = iVar.f330603b) == null) {
            return null;
        }
        return gg0Var.f399871d;
    }

    public final int f() {
        pt1.i iVar = this.f322227c;
        return (iVar == null ? null : Integer.valueOf(iVar.f330607f)).intValue();
    }

    public abstract boolean g();

    /* JADX WARN: Removed duplicated region for block: B:149:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ot1.c.h():void");
    }

    public void i(boolean z16) {
        if (this.f322240p.isEnabled()) {
            this.f322240p.setText(R.string.byp);
            this.f322240p.setIcon(R.raw.icons_filled_done);
            this.f322240p.setEnabled(false);
            this.f322240p.setBackgroundColor(0);
        }
        if (z16) {
            this.f322240p.setVisibility(8);
            this.f322239o.setVisibility(0);
        } else {
            this.f322239o.setVisibility(8);
            this.f322240p.setVisibility(0);
        }
        this.f322241q.setVisibility(8);
    }

    public void j(String str) {
        gg0 gg0Var;
        pt1.i iVar = this.f322227c;
        if (iVar == null || (gg0Var = iVar.f330603b) == null || !EmojiLogic.v(gg0Var.D)) {
            if (x8.K0(str)) {
                this.f322236l.setVisibility(8);
                this.f322237m.setVisibility(8);
            } else {
                this.f322236l.setVisibility(0);
                this.f322237m.setVisibility(0);
                this.f322237m.setText(str);
            }
        }
    }

    public void k(int i16) {
        this.f322239o.setVisibility(i16);
        this.f322240p.setVisibility(i16);
        this.f322241q.setVisibility(i16);
    }
}
