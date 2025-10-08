package m83;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f303471a;

    /* renamed from: b, reason: collision with root package name */
    public final b f303472b;

    /* renamed from: c, reason: collision with root package name */
    public final k f303473c;

    /* renamed from: d, reason: collision with root package name */
    public View f303474d;

    /* renamed from: e, reason: collision with root package name */
    public MultiTalkSmallControlIconLayout f303475e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f303476f;

    /* renamed from: g, reason: collision with root package name */
    public MultiTalkSmallControlIconLayout f303477g;

    /* renamed from: h, reason: collision with root package name */
    public MultiTalkSmallControlIconLayout f303478h;

    /* renamed from: i, reason: collision with root package name */
    public Toast f303479i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f303480j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f303481k;

    /* renamed from: l, reason: collision with root package name */
    public WeImageView f303482l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f303483m;

    public l0(Context context, b statusManager, k kVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303471a = context;
        this.f303472b = statusManager;
        this.f303473c = kVar;
        this.f303480j = kVar != null ? kVar.f303456a.contains(3) : false;
        this.f303481k = kVar != null ? kVar.f303456a.contains(1) : false;
        if (kVar != null) {
            kVar.f303456a.contains(2);
        }
    }

    public final void a() {
        boolean z16 = this.f303481k;
        Context context = this.f303471a;
        b bVar = this.f303472b;
        if (z16) {
            View view = this.f303474d;
            WeImageView weImageView = view != null ? (WeImageView) view.findViewById(R.id.bz_) : null;
            this.f303476f = weImageView;
            if (weImageView != null) {
                weImageView.setImageDrawable(gk.e(context, R.raw.icons_filled_close, -1));
            }
            WeImageView weImageView2 = this.f303476f;
            if (weImageView2 != null) {
                weImageView2.setIconColor(-1);
            }
            WeImageView weImageView3 = this.f303476f;
            if (weImageView3 != null) {
                weImageView3.setOnClickListener(new c0(this));
            }
            View view2 = this.f303474d;
            this.f303475e = view2 != null ? (MultiTalkSmallControlIconLayout) view2.findViewById(R.id.d2e) : null;
            if (bVar.b()) {
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout = this.f303475e;
                if (multiTalkSmallControlIconLayout != null) {
                    multiTalkSmallControlIconLayout.setVisibility(8);
                }
                WeImageView weImageView4 = this.f303476f;
                if (weImageView4 != null) {
                    weImageView4.setVisibility(0);
                }
            } else {
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout2 = this.f303475e;
                if (multiTalkSmallControlIconLayout2 != null) {
                    multiTalkSmallControlIconLayout2.setVisibility(0);
                }
            }
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout3 = this.f303475e;
            if (multiTalkSmallControlIconLayout3 != null) {
                multiTalkSmallControlIconLayout3.setChecked(bVar.b());
            }
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout4 = this.f303475e;
            if (multiTalkSmallControlIconLayout4 != null) {
                multiTalkSmallControlIconLayout4.setOnClickListener(new d0(this));
            }
        }
        View view3 = this.f303474d;
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout5 = view3 != null ? (MultiTalkSmallControlIconLayout) view3.findViewById(R.id.jj7) : null;
        this.f303477g = multiTalkSmallControlIconLayout5;
        if (multiTalkSmallControlIconLayout5 != null) {
            multiTalkSmallControlIconLayout5.setChecked(e3.sa().f141352e);
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout6 = this.f303477g;
        kotlin.jvm.internal.o.d(multiTalkSmallControlIconLayout6);
        if (multiTalkSmallControlIconLayout6.isChceked) {
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout7 = this.f303477g;
            if (multiTalkSmallControlIconLayout7 != null) {
                multiTalkSmallControlIconLayout7.setContentDescription(a3.j(R.string.f48404h24));
            }
        } else {
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout8 = this.f303477g;
            if (multiTalkSmallControlIconLayout8 != null) {
                multiTalkSmallControlIconLayout8.setContentDescription(a3.j(R.string.f48405h25));
            }
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout9 = this.f303477g;
        if (multiTalkSmallControlIconLayout9 != null) {
            multiTalkSmallControlIconLayout9.setVisibility(bVar.b() ? 4 : 0);
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout10 = this.f303477g;
        if (multiTalkSmallControlIconLayout10 != null) {
            multiTalkSmallControlIconLayout10.setOnClickListener(new f0(this));
        }
        View view4 = this.f303474d;
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout11 = view4 != null ? (MultiTalkSmallControlIconLayout) view4.findViewById(R.id.nel) : null;
        this.f303478h = multiTalkSmallControlIconLayout11;
        if (multiTalkSmallControlIconLayout11 != null) {
            multiTalkSmallControlIconLayout11.setChecked(e3.sa().f141353f);
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout12 = this.f303478h;
        kotlin.jvm.internal.o.d(multiTalkSmallControlIconLayout12);
        if (multiTalkSmallControlIconLayout12.isChceked) {
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout13 = this.f303478h;
            if (multiTalkSmallControlIconLayout13 != null) {
                multiTalkSmallControlIconLayout13.setContentDescription(a3.j(R.string.h28));
            }
        } else {
            MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout14 = this.f303478h;
            if (multiTalkSmallControlIconLayout14 != null) {
                multiTalkSmallControlIconLayout14.setContentDescription(a3.j(R.string.h29));
            }
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout15 = this.f303478h;
        if (multiTalkSmallControlIconLayout15 != null) {
            multiTalkSmallControlIconLayout15.setOnClickListener(new h0(this));
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout16 = this.f303478h;
        if (multiTalkSmallControlIconLayout16 != null) {
            multiTalkSmallControlIconLayout16.setVisibility(bVar.b() ? 4 : 0);
        }
        if (this.f303480j) {
            View view5 = this.f303474d;
            WeImageView weImageView5 = view5 != null ? (WeImageView) view5.findViewById(R.id.jrb) : null;
            this.f303482l = weImageView5;
            if (weImageView5 != null) {
                weImageView5.setImageDrawable(gk.e(context, R.raw.icons_filled_more, context.getResources().getColor(R.color.aaw)));
            }
            WeImageView weImageView6 = this.f303482l;
            if (weImageView6 != null) {
                weImageView6.setIconColor(context.getResources().getColor(R.color.aaw));
            }
            WeImageView weImageView7 = this.f303482l;
            if (weImageView7 != null) {
                weImageView7.setVisibility(bVar.b() ? 4 : 0);
            }
            WeImageView weImageView8 = this.f303482l;
            if (weImageView8 != null) {
                weImageView8.setOnClickListener(new i0(this));
            }
        }
    }

    public final void b(Context context, String str) {
        Toast toast = this.f303479i;
        if (toast != null) {
            toast.cancel();
        }
        this.f303479i = Toast.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.c3w, null);
        View viewFindViewById = viewInflate.findViewById(R.id.f43533oe3);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(str);
        Toast toast2 = this.f303479i;
        if (toast2 != null) {
            toast2.setGravity(17, 0, 0);
        }
        Toast toast3 = this.f303479i;
        if (toast3 != null) {
            toast3.setView(viewInflate);
        }
        Toast toast4 = this.f303479i;
        if (toast4 != null) {
            toast4.show();
        }
    }
}
