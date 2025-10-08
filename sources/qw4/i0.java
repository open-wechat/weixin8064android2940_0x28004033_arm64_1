package qw4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.d5;

/* loaded from: classes7.dex */
public class i0 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final Context f340737d;

    /* renamed from: e, reason: collision with root package name */
    public View f340738e;

    /* renamed from: f, reason: collision with root package name */
    public final View f340739f;

    /* renamed from: g, reason: collision with root package name */
    public d5 f340740g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f340741h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f340742i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f340743m;

    /* renamed from: n, reason: collision with root package name */
    public ProgressBar f340744n;

    /* renamed from: p, reason: collision with root package name */
    public final ChatFooter f340746p;

    /* renamed from: r, reason: collision with root package name */
    public h0 f340748r;

    /* renamed from: s, reason: collision with root package name */
    public q3 f340749s;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f340745o = null;

    /* renamed from: q, reason: collision with root package name */
    public boolean f340747q = true;

    public i0(Context context, View view, ChatFooter chatFooter) {
        this.f340738e = null;
        this.f340741h = null;
        this.f340742i = null;
        this.f340743m = null;
        this.f340744n = null;
        this.f340749s = null;
        this.f340737d = context;
        this.f340739f = view;
        this.f340746p = chatFooter;
        View viewInflate = View.inflate(context, R.layout.f44543t9, null);
        this.f340738e = viewInflate;
        this.f340741h = (TextView) viewInflate.findViewById(R.id.h_x);
        this.f340742i = (ImageView) this.f340738e.findViewById(R.id.h9o);
        this.f340743m = (ImageView) this.f340738e.findViewById(R.id.dhh);
        this.f340744n = (ProgressBar) this.f340738e.findViewById(R.id.h_6);
        d5 d5Var = new d5(this.f340738e, -2, -2, true);
        this.f340740g = d5Var;
        d5Var.setBackgroundDrawable(new ColorDrawable(0));
        this.f340740g.setOutsideTouchable(true);
        this.f340740g.setFocusable(false);
        this.f340738e.setOnClickListener(new d0(this));
        this.f340749s = new e0(this, context.getMainLooper());
    }

    @Override // wt0.u
    public void b() {
        m2.j("MicroMsg.AppBrandServiceImageBubble", "onLoadFailed", null);
        this.f340743m.setVisibility(0);
        this.f340744n.setVisibility(8);
        this.f340742i.setVisibility(8);
    }

    @Override // wt0.u
    public void d() {
        this.f340744n.setVisibility(0);
        this.f340742i.setVisibility(8);
        this.f340743m.setVisibility(8);
    }

    @Override // wt0.i0
    public String key() {
        return zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        if (bitmap == null) {
            m2.s("MicroMsg.AppBrandServiceImageBubble", "bitmap is null", null);
            return;
        }
        this.f340745o = bitmap;
        this.f340744n.setVisibility(8);
        if (bitmap.isRecycled()) {
            this.f340743m.setVisibility(0);
            this.f340742i.setVisibility(8);
        } else {
            this.f340742i.setVisibility(0);
            this.f340742i.setImageBitmap(bitmap);
            this.f340743m.setVisibility(8);
        }
    }
}
