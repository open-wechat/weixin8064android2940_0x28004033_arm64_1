package pm1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import gm1.t0;
import um1.a0;
import um1.g0;
import v80.w1;
import w80.b2;
import x90.x;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: a */
    public final View f328731a;

    /* renamed from: b */
    public MMActivity f328732b;

    /* renamed from: c */
    public View f328733c;

    /* renamed from: d */
    public View f328734d;

    /* renamed from: e */
    public View f328735e;

    /* renamed from: f */
    public Bitmap f328736f;

    /* renamed from: g */
    public Bitmap f328737g;

    /* renamed from: h */
    public TextView f328738h;

    /* renamed from: i */
    public TextView f328739i;

    /* renamed from: j */
    public CheckBox f328740j;

    /* renamed from: k */
    public cm1.j f328741k;

    /* renamed from: n */
    public c f328744n;

    /* renamed from: l */
    public int f328742l = 1;

    /* renamed from: m */
    public boolean f328743m = false;

    /* renamed from: o */
    public float f328745o = 0.0f;

    /* renamed from: p */
    public final View.OnClickListener f328746p = new a(this);

    /* renamed from: q */
    public final View.OnLongClickListener f328747q = new b(this);

    public d(MMActivity mMActivity, View view) {
        this.f328732b = mMActivity;
        this.f328731a = view;
    }

    public void a() throws Resources.NotFoundException {
        String strB;
        m2.j("MicroMsg.CardConsumeCodeController", "doUpdate()", null);
        if (!this.f328743m) {
            m2.j("MicroMsg.CardConsumeCodeController", "doUpdate() not ready show!", null);
            return;
        }
        if (!x8.K0(this.f328741k.q0().C)) {
            strB = this.f328741k.q0().C;
            m2.j("MicroMsg.CardConsumeCodeController", "code:%s from sign_number", strB);
        } else if (this.f328741k.K()) {
            strB = t0.da().b();
            m2.j("MicroMsg.CardConsumeCodeController", "code:%s from dynamic code", strB);
        } else {
            strB = this.f328741k.q0().f416322o;
            m2.j("MicroMsg.CardConsumeCodeController", "code:%s from dataInfo", strB);
        }
        int i16 = this.f328741k.q0().f416323p;
        View.OnLongClickListener onLongClickListener = this.f328747q;
        View view = this.f328731a;
        if (i16 == 0) {
            if (this.f328735e == null) {
                this.f328735e = ((ViewStub) view.findViewById(R.id.b94)).inflate();
            }
            TextView textView = (TextView) this.f328735e.findViewById(R.id.c0u);
            textView.setText(g0.a(4, strB, true));
            textView.setOnLongClickListener(onLongClickListener);
            if (!this.f328741k.o()) {
                textView.setTextColor(a0.d(this.f328741k.x0().f397571p));
            }
            if (strB.length() <= 12) {
                textView.setTextSize(1, 33.0f);
            } else if (strB.length() > 12 && strB.length() <= 16) {
                textView.setTextSize(1, 30.0f);
            } else if (strB.length() > 16 && strB.length() <= 20) {
                textView.setTextSize(1, 24.0f);
            } else if (strB.length() > 20 && strB.length() <= 40) {
                textView.setTextSize(1, 18.0f);
            } else if (strB.length() > 40) {
                textView.setVisibility(8);
            }
            c(this.f328735e);
        } else if (i16 == 1) {
            if (this.f328734d == null) {
                this.f328734d = ((ViewStub) view.findViewById(R.id.b8w)).inflate();
            }
            View view2 = this.f328734d;
            ImageView imageView = (ImageView) view2.findViewById(R.id.c06);
            TextView textView2 = (TextView) view2.findViewById(R.id.c0u);
            if (!this.f328741k.o()) {
                textView2.setTextColor(a0.d(this.f328741k.x0().f397571p));
            }
            if (TextUtils.isEmpty(strB) || strB.length() > 40) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(g0.a(4, strB, true));
                if (this.f328741k.b()) {
                    textView2.setVisibility(0);
                    textView2.setOnLongClickListener(onLongClickListener);
                } else {
                    textView2.setVisibility(8);
                }
            }
            if (this.f328742l != 1) {
                textView2.setVisibility(4);
            }
            try {
                a0.F(this.f328737g);
                if (TextUtils.isEmpty(strB)) {
                    this.f328737g = null;
                    imageView.setImageBitmap(null);
                } else {
                    Bitmap bitmapFa = ((w1) ((b2) n0.c(b2.class))).fa(this.f328732b, strB, 5, 0);
                    this.f328737g = bitmapFa;
                    b(imageView, bitmapFa);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.CardConsumeCodeController", e16, "", new Object[0]);
            }
            c(this.f328734d);
        } else if (i16 == 2) {
            if (this.f328733c == null) {
                this.f328733c = ((ViewStub) view.findViewById(R.id.b91)).inflate();
            }
            View view3 = this.f328733c;
            ImageView imageView2 = (ImageView) view3.findViewById(R.id.c0m);
            TextView textView3 = (TextView) view3.findViewById(R.id.c0u);
            if (!this.f328741k.o()) {
                textView3.setTextColor(a0.d(this.f328741k.x0().f397571p));
            }
            if (strB.length() <= 40) {
                textView3.setText(g0.a(4, strB, true));
                if (this.f328741k.b()) {
                    textView3.setVisibility(0);
                    textView3.setOnLongClickListener(onLongClickListener);
                } else {
                    textView3.setVisibility(8);
                }
            } else {
                textView3.setVisibility(8);
            }
            if (this.f328742l != 1) {
                textView3.setVisibility(4);
            }
            try {
                a0.F(this.f328736f);
                if (TextUtils.isEmpty(strB)) {
                    this.f328736f = null;
                    imageView2.setImageBitmap(null);
                } else {
                    Bitmap bitmapFa2 = ((w1) ((b2) n0.c(b2.class))).fa(this.f328732b, strB, 12, 3);
                    this.f328736f = bitmapFa2;
                    b(imageView2, bitmapFa2);
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.CardConsumeCodeController", e17, "", new Object[0]);
            }
            c(this.f328733c);
        }
        if (x8.K0(this.f328741k.x0().f397574q)) {
            this.f328738h.setVisibility(8);
            this.f328739i.setVisibility(8);
        } else if (this.f328741k.x0().Z != null) {
            this.f328739i.setText(this.f328741k.x0().f397574q);
            this.f328739i.setVisibility(0);
            this.f328738h.setVisibility(8);
            View view4 = this.f328733c;
            if (view4 != null) {
                ImageView imageView3 = (ImageView) view4.findViewById(R.id.c0m);
                ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                layoutParams.height = is4.a.b(this.f328732b, 180);
                layoutParams.width = is4.a.b(this.f328732b, 180);
                imageView3.setLayoutParams(layoutParams);
            }
        } else {
            this.f328738h.setText(this.f328741k.x0().f397574q);
            this.f328738h.setVisibility(0);
        }
        if (!this.f328741k.i() || TextUtils.isEmpty(this.f328741k.a()) || this.f328741k.a().equals(nt0.w1.s())) {
            this.f328740j.setChecked(false);
            this.f328740j.setVisibility(8);
            return;
        }
        this.f328740j.setVisibility(0);
        String str = " " + this.f328732b.getString(R.string.arv, a0.p(this.f328741k.a()));
        CheckBox checkBox = this.f328740j;
        x xVar = (x) n0.c(x.class);
        MMActivity mMActivity = this.f328732b;
        int dimensionPixelOffset = mMActivity.getResources().getDimensionPixelOffset(R.dimen.j9);
        ((w90.e) xVar).getClass();
        checkBox.setText(com.tencent.mm.pluginsdk.ui.span.a0.h(mMActivity, str, dimensionPixelOffset, true));
    }

    public final void b(ImageView imageView, Bitmap bitmap) {
        if (imageView == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        imageView.setImageBitmap(bitmap);
        if (this.f328742l != 1) {
            imageView.setAlpha(10);
        } else {
            imageView.setAlpha(255);
        }
    }

    public final void c(View view) {
        Button button = (Button) view.findViewById(R.id.c0l);
        if (this.f328742l == 1) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
        }
        if (this.f328742l == -1) {
            button.setText(R.string.atz);
        }
    }
}
